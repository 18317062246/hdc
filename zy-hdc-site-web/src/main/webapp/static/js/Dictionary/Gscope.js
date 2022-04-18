/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var checkzjbj = 0;
    var SecName = "";
    var index = 1;
    var closeIndex;
    var pagezt = 0;
    var pagecount = "";
    var sectName = "";
    var sectNameUpload = "";
    var ShowInWeb;
    var SchoolSeletype = "bk";
    var DistrictSearchName = "";
    var DataCount = 0;
    $(".layui-field-box a").eq(3).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    /*数据加载*/
    function SectionLoab () {
        OpenLoading();
        $.ajax({
            type: "POST",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            url: "block/searchGScope",
            data: JSON.stringify(
                {
                    "districtNameMatch": DistrictSearchName,
                    "gscopeNameMatch": SecName,
                    "pageIndex": index,
                    "pageSize": 10
                }
            ),
            success: function (res) {
                if (res != null) {
                    if (res.message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $("#rows").empty();
                    let data = res.result.list;
                    if (data.length > 0) {
                        $(data).each(function (index, value) {
                            if (data[index].showInWeb == true) {
                                data[index].showInWeb = "是";
                            } else {
                                data[index].showInWeb = "否";
                            }
                        })
                        $("#sectionInfo").tmpl(data).appendTo("#rows");
                        $(".op-del").bind("click", SectDele);
                        $(".op-edit").bind("click", SecEtid);
                        $(".LookDetails").bind("click", lookSection);
                    } else {
                        let notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo("#rows");
                    }
                    pagecount = Math.ceil(res.result.total / 10);
                    DataCount = res.result.total;
                }
                if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); };
                if (pagezt == 0) {
                    FyCSH();
                }
                CloseLoading();
            },
            error: function () {
                layer.msg('加载失败', { icon: 2 });
            }

        });
    }
    SectionLoab();

    /*新增*/
    function AddSection (fields) {
        $.ajax({
            url: "block/addGScope",
            type: "POST",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify(
                {
                    "model": {
                        "districtID": fields.districtID,
                        "districtName": fields.districtName,
                        // "gscopeID": fields.gscopeID,
                        "gscopeName": fields.gscopeName,
                        "latitudes": fields.latitudes,
                        "longitudes": fields.longitudes,
                        "sequence": fields.sequence,
                        "showInWeb": fields.showInWeb
                    }
                }
            ),
            success: function (res) {
                if (res.result > 0) {
                    layer.msg('新增成功', { icon: 1 });
                    ShowInWeb = false;
                    SectionLoab();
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
    function SectDelete (gScopeId) {
        $.ajax({
            type: "POST",
            url: "block/deleteGScopeById",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "gscopeId": gScopeId }),
            success: function (res) {
                if (res.resultNo == 0) {
                    layer.msg('删除成功', { icon: 1 });
                    SectionLoab();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*更新*/
    function UpdateSections(fields) {
        let updateTime = getNowFormatTime();
        $.ajax({
            type: "POST",
            url: "block/updateGScope",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify(
                {
                    "model": {
                        "districtID": fields.districtID,
                        "districtName": fields.districtName,
                        "gscopeID": fields.gscopeID,
                        "gscopeName": fields.gscopeName,
                        "latitudes": fields.latitudes,
                        "longitudes": fields.longitudes,
                        "sequence": fields.sequence,
                        "showInWeb": fields.showInWeb,
                        "updateTime": updateTime
                    }
                }
            ),
            success: function (res) {
                if (res.resultNo == "0") {
                    layer.msg('修改成功', { icon: 1 });
                    SectionLoab();
                    ShowInWeb = false;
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
    /*根据ID查询出板块信息*/
    function GetSecInfobyId (gScopeId) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "block/getGScopeById",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "gscopeId": gScopeId }),
            success: function (res) {
                if (res.resultNo != 0) {
                    layer.msg(res.message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                let obj = res.result;
                $(".GesName").val(obj.gscopeName);
                $(".Longitudes").val(obj.longitudes);
                $(".Latitudes").val(obj.latitudes);
                $(".DisName").find("input").val(obj.districtName);
                $(".SequenceGs").find("input").val(obj.sequence);
                $(".MetroSort").val(obj.sequence);
                $(".District").val(obj.districtID);
                $(".GscopeID").val(obj.gscopeID);
                $(".CreateTime").val(obj.createTime);
                $(".UpdateTime").val(obj.updateTime);
                ShowInWeb = obj.showInWeb;

                if (obj.showInWeb == true) {
                    $(".ShowWeb").next().attr("class", "layui-unselect layui-form-checkbox layui-form-checked");
                    $(".ShowWeb").prop("checked", "true");
                } else if (obj.showInWeb == false) {
                    $(".ShowWeb").next().attr("class", "layui-unselect layui-form-checkbox");
                }
                sectNameUpload = obj.gscopeName;
                sectName = obj.gscopeName;
                /*查看详情*/
                $(".Sectplate").text(obj.gscopeName);
                $(".SectDistrict").text(obj.districtName);
                $(".Sectlongitude").text(obj.longitudes);
                $(".Sectlatitude").text(obj.latitudes);
                if (obj.showInWeb == true) {
                    $(".website").text("是");
                } else if (obj.showInWeb == false) {
                    $(".website").text("否");
                }

                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form();
                    form.render("select"); /*重新渲染表单*/
                });
                CloseLoading();
            },
            error: function () {

            }
        });

    }
    /*检查板块名是否存在*/
    function checkSectionName (gscopeName, districtId) {
        $.ajax({
            type: "POST",
            url: "block/checkGScopeName",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "gscopeName": gscopeName, "districtId": districtId }),
            success: function (res) {
                if (res.result) {
                    layer.msg("该行政区下已经存在该板块名称", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }


    /*搜索*/
    $(".btn-SearchShcool").click(function () {
        pagezt = 0;
        index = 1
        if (SchoolSeletype == "bk") {
            /*根据板块搜索*/
            DistrictSearchName = "";
            SecName = $(".SecName").val();
            SectionLoab();
        }
        if (SchoolSeletype == "xzq") {
            /*根据行政区搜索*/
            SecName = "";
            DistrictSearchName = $(".SecName").val();
            SectionLoab();
        }
    });

    /*点击删除*/
    function SectDele () {
        var gScopeId = $(this).attr("gScopeId");
        layer.confirm('确定要删除此条数据吗？', {
            btn: ['确认', '取消']
        }, function () {
            /*执行删除逻辑*/
            SectDelete(gScopeId);
        }, function () {
            layer.close();
        });
    }

    /*楼盘字典--编辑板块*/
    function SecEtid () {
        checkzjbj = 1;
        let gScopeId = $(this).attr("gScopeId");
        GetSecInfobyId(gScopeId);
        var title = "编辑板块";
        var index = layer.open({
            title: title,
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['550px', '530px'],
            content: $(".AddDataHtml").html(),
            cancel: function () {
                ShowInWeb = false;
            },
            moveEnd: function () { MoveEnd() }
        });
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render(); /*重新渲染表单*/
        });
        /*取消添加板块*/
        $(".cancelAdd").click(function () {
            layer.close(index);
            ShowInWeb = false;
        })


        closeIndex = index;

        $(".GesName").eq(1).blur(function () {
            if (sectNameUpload != $(".GesName").eq(1).val()) {
                sectName = $(".GesName").eq(1).val();
            }

        });
    }

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        /*新增更新提交*/
        form.on('submit(go)', function (data) {
            let fields = data.aFields;
            if (ShowInWeb == false) {
                fields.showInWeb = false;
            } if (ShowInWeb == true) {
                fields.showInWeb = true;
            }
            if (checkzjbj == 1) {
                /*编辑*/
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    UpdateSections(fields);
                }, function () {
                    layer.close();
                });
            } else if (checkzjbj == 2) {
                /*新增*/
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddSection(fields);
                }, function () {
                    layer.close();
                });
            }
        });


        /*下拉*/
        form.on('select(SectSelect)', function (data) {
            if (data.value == "all") {
                checkSectionName(sectName, -1);
            } else {
                checkSectionName(sectName, data.value);
            }
        });

        /*搜索条件下拉监听*/
        form.on('select(Selectbk)', function (data) {
            SchoolSeletype = data.value;
            if (SchoolSeletype == "xzq") {
                $(".SecName").attr("placeholder", "请输入行政区");
            } else {
                $(".SecName").attr("placeholder", "请输入板块");
            }
        });

        /*复选框监听事件*/
        form.on('checkbox(CheckShowWeb)', function (data) {
            ShowInWeb = data.elem.checked;
        });
    });

    /*控件初始化 表单、菜单、分页组件等*/
    layui.use('element', function () {
        var element = layui.element();
    });
    /*显示排序*/
    Sorting(".MetroSort");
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
                    SectionLoab();
                    $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据");
                }
            });
        });
    }




    /*楼盘字典--新增板块*/
    $(".AddData").click(function (e) {
        $(".AddDataHtml .layui-form-item").find("input[type='text']").val("");
        checkzjbj = 2;
        var title = "新增板块";
        var index = layer.open({
            title: title,
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['550px', '530px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() },
            cancel: function () {
                ShowInWeb = false;
            }
        });

        /*取消添加板块*/
        $(".cancelAdd").click(function () {
            layer.close(index);
            ShowInWeb = false;
        })
        $(".layui-layer-page .District").val("all");
        $(".layui-layer-page .MetroSort").val("1");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });

        closeIndex = index;

        $(".GesName").eq(1).blur(function () {
            sectName = $(".GesName").eq(1).val();
        });
    })

    //查看板块详情
    function lookSection () {
        let index = layer.open({
            title: "查看板块详情",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['500px', '350px'],
            content: $(".LookDetailHtml").html()
        });
        let gScopeId = $(this).attr("SectionId");
        GetSecInfobyId(gScopeId);
        $(".closeLayer").click(function () {
            layer.close(index);
        });
    }
});