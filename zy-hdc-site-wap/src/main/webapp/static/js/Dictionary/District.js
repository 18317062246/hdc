/// <reference path="../../lib/jquery.min.js" />
$(function () {
    var index = 1;
    var pageCount = "";
    var closeIndex;
    var pagezt = 0;
    var DistrictName = "";
    var ShowInWeb = false;
    var DataCount = 0;
    $(".layui-field-box a").eq(0).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");

    /*数据加载*/
    var DIstrictLoab = function () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-districtload",
            data: { "index": index, "PageSize": 10, "DIstrictName": "" },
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


                            if (res["Data"][index].ShowInWeb == true) {
                                res["Data"][index].ShowInWeb = "是";
                            } else {
                                res["Data"][index].ShowInWeb = "否";
                            }
                        })

                        pageCount = Math.ceil(res.TotalCount / 10);
                        DataCount = res.TotalCount;
                        if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据"); };

                        $("#DistrictInfo").tmpl(res["Data"]).appendTo("tbody");

                        $(".op-edit").bind("click", deitclick);
                        $(".op-del").bind("click", deleteclick);

                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo("tbody");
                    }

                    pagecount = Math.ceil(res.TotalCount / 10);
                    if (pagezt == 0) {
                        FyCSH();
                    }
                    CloseLoading();
                }

            },
            error: function () {
                layer.msg('加载失败', { icon: 2 });
            }
        });

    }
    DIstrictLoab();

    /*新增*/
    var checkzjbj = 0;
    var AddDistrict = function (LinelModel) {
        $.ajax({
            url: "/DictionaryList/dic-districtadd",
            type: "POST",
            data: LinelModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('新增成功', { icon: 1 });
                    DIstrictLoab();
                    ShowInWeb = false;
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }

            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*编辑*/
    var updateKid = "";
    var deletekid = "";
    var DistrictEtd = function (LinelModel) {
        $.ajax({
            type: "Post",
            url: "/DictionaryList/dic-districtedit",
            data: LinelModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('修改成功', { icon: 1 });
                    ShowInWeb = false;
                    DIstrictLoab();
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*删除*/
    var DeleteDistrict = function (kid) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-districtdelete",
            data: { "disId": kid },
            success: function (res) {
                if (res == "0") {
                    layer.msg('删除成功', { icon: 1 });
                    DIstrictLoab();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*根据ID查询出信息*/
    var GetDistInfoByID = function (DIsid) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-districtgetbyid",
            data: { "disId": DIsid },
            success: function (res) {
                if (res.ResultNo < 0) {
                    layer.msg(res.Message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                var obj = $.parseJSON(res);
                $(".DistrictName").val(obj.DistrictName);
                $(".Longitudes").val(obj.Longitudes);
                $(".Latitudes").val(obj.Latitudes);
                $(".DistrictID").val(obj.DistrictID);
                $(".CreateTime").val(obj.CreateTime);
                $(".UpdateTime").val(obj.UpdateTime);
                DistrictName = obj.DistrictName;

                $(".DisSequence").find("input").val(obj.Sequence);
                $(".MetroSort").val(obj.Sequence);

                ShowInWeb = obj.ShowInWeb;
                if (obj.ShowInWeb == true) {
                    $(".ShowWeb").next().attr("class", "layui-unselect layui-form-checkbox layui-form-checked");
                    $(".ShowWeb").prop("checked", "true");
                } else if (obj.ShowInWeb == false) {
                    $(".ShowWeb").next().attr("class", "layui-unselect layui-form-checkbox");
                }
                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form();
                    form.render('select'); /*刷新select选择框渲染*/
                });
                CloseLoading();
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });

    }


    /*检查行政区是否存在*/
    var checkDis = function (DisName, DisID) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-districtcheck",
            data: { "disName": DisName, "disId": DisID },
            success: function (res) {
                if (res.Result) {
                    layer.msg("该行政区已经存在", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }



    /*点击编辑*/
    var deitclick = function () {
        updateKid = $(this).attr("keyid");
        GetDistInfoByID(updateKid);
        checkzjbj = 2;
        var index = layer.open({
            title: "编辑行政区",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['530px', '460px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() },
            cancel: function () {
                ShowInWeb = false;
            }
        });
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render(); /*刷新select选择框渲染*/
        });
        /*取消添加楼盘数据*/
        $(".cancelAdd").click(function () {
            layer.close(index);
            ShowInWeb = false;
        })
        closeIndex = index;

        /*
        $(".DistrictName").eq(1).blur(function () {
                    checkDis($(".DistrictName").eq(1).val(), updateKid);
                });
       */
    }


    /*点击删除*/
    var deleteclick = function () {
        deletekid = $(this).attr("keyid");
        layer.confirm('确定要删除此条数据吗？', {
            btn: ['确认', '取消']
        }, function () {
            /*执行删除*/
            DeleteDistrict(deletekid);
        }, function () {
            layer.close();
        });
    }



    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        /*新增更新提交*/
        form.on('submit(go)', function (data) {
            var Model = data.field;
            if (ShowInWeb == true) {
                Model[7].value = true;
            }
            if (ShowInWeb == false) {
                Model[7].value = false;
            }
            if (checkzjbj == 2) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    DistrictEtd(Model);
                }, function () {
                    layer.close();
                });

            } else if (checkzjbj == 1) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddDistrict(Model);/*调用新增*/
                }, function () {
                    layer.close();
                }
                );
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
                pages: pageCount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    /*得到了当前页，用于向服务端请求对应数据*/
                    var curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    DIstrictLoab();
                    $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据");
                }
            });
        });
    }

    /*新增*/
    $(".AddData").click(function () {
        $(".AddDataHtml .layui-form-item").find("input[type='text']").val("");
        checkzjbj = 1;
        var index = layer.open({
            title: "新增行政区",
            type: 1,
            skin: 'layui-layer-demo', /*样式类名*/
            anim: 2,
            scrollbar: false,
            area: ['530px', '460px'],
            content: $(".AddDataHtml").html(),
            cancel: function () { ShowInWeb = false; },
            moveEnd: function () { MoveEnd(); },
        });

        /*取消添加楼盘数据*/
        $(".cancelAdd").click(function () {
            ShowInWeb = false;
            layer.close(index);
        });
        closeIndex = index;
        $(".layui-layer-page .MetroSort").val("1");

        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });

        $(".DistrictName").eq(1).blur(function () {
            checkDis($(".DistrictName").eq(1).val(), 0);
        });


    });
    /*是否官网显示*/
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        form.on('checkbox(CheckShowWeb)', function (data) {
            ShowInWeb = data.elem.checked;
        });
    });
});