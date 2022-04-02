/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var StationCheckID;
    var DistrictName = "";
    var kid = "";
    var listqx = "";
    var checkzjbj = 0;
    var LineID = 0;
    var Pageindex = 1;
    var closeIndex;
    var SiteName = "";
    var SiteNameUploab = "";
    $(".layui-field-box a").eq(4).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    var pagezt = 0;
    var pagecount = "";
    var StationDeleID = "";
    var Stationid;
    var DataCount = 0;
    var DeleteSta = function () {
        StationDeleID = "";
        listqx = "";
        StationCheckID = null;
        kid = "";
    };
    /*数据加载*/
    var StationLoab = function () {
        // OpenLoading();
        // $(".allData").prop("checked", false);
        // $.ajax({
        //     type: "POST",
        //     url: "/DictionaryList/dic-siteload",
        //     data: { "lineId": LineID, "pageIndex": Pageindex },
        //     success: function (res) {
        //         if (res != null) {
        //             if (res.Message != null) {
        //                 layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
        //                 CloseLoading();
        //                 return;
        //             }
        //             $(".stationinfo").empty();
        //             if (res["Data"].length > 0) {
        //                 $(res["Data"]).each(function (index, value) {
        //                     var time = res["Data"][index].UpdateTime;
        //                     var timestr = new Date(parseInt(time) * 1000);
        //                     var times = timestr.toLocaleString().replace(/年|月/g, "-").replace(/日/g, " ");
        //                     res["Data"][index].UpdateTime = times;
        //                 });
        //
        //                 $("#StationInfo").tmpl(res["Data"]).appendTo(".stationinfo");
        //             } else {
        //                 var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
        //                 $(notHtml).appendTo(".stationinfo");
        //             }
        //
        //             pagecount = Math.ceil(res.TotalCount / 10);
        //             DataCount = res.TotalCount;
        //             if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); };
        //             if (pagezt == 0) {
        //                 FyCSH();
        //             }
        //             CloseLoading();
        //             layui.use('form', function () {
        //                 var form = layui.form();
        //                 form.render("checkbox");
        //             })
        //         }
        //     },
        //     error: function () {
        //     }
        // });
    }
    StationLoab();

    /*显示排序*/
    Sorting(".Sorting");


    /*新增站点*/
    var AddStation = function (LinelModel) {
        $.ajax({
            url: "/DictionaryList/dic-siteadd",
            type: "POST",
            data: LinelModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('新增成功', { icon: 1 });
                    StationLoab();
                    layer.close(closeindex);
                    DeleteSta();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                    DeleteSta();
                }
            },
            error: function () {
                layer.msg('新增站点出错', { icon: 3 });
                DeleteSta();
            }
        });
    };

    /*批量删除*/
    var DeleSchoolInfoPl = function (lis) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sitedelete",
            data: { "idList": lis },
            success: function (res) {
                if (res == "0") {
                    layer.msg('删除成功', { icon: 1 });
                    StationLoab();
                    DeleteSta();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                    DeleteSta();
                }
            },
            error: function () {
                layer.msg('删除站点出错', { icon: 3 });
            }
        });
    }
    /*根据ID查询站点信息*/
    var GetStationInfoByID = function (id) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sitegetbyid",
            data: { "staId": id },
            success: function (res) {
                if (res.ResultNo < 0) {
                    layer.msg(res.Message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                var obj = $.parseJSON(res);
                $(".StationName").val(obj.StationName);
                $(".Longitudes").val(obj.Longitudes);
                $(".Latitudes").val(obj.Latitudes);

                $(".Linename").find("input").val(obj.LineName);

                $(".DisName").find("input").val(obj.DistrictName);

                $(".Linese").val(obj.LineID);
                $(".DistrictName").val(obj.DistrictID);

                $(".StationID").val(obj.StationID);
                $(".CreateTime").val(obj.CreateTime);
                $(".UpdateTime").val(obj.UpdateTime);

                $(".SeqStation").find("input").val(obj.Sequence);
                $(".Sorting").val(obj.Sequence);
                SiteName = obj.StationName;
                SiteNameUploab = obj.StationName;



                var formL = $(".GscSele").parents("form")[0] || $();
                var sectionItem = $(formL).find("select[name='GscopeID']")[0];
                /*$(sectionItem).append("<option value='" + (obj.GscopeID || "") + "'>" + (obj.GscopeName || "") + "</option>");*/

                var Gscopefo = sysParam.Gscope;
                $(Gscopefo).each(function (e, i) { if (obj.DistrictID == i.DistrictID) { $(sectionItem).append("<option value='" + (i.GscopeID || "") + "'>" + (i.GscopeName || "") + "</option>"); } });
                $(".GscopeID").find("input").val(obj.GscopeName);
                $(".GscSele").val(obj.GscopeID);
                layui.use('form', function () {
                    var form = layui.form();
                    form.render("select");
                })

                CloseLoading();
            },
            error: function () {
                layer.msg('站点数据加载失败', { icon: 3 });
            }
        });
    }
    /*编辑站点*/
    var StationEtid = function (ViewModel) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-siteedit",
            data: ViewModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('修改成功', { icon: 1 });
                    StationLoab();
                    layer.close(closeindex);
                    DeleteSta();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                    DeleteSta();
                }
            },
            error: function () {
                layer.msg('修改站点出错', { icon: 3 });
            }
        });
    }

    /*检查地铁站是否存在*/
    var checkSiteName = function (SetName, LineID, StationID) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-sitcheck",
            data: { "stieName": SetName, "lineId": LineID, "stationId": StationID },
            success: function (res) {
                if (res.Result) {
                    layer.msg("该地铁线路已经存在该地铁站名称", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*设置板块*/
    var DisSelect = function (sectionItem, id) {
        $(sectionItem).empty();
        var Gscope = sysParam.Gscope;
        $(sectionItem).append("<option value='all'>请选择板块</option>");
        $(Gscope).each(function (index, value) {
            if (Gscope[index].DistrictID == id) {
                $(sectionItem).append("<option value='" + (Gscope[index].GscopeID || "") + "'>" + (Gscope[index].GscopeName || "") + "</option>");
            }
        });
        layui.use('form', function () {
            var form = layui.form();
            form.render("select");
        })
    }
    /*控件初始化 表单、菜单、分页组件等*/
    layui.use('element', function () {
        var element = layui.element();
    });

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
                    if (curr == Pageindex) { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    Pageindex = curr;
                    StationLoab();
                    $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据");
                }
            });
        });
    }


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
        /*单选*/
        form.on('radio(Rd)', function (data) {
            pagezt = 0;
            index = 1;
            LineID = data.value;
            StationLoab();
        });
        form.on('radio(All)', function (data) {
            pagezt = 0;
            index = 1;
            LineID = 0;
            StationLoab();
        });


        /*新增更新获取值*/
        form.on('submit(go)', function (data) {
            var Model = data.field;
            if (checkzjbj == 1) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    StationEtid(Model);
                }, function () {
                    layer.close();
                });
            } else if (checkzjbj == 2) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddStation(Model);/*调用新增*/
                }, function () {
                    layer.close();
                });
            }
        });

        /*线路下拉*/
        form.on('select(LineSelect)', function (data) {
            if (checkzjbj == 1) {
                if (kid == null) {
                    if (data.value == "all") {
                        checkSiteName(SiteName, -1, StationCheckID);
                    } else {
                        checkSiteName(SiteName, data.value, StationCheckID);
                    }

                } else {
                    if (data.value == "all") {
                        checkSiteName(SiteName, -1, kid);
                    } else {
                        checkSiteName(SiteName, data.value, kid);
                    }
                }
            }
            if (checkzjbj == 2) {
                if (data.value == "all") {
                    checkSiteName(SiteName, -1, 0);
                } else {
                    checkSiteName(SiteName, data.value, 0);
                }
            }

        });
        /*行政区下拉事件*/
        form.on('select(DisSelect)', function (data) {
            var formL = $(this).parents("form")[0] || $();
            var sectionItem = $(formL).find("select[name='GscopeID']")[0];
            DisSelect(sectionItem, data.value);
        });

        /*复选框监听事件*/
        form.on('checkbox(Stationcheckche)', function (data) {
            DeleteSta();
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                if (item.checked) {
                    StationDeleID += item.value + ",";
                    StationCheckID = item.value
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


    for (var i = 2; i <= 50; i++) {
        $(".MetroSort").append("<option>" + i + "</option>")
    }


    /*新增*/
    $(".AddData").click(function (e) {
        $(".AddDataHtml .layui-form-item").find("input[type='text']").val("");
        checkzjbj = 2;
        var index = layer.open({
            title: "新增地铁站点",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['680px', '412px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() }
        });

        /*取消添加站点*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        })
        //ie8下打开新增弹窗时候，需要手动吧select还原下

        $(".layui-layer-page .Linese,.layui-layer-page .DistrictName,.layui-layer-page .GscSele").val("all");
        $(".layui-layer-page .Sorting").val("1");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render('select');
        });

        closeindex = index;

        $(".StationName").eq(1).blur(function () {
            SiteName = $(".StationName").eq(1).val()
        });

    })

    $(".RefreshMenu").click(function () {
        StationLoab();
    });

    /*编辑*/
    $(".EditData").click(function () {
        checkzjbj = 1;
        var length = 0;
        var child = $(".stationinfo").parents('table').find('tbody div[lay-skin="primary"]');
        child.each(function (Upindex, item) {
            if ($(child[Upindex]).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                kid = $(child[Upindex]).attr("StationInfoID");
            }
        });
        /*var length = $(".c-table .layui-form-checked:not(:first)").length;*/
        var box = $(".c-table .layui-form-checkbox:not(:first)");
        $(box).each(function (ind, val) {
            if ($(val).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                length++;
            }
        });
        if (length <= 0) {
            layer.msg("请勾选一条数据！")
            return;
        } else if (length > 1) {
            layer.msg("每次只能编辑一条数据！")
            return;
        } else {
            if (StationCheckID != null) {
                GetStationInfoByID(StationCheckID);
            } else {
                GetStationInfoByID(kid);
            }
            var index = layer.open({
                title: "编辑地铁站点",
                type: 1,
                skin: 'layui-layer-demo', /*样式类名*/
                anim: 2,
                scrollbar: false,
                area: ['680px', '412px'],
                content: $(".AddDataHtml").html(),
                moveEnd: function () { MoveEnd() }
            });

            /*动态加载后 重新渲染from控件*/
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render('select'); /*刷新select选择框渲染*/
            });

            /*取消编辑*/
            $(".cancelAdd").click(function () {
                layer.close(index);
            })

        }
        closeindex = index;

        $(".StationName").eq(1).blur(function () {
            if (SiteNameUploab != $(".StationName").eq(1).val()) {
                SiteName = $(".StationName").eq(1).val();
            }

        });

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
                if (StationDeleID != "") {
                    DeleSchoolInfoPl(StationDeleID);
                } else {
                    /*执行删除逻辑*/
                    if (listqx != "") {
                        DeleSchoolInfoPl(listqx);
                    }
                }

            }, function () {
                layer.close();
            });

        }

    })
});
