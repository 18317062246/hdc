/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var checkzjbj = 0;
    var index = 1;
    //地理片区
    var RegName = "";
    //行政区
    var DistrictSearchName = "";
    var closeIndex;
    var pagezt = 0;
    var pageCount = 0;
    var RegionName = "";
    var SchoolSeletype = "dlpq";
    var dataCount = 0;
    $(".layui-field-box a").eq(1).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    /*数据加载*/
    function Regions () {
        OpenLoading();
        $.ajax({
            type: "POST",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            url: "regions/searchBusinessZone",
            data: JSON.stringify({ "pageIndex": index, "pageSize": 10, "zoneNameMatch": RegName, "districtNameMatch": DistrictSearchName }),
            success: function (res) {
                if (res != null) {
                    if (res.message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $("tbody").empty();
                    let data = res.result.list;
                    if (data.length > 0) {
                        $("#RegiInfo").tmpl(data).appendTo("tbody");
                        $(".op-del").bind("click", RedDelete);
                        $(".op-edit").bind("click", RegEdit);
                    } else {
                        let notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo("tbody");
                    }
                    pageCount = Math.ceil(res.result.total / 10);
                    dataCount = res.result.total;
                    if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pageCount + "页，" + dataCount + "条数据"); };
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
    function Regdele (zoneId) {
        $.ajax({
            type: "POST",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            url: "regions/deleteBusinessZone",
            data: JSON.stringify({ "zoneId": zoneId }),
            success: function (res) {
                if (res.result > 0) {
                    layer.msg('删除成功', { icon: 1 });
                    Regions();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('删除片区发生错误', { icon: 3 });
            }
        });
    }
    /*编辑地理片区*/
    function RegionEdit (fields) {
        let updateTime = getNowFormatTime();
        $.ajax({
            type: "POST",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            url: "regions/updateBusinessZone",
            data: JSON.stringify({
                "model": {
                    "businessDistrictID": fields.districtID,
                    "sequence": fields.sequence,
                    "zoneID": fields.zoneID,
                    "zoneName": fields.zoneName,
                    "updateTime": updateTime
                }
            }),
            success: function (res) {
                if (res.result > 0) {
                    layer.msg('修改成功', { icon: 1 });
                    Regions();
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('编辑片区发生错误', { icon: 3 });
            }
        });
    }

    /*新增*/
    function AddRegions (fields) {
        $.ajax({
            url: "regions/addBusinessZone",
            type: "POST",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({
                "model": {
                    "businessDistrictID": fields.districtID,
                    "sequence": fields.sequence,
                    "zoneID": fields.zoneID,
                    "zoneName": fields.zoneName
                }
            }),
            success: function (res) {
                if (res.resultNo == 0) {
                    layer.msg('新增成功', { icon: 1 });
                    layer.close(closeIndex);
                    Regions();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('新增片区发生错误', { icon: 3 });
            }
        });
    };
    /*根据ID查询出信息*/
    function GetRecInfoByid (zoneId) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "regions/getBusinessZoneById",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "zoneId": zoneId }),
            success: function (res) {
                if (res.resultNo != 0) {
                    layer.msg(res.message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                let obj = res.result;
                $(".RegNames").val(obj.zoneName);
                $(".DisName").find("input").val(obj.districtName);
                $(".District").val(obj.businessDistrictID);

                $(".BusinSequence").find("input").val(obj.sequence);
                $(".MetroSort").val(obj.sequence);

                $(".ZoneID").val(obj.zoneID);
                $(".CreateTime").val(obj.createTime);
                $(".UpdateTime").val(obj.updateTime);

                RegionName = obj.zoneName;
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
    function CheckRegion (RegName, ZoID) {
        $.ajax({
            type: "POST",
            url: "regions/checkBusinessZoneName",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "zoneName": RegName, "zoneId": ZoID }),
            success: function (res) {
                if (!res.result) {
                    layer.msg("该地理片区已经存在", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }

    /*地理片区 删除数据*/
    function RedDelete () {
        let zoneId = $(this).attr("zoneId");
        layer.confirm('确定要删除此条数据吗？', {
            btn: ['确认', '取消']
        }, function () {
            /*执行删除逻辑*/
            Regdele(zoneId);
        }, function () {
            layer.close();
        });
    }
    /*数据编辑*/
    function RegEdit () {
        let zoneId = $(this).attr("zoneId");
        checkzjbj = 1;
        GetRecInfoByid(zoneId)
        let title = "编辑地理片区";
        let index = layer.open({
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
            let fields = data.aFields;
            if (checkzjbj == 1) {
                /*调用编辑*/
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    RegionEdit(fields);
                }, function () {
                    layer.close();
                });

            } else if (checkzjbj == 2) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddRegions(fields);/*调用新增*/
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
    function FyCSH () {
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
                    if (curr == index) { $(".pageCount").text("共" + pageCount + "页，" + dataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    Regions();
                    $(".pageCount").text("共" + pageCount + "页，" + dataCount + "条数据");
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
