/*控件初始化 表单、菜单、分页组件等*/
layui.use(['element', 'laypage', 'layer', 'form'], function () {
    var element = layui.element();
    var form = layui.form();
    var laypage = layui.laypage,
        layer = layui.layer;
    var ajaxUrl = "";
    var recycleBin = {
        PageSize: 10,
        PageIndex: 1,
        /*页面初始化*/
        Init: function () {
            recycleBin.Load();
            /*行政区绑定*/
            var districtHtml = '<option value="all">全部行政区</option>';
            for (var i = 0; i < sysParam.District.length; i++) {
                districtHtml += ('<option value="' + sysParam.District[i].DistrictID + '">' + sysParam.District[i].DistrictName + '</option>');
            };
         $district = $('form [name=DistrictId]').empty().html(districtHtml);
            form.render('select');

            /*地理片区绑定*/
            form.on('select(district)', function (data) {
                var html = '<option value="all">全部地理片区</option>';
                for (var i = 0; i < sysParam.Zone.length; i++) {
                    if (sysParam.Zone[i].DistrictID == data.value) {
                        html += ('<option value="' + sysParam.Zone[i].ZoneID + '">' + sysParam.Zone[i].ZoneName + '</option>');
                    }
                };
                $('form [name=ZoneId]').empty().html(html);
                form.render('select');
            });
var btn= document.querySelector(".btn_lpSearch")
            /*搜索按钮*/
            btn.click(function () {
                var data = new Object;
                $('#searchRecycleBin [name]').each(function (index, val) {
                    recycleBin.PageIndex = 1
                    data[val.name] = val.value;
                });
                $('#searchRecycleBin').data('search', data);
                recycleBin.Load();
            });

            /*重置搜索*/
            $(".btn_lpReset").click(function () {
                /*将原始select标签设置成默认后，重新渲染select */
                $(".layui-elem-field select").val("all");
                $(".lpName").val("");
                $('#searchRecycleBin').removeData('search');
                $(".BuildingNameMatch").attr("readonly", "true");
                $(".RoomNoMatch").attr("readonly", "true");
                $('form [name=ZoneId]').empty().html('<option value="all">全部地理片区</option>');
                form.render('select');
            });

            /*恢复房源--批量*/
            $(".Recover").click(function () {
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
                    layer.confirm('确定要恢复选中的数据吗？', {
                        btn: ['确认', '取消'] /*按钮*/
                    }, function () {
                        var list = [];
                        $('.c-table tbody input:checked').each(function () {
                            list.push($(this).data('id'));
                        });
                        recycleBin.Restore(list);
                    }, function () {
                        layer.close();
                    });

                }

            });

            /*删除房源---批量*/
            $(".Del").click(function () {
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
                        btn: ['确认', '取消'] /*按钮*/
                    }, function () {
                        var list = [];
                        $('.c-table tbody input:checked').each(function () {
                            list.push($(this).data('id'));
                        });
                        recycleBin.Delete(list);
                    }, function () {
                        layer.close();
                    });

                }

            });

            form.on('checkbox(allChoose)', function (data) {
                var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
                child.each(function (index, item) {
                    item.checked = data.elem.checked;
                });
                form.render('checkbox');
            });


            /*搜索框不可编辑状态转变*/
            $(".EstateNameMatch,.BuildingNameMatch").keyup(function () {
                if ($(".EstateNameMatch").eq(0).val() != "") {
                    $(".BuildingNameMatch").removeAttr("readonly", "false");
                } else {
                    $(".BuildingNameMatch").eq(0).val("");
                    $(".BuildingNameMatch").attr("readonly", "true");
                }
                if ($(".BuildingNameMatch").eq(0).val() != "") {
                    $(".RoomNoMatch").removeAttr("readonly", "false");
                } else {
                    $(".RoomNoMatch").eq(0).val("");
                    $(".RoomNoMatch").attr("readonly", "true");
                }
            });
            recycleBin.Autocomplete($(".EstateNameMatch"), 'EstateName');
            recycleBin.Autocomplete($(".BuildingNameMatch"), 'BuildingName');
            recycleBin.Autocomplete($(".RoomNoMatch"), 'RoomNo');

        },
        /*table内的按钮事件初始化*/
        InitBtnEvent: function () {

            /*恢复房源--单个*/
            $(".op-rec").click(function () {
                var $this = $(this);
                layer.confirm('确定要恢复选中的数据吗？', {
                    btn: ['确认', '取消'] /*按钮*/
                }, function () {
                    recycleBin.Restore([$this.data('id')]);
                }, function () {
                    layer.close();
                });
            });

            /*删除房源---单个*/
            $(".op-del").click(function () {
                var $this = $(this);
                layer.confirm('确定要删除勾选的数据吗？', {
                    btn: ['确认', '取消'] /*按钮*/
                }, function () {
                    recycleBin.Delete([$this.data('id')]);
                }, function () {
                    layer.close();
                });
            });

        },
        /*数据加载*/
        Load: function () {
            $(".allData").prop("checked", false);
            var data = $('#searchRecycleBin').data('search') || {};
            data['PageIndex'] = recycleBin.PageIndex;
            data['PageSize'] = recycleBin.PageSize;
            OpenLoading();
            $.ajax({
                url: "recycleBin/searchRecycleBin",
                type: 'post',
                dataType: 'json',
                contentType: "application/json;charset=utf-8",
                data: "",
                success: function (result) {
                    if (result.message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(result.message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $('tbody').empty();
                    if ($(result["Data"]).length > 0) {
                        $(result["Data"]).each(function (index, val) {
                            var time = val.UpdateTime;
                            var timestr = new Date(parseInt(time) * 1000);
                            var times = timestr.toLocaleString().replace(/年|月/g, "-").replace(/日/g, " ");
                            val.UpdateTime = times;
                        });
                        $('#recycleBinList').tmpl(result['Data']).appendTo('tbody');
                        layui.form().render('checkbox');
                        recycleBin.PagesInit(result.TotalCount);
                        if ($(".pageCount").text() != "") { $(".pageCount").text("共" + Math.ceil(result.TotalCount / 10) + "页，" + result.TotalCount + "条数据"); };
                        recycleBin.InitBtnEvent();
                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo("tbody");
                        recycleBin.PagesInit(result.TotalCount);
                    }
                    CloseLoading();
                },
                error: function () {
                    CloseLoading();
                    recycleBin.InitBtnEvent();
                    layer.msg('加载出错', { icon: 2 });
                }
            });
        },
        /*分页初始化*/
        PagesInit: function (total) {
            /*分页初始化*/
            laypage({
                cont: 'page',
                pages: Math.ceil(total / recycleBin.PageSize),
                skin: '#BC0000',
                curr: recycleBin.PageIndex,
                jump: function (obj, first) {
                    if (obj.curr == 1) {
                        $(".pageCount").text("共" + Math.ceil(total / recycleBin.PageSize) + "页，" + total + "条数据");
                    }
                    if (!first) {
                        $(".pageCount").text("共" + Math.ceil(total / recycleBin.PageSize) + "页，" + total + "条数据");
                        recycleBin.PageIndex = obj.curr;
                        recycleBin.Load();
                    }
                }
            });
        },
        /*删除*/
        Delete: function (ids) {
            var data = {};
            for (var i = 0; i < ids.length; i++) {
                data['houseIdList[' + i + ']'] = ids[i];
            }
            $.ajax({
                url: 'recycleBin/batchDeleteHouse',
                data: data,
                type: 'post',
                success: function (result) {
                    if (result.result > 0) {
                        recycleBin.Load();
                        layer.msg('删除成功', { icon: 1 });
                    } else {
                        recycleBin.Load();
                        layer.msg('删除失败', { icon: 2 });
                    }
                },
                error: function () {
                    layer.msg('删除失败', { icon: 2 });
                }
            });
        },
        /*恢复*/
        Restore: function (ids) {
            OpenLoading();
            var data = {};
            for (var i = 0; i < ids.length; i++) {
                data['houseIdList[' + i + ']'] = ids[i];
            }
            $.ajax({
                url: 'recycleBin/batchRestoreHouse',
                data: data,
                type: 'post',
                success: function (result) {
                    if (result.result > 0) {
                        recycleBin.Load();
                        layer.msg('恢复成功', { icon: 1 });
                        CloseLoading();
                    } else {
                        recycleBin.Load();
                        layer.msg('恢复失败', { icon: 2 });
                    }
                },
                error: function () {
                    layer.msg('恢复失败', { icon: 2 });
                }
            });
        },
        /*智能提示*/
        Autocomplete: function ($this, valueName) {
            $this.autocomplete({
                source: function (request, response) {
                    if ($this.attr("name") == "BuildingNameMatch") {
                        request["EstateNameMatch"] = $.trim($(".EstateNameMatch").eq(0).val());
                        request["BuildingNameMatch"] = $.trim($(".BuildingNameMatch").eq(0).val());
                        ajaxUrl = "/RecycleBin/estate-recycle-bin-clearrepetitionbuiding";
                    } else if ($this.attr("name") == "EstateNameMatch") {
                        request["EstateNameMatch"] = $.trim($(".EstateNameMatch").eq(0).val());
                        ajaxUrl = "/RecycleBin/estate-recycle-bin-estateclearrepetition";
                    } else {
                        request["EstateNameMatch"] = $.trim($(".EstateNameMatch").eq(0).val());
                        request["BuildingNameMatch"] = $.trim($(".BuildingNameMatch").eq(0).val());
                        request["RoomNoMatch"] = $.trim($(".RoomNoMatch").eq(0).val());
                        ajaxUrl = "/RecycleBin/estate-recycle-bin-clearrepetitionroom";
                    }
                    request["PageIndex"] = 1;
                    request["PageSize"] = 9999;
                    $.ajax({
                        type: "POST",
                        url: ajaxUrl,
                        data: request,
                        success: function (res) {
                            var obj = res;
                            response($.map(obj, function (item) {
                                if ($this.attr("name") == "EstateNameMatch") {
                                    return { label: item[valueName] + " " + item.DistrictName + " " + item.ZoneName, value: item[valueName] }
                                } else {
                                    return { label: item[valueName] }
                                }

                            }));
                        }
                    });
                },
                select: function (event, ui) {
                    $(event.target).attr("isselect", "true");
                }
            }).click(function () {
                $(this).autocomplete("search");
            });
        }
    }
    /*恢复全选框状态*/
    form.on('checkbox(Recycheckche)', function (data) {
        var len = $(".c-table .layui-form-checked").length;
        if (len <= 1) {
            $(".allData").prop("checked", false);
            layui.use('form', function () {
                var form = layui.form();
                form.render("checkbox");
            });
        }
    });

    recycleBin.Init();
});