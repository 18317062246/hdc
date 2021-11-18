var buildingType = {
    buildingTypeRadio: [],
    radiosDefaultCheck: "住宅",

    radioORM: {
        "$default": ".item-defbuilding",
        "车位": ".item-car"
    }
};

buildingType.radioInit = function ($box, isBatch) {
    var data = dicItems.getEnumItems(function (n, i) { return n.EnumName == "BuildingType"; });
    if (isBatch) {
        for (var i = 0; i <= data.length; i++) {
            if (data[i].ItemName === '车位') {
                data.splice(i, 1);
                break;
            }
        }
    }
    var templHtml = this.radiosHtmlInit(data);
    $box.html(templHtml);
    this.radioEventInit($box);
}

buildingType.radiosHtmlInit = function (data, defaultSelect) {
    var $templHtml = $("<div>"), flag = false;
    $.each(data, function (i, e) {
        var name = $.trim(e.ItemName), id = e.ItemID, isCheck = false;
        if (name.length === 0 || id === 0) {
            return;
        }
        //是否是指定的默认选中值
        if ((defaultSelect && ((id == defaultSelect) || (name.indexOf(defaultSelect) > -1)))
            //未指定默认值时,判断是否是默认选中值
            || (!defaultSelect && name.indexOf(buildingType.radiosDefaultCheck) > -1)) {
            flag = true;
            isCheck = true;
        }
        var $templ = $('<input type="radio" name="BuildingType" value="' + id + '" title="' + name + '"' + (isCheck ? 'checked="checked"' : "") + ' lay-filter="dztype" />');
        $templHtml.append($templ);
    });
    if (!flag) {
        $templHtml.find("input[type='radio']:eq(0)").attr("checked", "checked");
    }
    return $templHtml;
}

buildingType.radioEventInit = function ($box) {
    $("body").on("click", $box.selector + " input", function () {
        var form = $(this).parents(".buildingitembox");
        //不知道隐藏的是什么.原本就有的代码
        var tips = form.find("[tipsId]");
        $(tips).each(function (i, e) {
            layer.close($(e).attr("tipsId"));
        });

        var isDefault = true;
        for (var item in buildingType.radioORM) {
            var $ele = form.find(buildingType.radioORM[item]);
            if (this.title === item) {
                isDefault = false;
                $ele.show();
            } else {
                $ele.hide();
            }
        }
        if (isDefault) {
            var $defaultEle = form.find(buildingType.radioORM['$default']);
            $defaultEle.show();
        }
    });
}

var buildingAdd = {
    error: "",
    estateId: 0,
    type: 0,
    marketLevel: 0,
    districtId: 0
};
buildingAdd.entity = function () {

    this.IsInheritUpdate = "";  //  是否允许继承（二手）

    this.CertName = ""; //栋座产权名
    this.ArchitectureType = "";//建筑类型
    this.BuildingName = "";//栋座名称
    this.TotalFloors = "";// 栋座总楼层
    this.StartFloor = "";//起始楼层
    this.BasementFloor = "";//地下室层数（一手）
    this.PropertyUsage = "";//物业类型
    this.BuildingType = "";//栋楼类型
    this.ArchitecturalStructure = "";//建筑结构  
    this.PropertyManagementFee = "";//管理费
    this.ElevatorRoomNumber = "";//总户数
    this.ElevatorNumber = "";//梯数
    this.StairType = "";//楼梯类型
    this.HeatingType = "";//供暖类型
    this.EstateID = ""; //当前侗族所属id
    this.RoomNoRule = "";//房号规则
    this.EstatePortName = [];// 对应端口对应名称
    this.EstatePortVal = [];//对应端口值
    this.PropertyRightYears = "";//产权年限
    this.WaterType = "";//用水类型
    this.ElectricityType = "";//用电类型
    this.IsPublicHouse = "";//公租楼盘
    this.BuildingSchoolID = [];//对口学校
}
$(function () {
    if (buildingAdd.marketLevel == 3) {
        $(".dz-opbtn").css("line-height", "500px");
        $(".dz-opbtn").css("height", "500px");
    }
    dicItems.seltEnumItemsInit('select[name="StairType"]', function (n, i) {
        return n.EnumName == "StairType" //楼盘类型
    });
    dicItems.seltEnumItemsInit('select[name="PropertyUsage"]', function (n, i) {
        return n.EnumName == "PropertyUsage" //物业类型
    });
    dicItems.seltEnumItemsInit('select[name="ArchitecturalStructure"]', function (n, i) {
        return n.EnumName == "ArchitecturalStructure"  //建筑结构
    });
    dicItems.seltEnumItemsInit('select[name="HeatingType"]', function (n, i) {
        return n.EnumName == "HeatingType"  //供暖类型
    });
    dicItems.seltEnumItemsInit('select[name="ArchitectureType"]', function (n, i) {
        return n.EnumName == "ArchitectureType" //建筑类型
    });
    dicItems.seltEnumItemsInit('select[name="RoomNoRule"]', function (n, i) {
        return n.EnumName == "RoomNoRule" //房号规则
    });
    dicItems.seltCInit('select[name="BuildingNamePostfix"]',
        dicItems.defConfig.BuildingNoSuffixSelt, function (n, i) {
            return n.EnumName == "BuildingNoSuffix"
        }); //房间后缀初始化

    buildingType.radioInit($(".buildingTypeSelt"));

    buildingType.radioInit($(".buildingTypeSelt_Batch"), true);

    /*值初始化*/
    var seltItems = $("#buildingAdd select[bindsel]");
    bindSet(seltItems);

    //控件初始化 表单、菜单、分页组件等
    layui.use('element', function () {
        var element = layui.element();

    });

    function bindSet(obj) {
        obj = obj || {};
        $.each(obj, function (i, e) {
            var temp = $(e).attr("bindsel");   //当前菜单项值
            $(e).val(temp);
        }
        );
    }


    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        //全选 
        form.on('checkbox(allChoose)', function (data) {
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });

        form.on("submit(buildingbatchadd)", function (data) {
            if (buildingAdd.estateId <= 0) {
                layer.msg('当前楼盘信息异常，尝试刷新重试！', { icon: 2 });
                return false;
            }
            var jsonstr = { 'name': 'EstateID', 'value': buildingAdd.estateId };
            data.field.push(jsonstr);
            var item = data.field;
            CloseLoading();
            $.ajax({
                type: "POST",
                url: "/EstateManage/est-building-batchgenerate",
                data: item,
                success: function (res) {
                    if (res.ResultNo == 0) {
                        layer.msg('添加成功！', { icon: 1 });
                        layer.close(buildingAdd.bacthOpenIndex);
                    } else {
                        buildingAdd.error = res.Result;
                        layer.msg("批量生成失败:" + (res.Message || ""), { icon: 2 });
                    }
                    CloseLoading();
                },
                error: function () {
                    layer.msg('请求异常错误', { icon: 3 });
                    CloseLoading();
                }
            });
            return false;
        });

        form.LoadInitDef("#buildingAddItems", function (t, tbody, velem) {

            var schoolItems = $('#buildingAddItems input[name="BuildingSchool"]');
            school.autoComplete(schoolItems);
            //.form-addDz:eq(0) .dz-item:visible
            var iputElem = "input" + velem;
            $(tbody).on("blur", iputElem, function () {
                form.chkVerify($(this));
            });
            var seltElem = "select" + velem;
            $(tbody).on("change", seltElem, function () {
                form.chkVerify($(this));
            });
            $(tbody).find(".sub_dz").click(function () {
                var dzItemL = $(tbody).find(".dz-item:visible");
                var focusChk = false,
                    verifyElem = $(dzItemL).find(velem);
                $.each(verifyElem, function (_, item) {
                    var temChk = t.chkVerify(this);
                    if (!focusChk && !temChk) {
                        focusChk = !temChk;
                        $(this).focus();
                    }
                });

                var isVerifyC = $(dzItemL).find(t.etipElem);
                if (isVerifyC.length > 0) {
                    return;
                }
                var subData = [];
                $.each(dzItemL, function (i, e) {
                    var itemD = new buildingAdd.entity();
                    itemD.EstateID = buildingAdd.estateId;

                    itemD.BasementFloor = $(e).find('input[name="BasementFloor"]').val();//地下室层数（一手）
                    itemD.IsInheritUpdate = $(e).find('input[name="IsInheritUpdate"]:checked').val();// 是否允许继承（二手）

                    itemD.CertName = $(e).find('input[name="CertName"]').val();//栋座产权名
                    itemD.BuildingName = $(e).find('input[name="BuildingName"]').val();
                    itemD.TotalFloors = $(e).find('input[name="TotalFloors"]').val();
                    itemD.StartFloor = $(e).find('input[name="StartFloor"]').val();
                    itemD.StairType = $(e).find('select[name="StairType"]').val();
                    itemD.ArchitecturalStructure = $(e).find('select[name="ArchitecturalStructure"]').val();
                    itemD.PropertyManagementFee = $(e).find('input[name="PropertyManagementFee"]').val();//管理费
                    itemD.HeatingType = $(e).find('select[name="HeatingType"]').val();
                    itemD.ElevatorNumber = $(e).find('input[name="ElevatorNumber"]').val();
                    itemD.ElevatorRoomNumber = $(e).find('input[name="ElevatorRoomNumber"]').val();
                    itemD.PropertyUsage = $(e).find('select[name="PropertyUsage"]').val();//物业类型
                    itemD.ArchitectureType = $(e).find('select[name="ArchitectureType"]').val();//建筑类型
                    itemD.BuildingType = $(e).siblings(".buildingTypeSelt").find("input:checked").val();
                    itemD.CompleteYear = $(e).find('input[name="CompleteYear"]').val();//竣工年代
                    itemD.RoomNoRule = $(e).find('select[name="RoomNoRule"]').val();//建筑类型
                    $(e).find('input[name="EstatePortName"]').each(function () {
                        itemD.EstatePortName.push($(this).val());//对应端口对应名称
                    });
                    $(e).find('input[name="EstatePortVal"]').each(function () {
                        itemD.EstatePortVal.push($(this).val());//对应端口值
                    });
                    $(e).find('input[name="BuildingSchoolID"]').each(function () {
                        if ($(this).val() != null && $(this).val() != "") {
                            itemD.BuildingSchoolID.push($(this).val());//对口学校
                        }
                    });
                    itemD.PropertyRightYears = $(e).find('select[name="PropertyRightYears"]').val();//产权年限
                    itemD.WaterType = $(e).find('select[name="WaterType"]').val();//用水类型
                    itemD.ElectricityType = $(e).find('select[name="ElectricityType"]').val();//用电类型
                    itemD.IsPublicHouse = $(e).find(".isPublicHouseSelt").find("input:checked").val();//1是 0否 公共租盘
                    subData[subData.length] = itemD;
                });

                if (subData.length > 0) {
                    OpenLoading();
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/est-building-add-save",
                        data: { jsonData: JSON.stringify(subData) },
                        success: function (res) {
                            if (res.ResultNo == 0) {
                                //执行添加逻辑。。。
                                layer.confirm('添加成功！是否继续添加？', {
                                    btn: ['继续添加', '关闭本页'] //按钮
                                }, function () {
                                    location.reload();
                                }, function () {
                                    window.close();
                                });
                            } else {
                                buildingAdd.error = res.Result;
                                layer.msg(res.Message, { icon: 2 });
                            }
                            CloseLoading();
                        },
                        error: function () {
                            layer.msg('请求异常错误', { icon: 3 });
                            CloseLoading();
                        }
                    });
                }
            });

            form.verify({
                max_number: function (value, item) {
                    //reg = /(^\d+$)|(^(-?)\d+$)|(^(\s+)$)/;
                    //if(!reg.test(value)){
                    //    return "此项必须输入数字！";
                    //}
                    if (!($.trim(value).length > 0)) {
                        return;
                    }//提前拦截，避免后续""空字符特出的操作
                    var reg = this.number(value, item);
                    if (reg && reg.length > 0) {
                        return reg;
                    }
                    var min_number = $(item).attr("min_number");
                    var minVal = "";
                    if ((min_number - 0).toString() != "NaN") {
                        minVal = min_number;
                    } else {
                        var tempObj = $(item).parents(".layui-form:eq(0)").find(min_number);
                        var minObj = $($(tempObj)[0]);
                        minVal = $(minObj).val();
                        if ($.trim(minVal).length > 0 && (value < (minVal - 0))) {
                            var tempVal = item.val();
                            $(item).val(minObj.val()).focus();
                            $(minObj).val(tempVal).focus();

                            return;
                        }
                    }
                    if ($.trim(minVal).length > 0 && (value <= (minVal - 0))) {
                        return ("此项值必须大于" + minVal + "的值！");
                    }
                },
                min_number: function (value, item) {
                    //var  reg = /(^\d+$)|(^(-?)\d+$)|(^(\s+)$)/;
                    //if (!reg.test(value)) {
                    //    return "此项必须输入数字！";
                    //}
                    if (!($.trim(value).length > 0)) {
                        return;
                    } //提前拦截，避免后续""空字符特出的操作
                    var reg = this.number(value, item);
                    if (reg && reg.length > 0) {
                        return reg;
                    }
                    var max_number = $(item).attr("max_number");
                    var maxVal = "";
                    if ((max_number - 0).toString() != "NaN") {
                        maxVal = max_number;
                    } else {
                        var tempObj = $(item).parents(".layui-form:eq(0)").find(max_number);
                        var maxObj = $($(tempObj)[0]);
                        maxVal = maxObj.val();
                        if ((value > (maxVal - 0)) && $.trim(maxVal).length > 0) {
                            var tempVal = item.val();
                            $(item).val(maxObj.val()).focus();
                            $(maxObj).val(tempVal).focus();
                            return;
                        }
                    }
                    if ($.trim(maxVal).length > 0 && (value >= (maxVal - 0))) {
                        return "此项值必须小于" + maxVal + "的值！";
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
                }
            });
        });
    });

    //学校
    var school = {};
    school.autoComplete = function (schoolObjs) {
        $(schoolObjs).autocomplete({
            minLength: 0,
            source: function (request, response) {
                if (!(buildingAdd.districtId > 0)) {
                    return;
                }
                $.ajax({
                    type: "POST",
                    url: "/SchoolManage/dic-searchschool-list",
                    data: { index: 1, DistricId: buildingAdd.districtId, SchoolNameM: request.term },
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
                var hidVal = $(tObjLineItem).find('input[name="BuildingSchoolID"]');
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
                    $(this).parent().find('input[name="BuildingSchoolID"]:eq(0)').val(ui.item.EstID);
                } else {
                    $(event.target).val("");
                }
            }
        }).keyup(function (e) {
            $(this).parent().find('input[name="BuildingSchoolID"]:eq(0)').val("");
        }).dblclick(function () {
            $(this).autocomplete("search");
        });
    }


    //添加学校
    $("body").on("click", ".item-addschool", function () {
        var gbs = $(this).parents(".group_box:eq(0)").find(".item-group");
        if ($(gbs).length >= 10) {
            layer.alert("最多只能添加10个学校");
        } else {
            var html = $($("#BuildingSchoolTD").html());
            var schoolItem = html.find('input[name="BuildingSchool"]');
            school.autoComplete(schoolItem);
            $(this).parents(".group_box:eq(0)").append(html);
        }
    })
    //删除学校
    $("body").on("click", ".item-delschool", function () {
        $(this).parent().parent().remove();
    })


    //添加一项栋座信息
    $("body").on("click", ".btn_AddOneItem", function () {

        var tformBox = $(this).parents("form:eq(0)");
        var checked = $(tformBox).find(".layui-form-radioed");
        var list = $(this).parent().parent().prop("outerHTML");
        var temp = $(list);
        $(temp).find(".item-defbuilding").show();
        $(temp).find(".item-car").hide();
        $(this).parents(".form-addDz:eq(0)").append($(temp)[0]);
        $(".btn_AddOneItem ").last().attr("class", "btn_DelOneItem dz-opbtn").text("-");
        var radio = $(this).parents("form:eq(0)").find("input[name='BuildingType']");
        radio.attr("name", "BuildingType");
        var seltInitItems = $(temp).find("select[bindsel]");
        bindSet(seltInitItems);
        checked.click();

        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
    })

    //移除一项栋座信息
    $("body").on("click", ".btn_DelOneItem", function () {
        var tips = $(this).parents(".buildingitembox").find("[tipsId]")
        $(tips).each(function (i, e) {
            layer.close($(e).attr("tipsId"));
        });
        $(this).parent().parent().remove();
    })

    //批量新增栋座信息
    $(".pladd").click(function () {
        buildingAdd.bacthOpenIndex = layer.open({
            title: "批量添加栋座信息",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['600px', '520px'],
            content: "<div id='batchbuilding'>" + $("#batchAddTemplate").html() + "</div>"
        });
        var tformBox = $("#batchbuilding");
        var seltInitItems = $(tformBox).find("select[bindsel]");
        bindSet(seltInitItems);
        var schoolItems = $('#buildingItems input[name="BuildingSchool"]');
        school.autoComplete(schoolItems);
        //取消批量弹框
        $(".cancelAdd").click(function () {
            layer.close(buildingAdd.bacthOpenIndex);
        })

        //动态加载后 重新渲染from控件
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
            form.LoadInitDef("#batchbuilding", function (t, tbody, velem) {
                var iputElem = "input" + velem;
                $(tbody).on("blur", iputElem, function () {
                    form.chkVerify($(this));
                });
                var seltElem = "select" + velem;
                $(tbody).on("change", seltElem, function () {
                    form.chkVerify($(this));
                });
            });
        });
    })
});


