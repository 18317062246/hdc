/// <reference path="../../lib/jquery.min.js" />
$(function () {
    var index = 1;
    var pageCount = 0;
    var closeIndex;
    var pagezt = 0;
    var businessDistrictName = "";
    var dataCount = 0;
    $(".layui-field-box a").eq(7).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");

    /*数据加载*/
    function DataLoad () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "businessDistrict/searchBusinessDistrict",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "pageIndex": index, "pageSize": 10, "businessDistrictName": "" }),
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
                        $("#districtInfo").tmpl(data).appendTo("#rows");
                        $(".op-edit").bind("click", deitclick);
                        $(".op-del").bind("click", deleteclick);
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
                    CloseLoading();;
                }
            },
            error: function () {
                layer.msg('加载失败', { icon: 2 });
            }
        });
    }

    DataLoad();

    let checkzjbj = 0;
    function AddDistrict(fields) {
        $.ajax({
            url: "businessDistrict/addBusinessDistrict",
            type: "POST",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            /*新增*/
            data: JSON.stringify({
                "model": {
                    "businessDistrictName": fields.businessDistrictName,
                    "sequence": fields.sequence
                }
            }),
            success: function (res) {
                if (res.result > 0) {
                    layer.msg('新增成功', { icon: 1 });
                    DataLoad();
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.message, { icon: 2 });
                }

            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*编辑*/
    let updateKid = "";
    let deletekid = "";
    function DistrictEtd(fields) {
        let updateTime = getNowFormatTime();
        $.ajax({
            type: "POST",
            url: "businessDistrict/updateBusinessDistrict",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({
                "model": {
                    "businessDistrictID": fields.businessDistrictID,
                    "businessDistrictName": fields.businessDistrictName,
                    "sequence": fields.sequence,
                    "updateTime": updateTime
                }
            }),
            success: function (res) {
                if (res.result > 0) {
                    layer.msg('修改成功', { icon: 1 });
                    DataLoad();
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*删除*/
    function DeleteDistrict(kid) {
        $.ajax({
            type: "POST",
            url: "businessDistrict/deleteBusinessDistrict",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "businessDistrictId": kid }),
            success: function (res) {
                if (res.result > 0) {
                    layer.msg('删除成功', { icon: 1 });
                    DataLoad();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*根据ID查询出信息*/
    function GetDistInfoByID (businessDistrictId) {
        if (businessDistrictId == '') {
            layer.msg('编号ID为空，请检查数据！', { icon: 2 });
            return;
        }
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "businessDistrict/getBusinessDistrictById",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "businessDistrictId": businessDistrictId }),
            success: function (res) {
                if (res.resultNo != 0) {
                    layer.msg(res.message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                let obj = res.result;
                $(".businessDistrictName").val(obj.businessDistrictName);
                $(".businessDistrictID").val(obj.businessDistrictID);
                $(".createTime").val(obj.createTime);
                $(".updateTime").val(obj.updateTime);
                businessDistrictName = obj.businessDistrictName;
                $(".disSequence").find("input").val(obj.sequence);
                $(".metroSort").val(obj.sequence);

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
    function checkDis(businessDistrictName) {
        $.ajax({
            type: "POST",
            url: "businessDistrict/checkBusinessDistrictName",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "businessDistrictName": businessDistrictName }),
            success: function (res) {
                if (res.result) {
                    layer.msg("该行政区已经存在", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }

    /*点击编辑*/
    function deitclick() {
        updateKid = $(this).attr("keyid");
        GetDistInfoByID(updateKid);
        checkzjbj = 2;
        let index = layer.open({
            title: "编辑行政区",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['530px', '300px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() },
            cancel: function () {
            }
        });
        layui.use('form', function () {
            let $ = layui.jquery,
                form = layui.form();
            form.render(); /*刷新select选择框渲染*/
        });
        /*取消添加楼盘数据*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        })
        closeIndex = index;
    }


    /*点击删除*/
    function deleteclick() {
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
            let fields = data.aFields;
            if (checkzjbj == 2) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    DistrictEtd(fields);
                }, function () {
                    layer.close();
                });

            } else if (checkzjbj == 1) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddDistrict(fields);/*调用新增*/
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
    Sorting(".metroSort")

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
                    if (curr == index) { $(".pageCount").text("共" + pageCount + "页，" + dataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    DataLoad();
                    $(".pageCount").text("共" + pageCount + "页，" + dataCount + "条数据");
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
            area: ['530px', '300px'],
            content: $(".AddDataHtml").html(),
            cancel: function () {},
            moveEnd: function () { MoveEnd(); },
        });

        /*取消添加楼盘数据*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        });
        closeIndex = index;
        $(".layui-layer-page .metroSort").val("1");

        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });

        $(".businessDistrictName").eq(1).blur(function () {
            checkDis($(".businessDistrictName").eq(1).val());
        });


    });

});