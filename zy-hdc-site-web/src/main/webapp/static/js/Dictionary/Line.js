/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var LinecheckcheID;
    var checkzjbj = 0;
    var closeIndex;
    var linename = "";
    /*路线ID*/
    var kid = "";
    var LineDeleid = "";
    listqx = "";
    $(".layui-field-box a").eq(3).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    var DeleteSta = function () {
        CheckDeleSch = "";
        listqx = "";
        LineDeleid = "";
        LinecheckcheID = null;
        var kid = "";
    };
    /*数据加载*/
    var loabLineInfo = function () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-linelod",
            data: "",
            success: function (res) {
                if (res != null) {
                    if (res.Message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $(".lintinfo").empty();
                    if (res["Data"].length > 0) {
                        $(res["Data"]).each(function (index, value) {
                            var time = res["Data"][index].UpdateTime;
                            var timestr = new Date(parseInt(time) * 1000);
                            var times = timestr.toLocaleString().replace(/年|月/g, "-").replace(/日/g, " ");
                            res["Data"][index].UpdateTime = times;
                        })

                        $("#LindInfo").tmpl(res["Data"]).appendTo(".lintinfo");
                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo(".lintinfo");
                    }
                }
                CloseLoading();
                layui.use('form', function () {
                    var form = layui.form();
                    form.render("checkbox");
                })
            },
            error: function () {

            }
        });
    }
    loabLineInfo();



    /*新增线路*/
    var AddLine = function (LinelModel) {
        $.ajax({
            url: "/DictionaryList/dic-lineadd",
            type: "POST",
            data: LinelModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('新增线路成功', { icon: 1 });
                    DeleteSta();
                    loabLineInfo();
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.Message, { icon: 2 });
                    DeleteSta();
                }
            },
            error: function () {
                layer.msg('新增线路出错', { icon: 3 });
            }
        });
    }

    /*批量删除*/
    var DeleLineInfo = function (lis) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-linedelete",
            data: { "idList": lis },
            success: function (res) {
                var aaa = res;
                if (res == "0") {
                    layer.msg('删除成功', { icon: 1 });
                    loabLineInfo();
                    DeleteSta();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('线路删除出错', { icon: 3 });
            }
        });
    }

    /*更新*/
    var UpdateLine = function (Model) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-lineupdate",
            data: Model,
            success: function (res) {
                if (res == "0") {
                    layer.msg('修改成功', { icon: 1 });
                    loabLineInfo();
                    layer.close(closeIndex);
                    DeleteSta();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                    DeleteSta();
                }
            },
            error: function () {
                layer.msg('编辑线路出错', { icon: 3 });
            }
        });
    }

    /*根据线路ID查询出线路的信息*/
    var GetLineByID = function (id) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-linegetbyid",
            data: { "lidId": id },
            success: function (res) {
                if (res.ResultNo < 0) {
                    layer.msg(res.Message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                var obj = $.parseJSON(res);
                $(".LineName").val(obj.LineName);
                $(".LintSqe").find("input").val(obj.Sequence)/*顺序*/
                $(".MetroSort").val(obj.Sequence);
                $(".LineID").val(obj.LineID);
                $(".CreateTime").val(obj.CreateTime);
                $(".UpdateTime").val(obj.UpdateTime);

                linename = obj.LineName;

                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form();
                    form.render('select'); /*刷新select选择框渲染*/
                });
                CloseLoading();
            },
            error: function () {
                layer.msg('未知错误', { icon: 3 });
            }
        });
    };


    /*检查地线是否存在*/
    var checkLineName = function (LineName, LineID) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-checkline",
            data: { "lineName": LineName, "lineId": LineID },
            success: function (res) {
                if (res.Result) {
                    layer.msg("该地铁线路已经存在", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }


    /*控件初始化 表单、菜单、分页组件等*/
    layui.use('element', function () {
        var element = layui.element();
    });

    /*分页初始化*/
    layui.use(['laypage', 'layer'], function () {
        var laypage = layui.laypage,
            layer = layui.layer;

        laypage({
            cont: 'page',
            pages: 0,
            skin: '#BC0000'
        });
    });



    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        /*全选*/
        form.on('checkbox(allChoose)', function (data) {
            DeleteSta();
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
                listqx += item.value + ",";
            });
            form.render('checkbox');
        });

        /*新增更新提交*/
        form.on('submit(go)', function (data) {
            var Model = data.field;
            if (checkzjbj == 1) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddLine(Model);/*调用新增*/
                }, function () {
                    layer.close();
                });

            } else if (checkzjbj == 2) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    UpdateLine(Model)
                }, function () {
                    layer.close();
                });

            }
        });

        /*复选框监听事件*/
        form.on('checkbox(Linecheckche)', function (data) {
            DeleteSta();
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                if (item.checked) {
                    LineDeleid += item.value + ",";
                    LinecheckcheID = item.value
                }
            });
            var len = $(".c-table .layui-form-checked").length;
            if (len <= 1) {
                $(".allData").prop("checked", false);
                layui.use('form', function () {
                    var form = layui.form();
                    form.render("checkbox");
                });
            }
        });
    });

    /*显示排序*/
    Sorting(".MetroSort")

    /*新增*/
    $(".AddData").click(function (e) {
        $(".AddDataHtml .layui-form-item").find("input[type='text']").val("");
        checkzjbj = 1;
        var index = layer.open({
            title: "新增地铁线路",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['450px', '300px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() }
        });

        /*取消添加行政区*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        })
        $(".layui-layer-page .MetroSort").val("1");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render('select'); /*刷新select选择框渲染*/
        });
        closeIndex = index;
        /*
        $(".LineName").eq(1).blur(function () {
            checkLineName($(".LineName").eq(1).val(), 0);
        });*/
    })


    /*编辑*/
    $(".EditData").click(function () {
        checkzjbj = 2;
        var length = 0;
        var child = $(".lintinfo").parents('table').find('tbody div[lay-skin="primary"]');
        child.each(function (Upindex, item) {
            if ($(child[Upindex]).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                kid = $(child[Upindex]).attr("LinelInfoID");
            }
        });
        var box = $(".c-table .layui-form-checkbox:not(:first)");
        $(box).each(function (ind, val) {
            if ($(val).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                length++;
            }
        });
        /*$(".c-table .layui-form-checked").length;*/
        if (length <= 0) {
            layer.msg("请勾选一条数据！")
            return;
        } else if (length > 1) {
            layer.msg("每次只能编辑一条数据！")
            return;
        } else {

            var index = layer.open({
                title: "编辑地铁线路",
                type: 1,
                skin: 'layui-layer-demo',
                anim: 2,
                scrollbar: false,
                area: ['450px', '300px'],
                content: $(".AddDataHtml").html(),
                moveEnd: function () { MoveEnd() }
            });
            if (LinecheckcheID != null) {
                GetLineByID(LinecheckcheID);
            } else {
                GetLineByID(kid);
            }

            /*取消编辑*/
            $(".cancelAdd").click(function () {
                layer.close(index);
            });

        }
        closeIndex = index;
        /*
        $(".LineName").eq(1).blur(function () {
            if (LinecheckcheID != null) { checkLineName($(".LineName").eq(1).val(), LinecheckcheID); }
            if (kid != null) { checkLineName($(".LineName").eq(1).val(), kid); }
        });*/
    })

    /*删除信息*/
    $(".DelData").click(function () {
        var length = 0;
        var box = $(".c-table .layui-form-checkbox:not(:first)");
        $(box).each(function (ind, val) {
            if ($(val).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                length++;
            }
        });
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            layer.confirm('确定要删除勾选的数据吗？', {
                btn: ['确认', '取消']
            }, function () {
                /*执行删除逻辑*/
                if (LineDeleid != "") {
                    DeleLineInfo(LineDeleid);
                } else {
                    if (listqx != "") {
                        DeleLineInfo(listqx);
                    }
                }
            }, function () {
                layer.close();
            });
        }
    });
});
