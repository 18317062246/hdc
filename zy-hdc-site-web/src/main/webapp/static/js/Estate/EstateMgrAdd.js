/// <reference path="../jquery-1.8.3.min.js" />

$(function () {
    if ($("input[name='MarketLevel']").val() == 3) { //只有二手楼盘有
        //初始化时间控件
        layui.use('laydate', function () {
            var laydate = layui.laydate;
            var start = {
                min: '2000-06-16 '
                , max: '2099-06-16 '
                , istoday: true
                , choose: function (datas) {
                    end.min = datas; /*开始日选好后，重置结束日的最小日期*/
                    end.start = datas /*将结束日的初始值设定为开始日*/
                }
            };

            var end = {
                min: '2000-06-16 '
                , max: '2099-06-16 '
                , istoday: true
                , choose: function (datas) {
                    start.max = datas; /*结束日选好后，重置开始日的最大日期*/
                }
            };

            var startTimeEle = document.getElementById('LAY_demorange_s');
            if (startTimeEle) {
                startTimeEle.onclick = function () {
                    start.elem = this;
                    laydate(start);
                }
            }
            var endTimeEle = document.getElementById('LAY_demorange_e');
            if (endTimeEle) {
                endTimeEle.onclick = function () {
                    end.elem = this
                    laydate(end);
                }
            }
        });
    }
    //初始化页面字典参数值项
    dictItemsInit();
    //设置地理片区
    var setRegionByDistrict = function (regionObj, id) {
        var districtId = id;
        if (districtId == "all") return;
        if (!(districtId > 0)) {
            layer.msg("此项值无效，请刷新重试！", { icon: 2 });
            return;
        }
        dicItems.seltInit(regionObj, "Zone", function (n, i) { return n.DistrictID == districtId; });
        layui.use('form', function () {
            var form = layui.form();
            form.render("select");
        });
    }

    //设置板块
    var setSectionByDistrict = function (sectionObj, id) {
        var districtId = id;
        if (districtId == "all") return;
        if (!(districtId > 0)) {
            layer.msg("此项值无效，请刷新重试！", { icon: 2 });
            return;
        }
        dicItems.seltInit(sectionObj, "Gscope", function (n, i) { return n.DistrictID == districtId; });
        layui.use('form', function () {
            var form = layui.form();
            form.render("select");
        });
    }
    //设置站点
    var setStationByLine = function (stationObj, id) {
        var lineId = id;
        if (lineId == "all") return;
        if (!(lineId > 0)) {
            layer.msg("此项值无效，请刷新重试！", { icon: 2 });
            return;
        }
        dicItems.seltInit(stationObj, "Station", function (n, i) { return n.LineID == lineId; });
        layui.use('form', function () {
            var form = layui.form();
            form.render("select");
        });
    }

    var checkEstateName = function (districtId, chkName, callback) {
        if (!(districtId > 0)) {
            return false;
        }
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/EstateManage/estate-check-estatename",
            data: { "districtId": districtId, "estateName": chkName },
            success: function (res) {
                if (res.ResultNo == "0") {
                    callback(res.Result);
                } else {
                    layer.msg("楼盘名检索错误:" + res.Message, { icon: 2 });
                }
                CloseLoading();
            },
            error: function () {
                layer.msg('楼盘名检测,请求异常错误', { icon: 3 });
                CloseLoading();
            }
        });
    }

    //控件初始化 表单、菜单、分页组件等
    layui.use('element', function () {
        var element = layui.element();
    });

    layui.use(['form', 'laydate'], function () {
        var $ = layui.jquery,
            form = layui.form(),
            laydate = layui.laydate;

        //一手楼盘和二手楼盘添加
        form.on('submit(estateadd)', function (data) {
            var tItem = data.elem,
                isBuild = $(tItem).attr("isBuild");
            OpenLoading();
            for (var i = 0; i < data.field.length; i++) {
                if (data.field[i]["name"] == "ProxyBeginTime" && data.field[i]["value"] != "") {
                    var startTime = Date.parse(data.field[i]["value"]);
                    data.field[i]["value"] = startTime / 1000;
                }
                if (data.field[i]["name"] == "ProxyEndTime" && data.field[i]["value"] != "") {
                    var endTime = Date.parse(data.field[i]["value"]);
                    data.field[i]["value"] = endTime / 1000;
                }
            }
            $.ajax({
                url: "/EstateManage/estate-addnew",
                type: "POST",
                data: data.field,
                success: function (res) {
                    if (res.ResultNo == "0") {
                        if (isBuild) {
                            var buildUrl = isBuild + "?estId=" + res.Result;
                            layer.msg('添加成功！', {
                                icon: 1,
                                time: 0, //20s后自动关闭
                                btn: ['确定'],
                                success: function (layero) {
                                    var btn = layero.find('.layui-layer-btn');
                                    btn.find('.layui-layer-btn0').attr({
                                        href: buildUrl
                                        , target: '_blank'
                                    });
                                }
                            });
                        } else {
                            layer.msg('新增成功', { icon: 1 });
                            $(".SchoolImg").attr("src", "../Resource/img/addimg.png");
                            layer.confirm('添加成功！是否继续添加？', {
                                btn: ['继续添加', '关闭本页'] //按钮
                            }, function () {
                                location.reload();
                            }, function () {
                                window.close();
                            });
                        }
                    } else {
                        layer.msg(res.Message, { icon: 2 });
                    }
                    CloseLoading();
                },
                error: function () {
                    layer.msg('未知错误', { icon: 3 });
                    CloseLoading();
                }
            });
        });
        //一手楼盘监听
        form.on('checkbox(IsNewEstate)', function (data) {
            var check = document.getElementById("IsNewEstate").checked;
            if (check == true) {
                $(".averagePrice").attr("lay-verify", 'required|floatNum');
            } else {
                $(".averagePrice").attr("lay-verify", 'rangeFloat');
                //不必填时 去掉提示文字
                var avgPrice = document.getElementsByClassName("averagePrice")[0];
                form.eTipsClose(avgPrice, "required");
                form.eTipsClose(avgPrice, "floatNum");
            }
        })

        //地铁线路监听
        form.on('select(SelectLine)', function (data) {
            var thisInLine = $(this).parents(".metro_group")[0] || $();
            var stationItem = $(thisInLine).find("select[name='SubWayStation']")[0];
            $(stationItem).html("<option value='all'>-请选择-</opton>");
            var tempItem = stationItem;
            if (data.value > 0) {
                tempItem = $(stationItem).attr("required", "");
                setStationByLine(tempItem, data.value); //设置地铁
            }
            else {
                $(stationItem).removeAttr("required");  //此处为必填属性表示，为中间显示属性，不为验证类型
                form.tempTipsChk({ vtype: "required_selt_pro" }, $(stationItem));  // 类别取消，防止与本地验证冲突取消
                layui.use('form', function () {
                    var form = layui.form();
                    form.render("select");
                });
            }

        });
        //地铁站点选择侦听
        form.on('select(SelectStation)', function (data) {
            var thisStation = $(this).parents(".metro_group")[0] || $();
            var stationItem = $(thisStation).siblings(".metro_group")
                .find("select[name='SubWayStation']");
            var isHav = false;
            $.each(stationItem, function (i, e) {
                if (e.value == data.value && !(data.value == "all" || data.value == "on")) {
                    isHav = true;
                }
            });
            if (isHav) {
                $(data.elem).val("all");
                layer.msg("存在相同站点！");
                layui.use('form', function () {
                    var form = layui.form();
                    form.render("select");
                });
            }
        });

        //行政区选择监听 
        form.on('select(EstateDistrictSelect)', function (data) {
            var thisInLine = $(this).parents(".layui-inline")[0] || $();
            var zoneItem = $(thisInLine).siblings(".layui-inline").find("select[name='ZoneID']")[0];
            var gscopeItem = $(thisInLine).siblings(".layui-inline").find("select[name='GscopeID']")[0];
            $(zoneItem).html("<option value='all'>-请选择-</opton>");
            $(gscopeItem).html("<option value='all'>-请选择-</opton>");
            setRegionByDistrict(zoneItem, data.value);
            setSectionByDistrict(gscopeItem, data.value);
        });


        //新增栋座信息
        form.on('radio(dztype)', function (data) {
            if (data.value == "3") {
                $(this).parent().find(".item-house").hide();
                $(this).parent().find(".item-car").show();
            } else {
                $(this).parent().find(".item-house").show();
                $(this).parent().find(".item-car").hide();
            }
        });


        var chkEstCall = function (tobj) {
            var eObj = $(tobj);
            var etips = $(eObj).parent().find(form.etipElem);
            var districtObj = $(eObj).parents(".layui-form:eq(0)").find('select[name="DistrictID"]'),
                districtVal = $(districtObj).val();
            var estName = $(eObj).val();
            if (districtVal > 0 && $.trim(estName).length > 0 && !etips[0]) {
                checkEstateName(districtVal, estName, function (r) {
                    if (r == true) {
                        form.tempEtips({ vtype: "ajax_chkestate", msg: "此行政区存在相同楼盘！" }, $(eObj));
                    } else {
                        form.tempTipsChk({ vtype: "ajax_chkestate" }, $(eObj));  // 类别取消，防止与本地验证冲突取消
                    }
                });
            }
        }

        form.LoadInit("#EstateAdd", function (t, velem, vitems, ae) {
            //此处为定向绑定
            //var iput = $(vitems).filter("input");
            //$(iput).blur(function (e) {
            //    form.chkVerify($(this));
            //});
            //var selt = $(v).filter("select");
            //$(selt).change(function (e) {
            //    form.chkVerify($(this));
            //});


            $('#EstateAdd input[name="EstateName"]:eq(0)').blur(function (e) {
                chkEstCall($(this));
            }).change(function (e) {
                var eObj = $(this);
                form.eTipsClose($(eObj), "ajax_chkestate");  // 类别取消，防止与本地验证冲突取消
            });
            var schoolItems = $('#EstateAdd input[name="EstateSchool"]');
            school.autoComplete(schoolItems);

            var developerItems = $('#EstateAdd input[name="Developer"]');
            developer.autoComplete(developerItems);
            $('#EstateAdd select[name="DistrictID"]:eq(0)').change(function (e) {
                var estObj = $('#EstateAdd input[name="EstateName"]:eq(0)');
                if (!estObj && $(this).val() > 0) {
                    chkEstCall(estObj);
                }
            });

            var iputElem = "input" + velem;
            $("#EstateAdd").on("blur", iputElem, function () {
                form.chkVerify($(this));
            });
            var seltElem = "select" + velem;
            $("#EstateAdd").on("change", seltElem, function () {
                form.chkVerify($(this));
            });
        });

        form.verify({
            required_selt_pro: function (value, item) {  //此验证做指向性属性验证 -- 针对select  （可扩充类似属性验证）
                var requiredt = $(item).attr("required");
                if (requiredt && ($.trim(value).length <= 0 || value == "on" || value == "all")) {
                    return "此项不能为空,请选择一项！";
                }
            },
            required_hid_id_val: function (value, item) {
                var hidObj = $(item).attr("link"),
                    hidVal = $(item).parent().find(hidObj).val(),
                    tVal = $(item).val();
                if ($.trim(tVal).length > 0) {
                    if (!(hidVal > 0)) {
                        return "请从下拉选择中选择完整项！";
                    }
                }
            },
            check_req_ajax: function (value, item) {
                if ($.trim(value).length > 0) {
                    chkEstCall($(item));
                }
            },
            dateYear: function (value, item) {
                if (!($.trim(value).length > 0)) {
                    return;
                }
                var reg = /^[1-2]\d{3}$/;
                if (!reg.test(value)) {
                    return "请输入正确的年份!";
                }
            },
        });
    });

    var school = {};
    school.autoComplete = function (schoolObjs) {
        $(schoolObjs).autocomplete({
            minLength: 0,
            source: function (request, response) {
                var districtObj = $("#EstateAdd").find('select[name="DistrictID"]'),
                    districtVal = $(districtObj).val();
                if (!(districtVal > 0)) {
                    return;
                }
                $.ajax({
                    type: "POST",
                    url: "/SchoolManage/dic-searchschool-list",
                    data: { index: 1, DistricId: districtVal, SchoolNameM: request.term },
                    success: function (res) {
                        var data = res["Data"];
                        response($.map(data, function (item) {
                            return { label: item.SchoolName, value: item.SchoolName, EstID: item.SchoolID }
                        }));
                    }
                });
            },
            select: function (event, ui) {
                var tObjLineItem = $(event.target).parents(".group_box:eq(0)");
                var hidVal = $(tObjLineItem).find('input[name="EstateSchoolID"]');
                var isHav = false;
                $.each(hidVal, function (i, e) {
                    if (ui.item.EstID == e.value) {
                        isHav = true;
                        layer.msg("存在相同学校,选择无效！");
                        return true;
                    }
                });
                if (!isHav) {
                    $(event.target).attr("isselect", "true");
                    $(this).parent().find('input[name="EstateSchoolID"]:eq(0)').val(ui.item.EstID);
                } else {
                    $(event.target).val("");
                }
            }
        }).keyup(function (e) {
            $(this).parent().find('input[name="EstateSchoolID"]:eq(0)').val("");
        }).dblclick(function () {
            $(this).autocomplete("search");
        });
    }

    var developer = {};
    developer.autoComplete = function (developerObj) {
        $(developerObj).autocomplete({
            minLength: 1,
            source: function (request, response) {
                $.ajax({
                    type: "POST",
                    url: "/DictionaryList/selectTopItem",
                    data: { top: 10, type:"Developer", keyword: request.term },
                    success: function (res) {
                        if (res != undefined || res != null) {
                            response($.map(res, function (item) {
                                return { label: item.ItemName, value: item.ItemName }
                            }));
                        } else {
                            layer.msg(res.Message || "房企名称信息拉取失败！");
                        }
                    }
                });
            },
            select: function (event, ui) {
                $(event.target).attr("isselect", "true"); 
                $(this).parent().find('input[name="Developer"]:eq(0)').val(ui.item.EstID);
            }
        }).dblclick(function () {
            $(this).autocomplete("search");
        });
    }

    ////添加一项栋座信息
    //$("body").on("click", ".btn_AddOneItem", function () {

    //    var checked = $(this).parent().parent().find(".layui-form-radioed");
    //    var list = $(this).parent().parent().prop("outerHTML");
    //    $(this).parent().parent().parent().append(list);
    //    $(".btn_AddOneItem ").last().attr("class", " layui-btn-danger btn_DelOneItem layui-btn").text("删除该项");
    //    var radio = $(this).parent().parent().parent().find("input[type='radio']");
    //    radio.eq(-1).attr("name", radio.length);
    //    radio.eq(-2).attr("name", radio.length)
    //    radio.eq(-3).attr("name", radio.length)
    //    radio.eq(-4).attr("name", radio.length)
    //    checked.click();
    //    $(".item-house").last().show();
    //    $(".item-car").last().hide();

    //    layui.use('form', function () {
    //        var $ = layui.jquery,
    //        form = layui.form();
    //        form.render();

    //    });



    //})

    ////移除一项栋座信息
    //$("body").on("click", ".btn_DelOneItem", function () {
    //    $(this).parent().parent().remove();
    //})

    ////保存栋座信息
    //$(".sub_dz").click(function () {
    //    //执行添加逻辑。。。
    //    layer.confirm('添加成功！是否继续添加？', {
    //        btn: ['继续添加', '关闭本页'] //按钮
    //    }, function () {
    //        location.reload();
    //    }, function () {
    //        window.close();
    //    });

    //})


    ////批量新增栋座信息
    //$(".pladd").click(function () {
    //    var index = layer.open({
    //        title: "批量添加栋座信息",
    //        type: 1,
    //        skin: 'layui-layer-demo', //样式类名
    //        anim: 2,
    //        scrollbar: false,
    //        area: ['590px', '440px'],
    //        content: $(".batchAddTemplate").html()
    //    });
    //    //取消编辑楼盘数据
    //    $(".cancelAdd").click(function () {
    //        layer.close(index);
    //    })

    //    //动态加载后 重新渲染from控件
    //    layui.use('form', function () {
    //        var $ = layui.jquery,
    //            form = layui.form();
    //        form.render();
    //    });
    //})

    //添加楼盘别名
    $(".container").on("click", ".item-addlpName", function () {
        var gbs = $(this).parents(".layui-form:eq(0)").find(".group_box.restatealias .item-group");
        if ($(gbs).length >= 10) {
            layer.alert("最多只能添加10个楼盘别名");
        } else {
            var html = $("#REstateAliasTD").html();
            $(this).parents(".layui-form:eq(0)").find(".group_box.restatealias").append(html);
            //$(this).parents(".group_box:eq(0)").append(html);
        }
    })

    $(".container").on("click", ".item-dellpName", function () {
        $(this).parent().parent().remove()

    })
    //添加学校
    $(".container").on("click", ".item-addschool", function () {
        var gbs = $(this).parents(".group_box:eq(0)").find(".item-group");
        if ($(gbs).length >= 10) {
            layer.alert("最多只能添加10个学校");
        } else {
            var html = $($("#EstateSchoolTD").html());
            var schoolItem = html.find('input[name="EstateSchool"]');
            school.autoComplete(schoolItem);
            $(this).parents(".group_box:eq(0)").append(html);
        }
    })

    //删除学校
    $(".container").on("click", ".item-delschool", function () {
        $(this).parent().parent().remove();

    })

    //添加地铁
    $(".container").on("click", ".item-addmetro", function () {

        var gbs = $(this).parents(".metro_box:eq(0)").find(".metro_group");
        if ($(gbs).length >= 10) {
            layer.alert("最多只能添加10个地铁线路");
        } else {
            var temSubWay = $($("#LineSelectTep").html());
            var lineObj = $(temSubWay).find('select[lay-filter="SelectLine"]');
            dicItems.seltInit($(lineObj), "Line");
            $(this).parents(".metro_box:eq(0)").append(temSubWay);
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render("select");
            });
        }
    })
    //删除地铁
    $(".container").on("click", ".item-delmetro", function () {
        $(this).parent().parent().remove();
    })

});


dictItemsInit = function () {
    dicItems.seltSet('select[lay-filter="SelectLine"]', { dicType: "Line" }, { dataN: "LineName", valN: "LineID" });
    dicItems.seltCInit('select[name="PropertyRight"]',
        dicItems.defConfig.EnumItem, function (n, i) {
            return n.EnumName == "PropertyRight"
        });
    dicItems.seltInit('select[lay-filter="EstateDistrictSelect"]', "District");  //行政区
    dicItems.seltEnumItemsInit('select[name="ArchitectureType"]', function (n, i) {
        return n.EnumName == "ArchitectureType"  //物业类型
    });
    dicItems.seltEnumItemsInit('select[name="ArchitecturalStructure"]', function (n, i) {
        return n.EnumName == "ArchitecturalStructure"  //建筑结构
    });
    dicItems.seltEnumItemsInit('select[name="HeatingType"]', function (n, i) {
        return n.EnumName == "HeatingType"  //供暖类型
    });
    dicItems.seltEnumItemsInit('select[name="PropertyUsage"]', function (n, i) {
        return n.EnumName == "PropertyUsage" //物业用途
    });
    dicItems.seltEnumItemsInit('select[name="RoomNoRule"]', function (n, i) {
        return n.EnumName == "RoomNoRule" //房号规则
    });
    dicItems.seltEnumItemsInit('select[name="EstateType"]', function (n, i) {
        return n.EnumName == "EstateType" //楼盘类型
    });
    dicItems.seltEnumItemsInit('select[name="DwellingType"]', function (n, i) {
        return n.EnumName == "DwellingType" //住宅类型
    });
    dicItems.seltEnumItemsInit('select[name="StairType"]', function (n, i) {
        return n.EnumName == "StairType" //楼盘类型
    });
    dicItems.seltEnumItemsInit('select[name="DecorationSituation"]', function (n, i) {
        return n.EnumName == "Fitment"  //装修状况
    });
}