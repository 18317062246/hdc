/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var checkzjbj = 0;
    var index = 1;
    var RegName = "";
    var Updatetime = "";
    var closeIndex;
    var pagezt = 0;
    var pagecount = "";
    var RegionName = "";
    var searchFormD = {};
    var pageindex = 1;
    var SchoolSeletype = "dlpq";
    var DistrictSearchName = "";
    var DataCount = 0;
    $(".layui-field-box a").eq(1).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    /*数据加载*/
    var Regions = function () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-regionsload",
            data: { "index": index, "regName": RegName, "districtName": DistrictSearchName },
            success: function (res) {
                if (res != null) {
                    if (res.Message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $("tbody").empty();
                    if ($(res["Data"]).length > 0) {
                        $(res["Data"]).each(function (index, value) {
                            var time = res["Data"][index].UpdateTime;
                            var timestr = new Date(parseInt(time) * 1000);
                            var times = timestr.toLocaleString().replace(/年|月/g, "-").replace(/日/g, " ");
                            res["Data"][index].UpdateTime = times;
                        })

                        $("#RegiInfo").tmpl(res["Data"]).appendTo("tbody");

                        $(".op-del").bind("click", RedDelete);
                        $(".op-edit").bind("click", RegEdit);

                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo("tbody");
                    }
                    pagecount = Math.ceil(res.TotalCount / 10);
                    DataCount = res.TotalCount;
                    if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); };
                    if (pagezt == 0) {
                        FyCSH();
                    }
                    CloseLoading();
                }
            },
            error: function () {

            }
        });
    }
    Regions();

    /*删除 */
    var Regdele = function (Kieid) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-regionsdelete",
            data: { "regId": Kieid },
            success: function (res) {
                if (res == "0") {
                    layer.msg('删除成功', { icon: 1 });

                    Regions();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('删除片区发生错误', { icon: 3 });
            }
        });
    }
    /*编辑地理片区*/
    var Keyid = "";

    var RegionEdit = function (ViewModel) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-regionsedit",
            data: ViewModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('修改成功', { icon: 1 });
                    Regions();
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('编辑片区发生错误', { icon: 3 });
            }
        });
    }

    /*新增*/
    var AddRegions = function (LinelModel) {
        $.ajax({
            url: "/DictionaryList/dic-regionsadd",
            type: "POST",
            data: LinelModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('新增成功', { icon: 1 });
                    layer.close(closeIndex);
                    Regions();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('新增片区发生错误', { icon: 3 });
            }
        });
    };
    /*根据ID查询出信息*/
    var GetRecInfoByid = function (id) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-regionsgetbyid",
            data: { "recId": id },
            success: function (res) {
                if (res.ResultNo < 0) {
                    layer.msg(res.Message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                var obj = $.parseJSON(res);
                $(".RegNames").val(obj.ZoneName);
                $(".DisName").find("input").val(obj.DistrictName);
                $(".District").val(obj.DistrictID);

                $(".BusinSequence").find("input").val(obj.Sequence);
                $(".MetroSort").val(obj.Sequence);

                $(".ZoneID").val(obj.ZoneID);
                $(".CreateTime").val(obj.CreateTime);
                $(".UpdateTime").val(obj.UpdateTime);

                RegionName = obj.ZoneName;
                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form();
                    form.render('select'); /*刷新select选择框渲染*/
                });
                CloseLoading();
            },
            error: function () {
                layer.msg("数据加载异常", { icon: 2 });
            }
        });
    }
    /*检查地理片区是否存在*/
    var CheckRegion = function (RegName, ZoID) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-regionscheck",
            data: { "regionName": RegName, "zoId": ZoID },
            success: function (res) {
                if (res.Result) {
                    layer.msg("该地理片区已经存在", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }

    /*地理片区 删除数据*/
    var RedDelete = function () {
        var id = $(this).attr("keyid");
        layer.confirm('确定要删除此条数据吗？', {
            btn: ['确认', '取消']
        }, function () {
            /*执行删除逻辑*/
            Regdele(id);

        }, function () {
            layer.close();
        });
    }
    /*数据编辑*/
    var RegEdit = function () {
        Keyid = $(this).attr("keyid");
        checkzjbj = 1;
        GetRecInfoByid(Keyid)
        var title = "编辑地理片区";
        var index = layer.open({
            title: title,
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['450px', '350px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd(); },
        });

        /*取消添加地理片区*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        })
        closeIndex = index;
        /*
        $(".RegNames").eq(1).blur(function () {
            CheckRegion($(".RegNames").eq(1).val(), Keyid);
        });
        */
    }
    /*搜索*/
    $(".btn-SearchShcool").click(function () {
        pagezt = 0;
        index = 1;
        if (SchoolSeletype == "dlpq") {
            DistrictSearchName = "";
            RegName = $(".RegName").val();
            Regions();
        }
        if (SchoolSeletype == "xzq") {
            RegName = "";
            DistrictSearchName = $(".RegName").val();
            Regions();
        }
    });

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        /*新增更新获取值*/
        form.on('submit(go)', function (data) {
            var Model = data.field;
            if (checkzjbj == 1) {
                /*调用编辑*/
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    RegionEdit(Model);
                }, function () {
                    layer.close();
                });

            } else if (checkzjbj == 2) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddRegions(Model);/*调用新增*/
                }, function () {
                    layer.close();
                });

            }

        });
    });

    /*控件初始化 表单、菜单、分页组件等*/
    layui.use('element', function () {
        var element = layui.element();
    });
    /*显示排序*/
    Sorting(".MetroSort")
    /*分页初始化*/
    var FyCSH = function () {
        pagezt = 1;
        layui.use(['laypage', 'layer'], function () {
            var laypage = layui.laypage,
                layer = layui.layer;

            laypage({
                cont: 'page',
                pages: pagecount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    /*得到了当前页，用于向服务端请求对应数据*/
                    var curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    Regions();
                    $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据");
                }
            });
        });
    }

    /*楼盘字典--新增数据字典*/
    $(".AddData").click(function (e) {
        $(".AddDataHtml .layui-form-item").find("input[type='text']").val("");

        checkzjbj = 2;
        var title = "新增地理片区";
        var index = layer.open({
            title: title,
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['450px', '350px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd(); }
        });

        /*取消添加地理片区*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        })
        $(".layui-layer-page .District").val("all");
        $(".layui-layer-page .MetroSort").val("1");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render('select'); /*刷新select选择框渲染*/
        });


        closeIndex = index;

        $(".RegNames").eq(1).blur(function () {
            CheckRegion($(".RegNames").eq(1).val(), 0);
        });
    })

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        /*下拉监听*/
        form.on('select(Selectdlpq)', function (data) {
            SchoolSeletype = data.value;
            if (SchoolSeletype == "xzq") {
                $(".RegName").attr("placeholder", "请输入行政区");
            } else {
                $(".RegName").attr("placeholder", "请输入地理片区");
            }
        });
    });
});
