/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var keyid = "";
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
    $(".layui-field-box a").eq(2).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    /*数据加载*/
    var SectionLoab = function () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sectionload",
            data: { "index": index, "secName": SecName, "districtName": DistrictSearchName },
            success: function (res) {
                if (res != null) {
                    if (res.Message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $(".Sectioninfo").empty();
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

                        $("#SectionInfo").tmpl(res["Data"]).appendTo(".Sectioninfo");

                        $(".op-del").bind("click", SectDele);
                        $(".op-edit").bind("click", SecEtid);
                        $(".LookDetails").bind("click", lookSection);
                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo(".Sectioninfo");
                    }
                    pagecount = Math.ceil(res.TotalCount / 10);
                    DataCount = res.TotalCount;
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
    var AddSection = function (LinelModel) {
        $.ajax({
            url: "/DictionaryList/dic-sectionadd",
            type: "POST",
            data: LinelModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('新增成功', { icon: 1 });
                    ShowInWeb = false;
                    SectionLoab();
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
    var SectDelete = function (Setid) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sectiondelete",
            data: { "setId": Setid },
            success: function (res) {
                var obj = res;
                if (res == "0") {
                    layer.msg('删除成功', { icon: 1 });
                    SectionLoab();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*更新*/
    var UpdateSections = function (ViwModel) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sectionedit",
            data: ViwModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('修改成功', { icon: 1 });
                    SectionLoab();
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
    /*根据ID查询出板块信息*/
    var GetSecInfobyId = function (id) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sectiongeybyid",
            data: { "secId": id },
            success: function (res) {
                if (res.ResultNo < 0) {
                    layer.msg(res.Message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                obj = $.parseJSON(res);
                $(".GesName").val(obj.GscopeName);
                $(".Longitudes").val(obj.Longitudes);
                $(".Latitudes").val(obj.Latitudes);
                $(".DisName").find("input").val(obj.DistrictName);
                $(".SequenceGs").find("input").val(obj.Sequence);
                $(".MetroSort").val(obj.Sequence);
                /*$(".layui-unselect").val(obj.DistrictName);*/
                $(".District").val(obj.DistrictID);
                $(".GscopeID").val(obj.GscopeID);
                $(".CreateTime").val(obj.CreateTime);
                $(".UpdateTime").val(obj.UpdateTime);
                ShowInWeb = obj.ShowInWeb;

                if (obj.ShowInWeb == true) {
                    $(".ShowWeb").next().attr("class", "layui-unselect layui-form-checkbox layui-form-checked");
                    $(".ShowWeb").prop("checked", "true");
                } else if (obj.ShowInWeb == false) {
                    $(".ShowWeb").next().attr("class", "layui-unselect layui-form-checkbox");
                }


                sectNameUpload = obj.GscopeName;
                sectName = obj.GscopeName;

                /*查看详情*/
                $(".Sectplate").text(obj.GscopeName);
                $(".SectDistrict").text(obj.DistrictName);
                $(".Sectlongitude").text(obj.Longitudes);
                $(".Sectlatitude").text(obj.Latitudes);
                if (obj.ShowInWeb == true) {
                    $(".website").text("是");
                } else if (obj.ShowInWeb == false) {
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
    var checkSectionName = function (SetName, DistrictID) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sectioncheck",
            data: { "sectionName": SetName, "districtId": DistrictID },
            success: function (res) {
                if (res.Result) {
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
    var SectDele = function () {
        var id = $(this).attr("keyid");
        layer.confirm('确定要删除此条数据吗？', {
            btn: ['确认', '取消']
        }, function () {
            /*执行删除逻辑*/
            SectDelete(id);
        }, function () {
            layer.close();
        });
    }

    /*楼盘字典--编辑板块*/
    var SecEtid = function () {
        checkzjbj = 1;
        keyid = $(this).attr("keyid");
        GetSecInfobyId(keyid);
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
            var Model = data.field;
            if (ShowInWeb == false) {
                Model[8].value = false;
            } if (ShowInWeb == true) {
                Model[8].value = true;
            }
            if (checkzjbj == 1) {
                /*编辑*/
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    UpdateSections(Model);
                }, function () {
                    layer.close();
                });
            } else if (checkzjbj == 2) {
                /*新增*/
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddSection(Model);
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
    var lookSection = function () {
        var index = layer.open({
            title: "查看板块详情",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['500px', '350px'],
            content: $(".LookDetailHtml").html()
        });
        var sectionid = $(this).attr("SectionId");
        GetSecInfobyId(sectionid);
        $(".closeLayer").click(function () {
            layer.close(index);
        });
    }
});