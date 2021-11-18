
var building = {
    index: 1,//默认初始化当前第几页,可以不填默认为1  
    //pagezt: 0,//是否已初始化分页 0当前没有初始化分页 1已初始化分页 
    pagecount: 0,
    pagesize: 15,
    searchFormD: {},
    dataBody: ".buildinglist tbody",   //数据显示部分对象选择器
    dataTempl: "#BuildingMgrHomeTD",   //模板id
    error: "",          //错误数据记录
    estateId: 0,
    marketLevel: 0,
    enumItemId: 0,
    districtId: 0
};
//栋座数据加载项$(building.dataTempl)
building.initList = function (search) {
    building.btnSetDisStyle(".building-opt.menuButton");
    building.shadeLoad();
    var data = search || {};
    data["PageIndex"] = this.index;
    $.ajax({
        type: "Post",
        url: "/EstateManage/est-building-list",
        data: data,
        success: function (res) {
            building.LoadList(res);
        },
        error: function () {
            layer.msg('异常错误', { icon: 3 });
            building.shadeClose();
        }
    });
}

building.LoadList = function (res) {
    if (res.ResultNo == 0) {
        $(building.dataBody).empty();
        var data = res.Result;
        if (data["Data"].length > 0) {
            console.log(data["Data"]);
            console.log(data["Data"][0]);
            $(data["Data"]).each(function (index, value) {
                var time = data["Data"][index].CompleteYear;
                var timestr = new Date(parseInt(time.replace("/Date(", "").replace(")/", "")));
                var times = timestr.Format("yyyy");
                data["Data"][index].CompleteYear = times;
            })
            var result = building.dataFormat(data["Data"]);
            $(building.dataTempl).tmpl(result).appendTo(building.dataBody);
            //绑定编辑按钮
            $(".building-op-edit").bind("click", building.edit);

            layui.use('form', function () {
                var form = layui.form();
                form.render("checkbox");
            });
        } else {
            var notHtml = building.notDHtml();
            $(notHtml).appendTo(building.dataBody);
        }
        var tempcount = building.pagecount;
        building.pagecount = Math.ceil(data.TotalCount / building.pagesize);
        if (tempcount != building.pagecount) {

            building.pageInit(data.TotalCount);

        }


    } else {
        layer.msg(("building" + (res.Message || '获取栋座信息错误！')), { icon: 3 });
        building.error = res.Result || "";
    }
    building.shadeClose();
}

//数据格式化
building.dataFormat = function (data) {
    $.each($(data), function (i, _item) {
        _item.DenyAdd = _item.DenyAdd == true ? "是" : "否";
        _item.DenyDelete = _item.DenyDelete == true ? "是" : "否";
        _item.StairTypeName = _item.StairTypeName || "-";
        _item.PropertyUsageName = _item.PropertyUsageName || "-";
        _item.ArchitectureTypeName = _item.ArchitectureTypeName || "-";
        //_item.Longitudes = _item.Longitudes == 0 ? "无" : _item.Longitudes;
        //_item.Latitudes = _item.Latitudes == 0 ? "无" : _item.Latitudes;
    });
    return data;
}

//无数据显示html
building.notDHtml = function () {
    var notHtml = "<tr><td colspan=" + ($(building.dataTempl).attr("length")) + ">暂无数据</td></tr>";
    return notHtml;
}

//分页初始化
building.pageInit = function (totalCount) {
    layui.use(['laypage', 'layer'], function () {
        var laypage = layui.laypage,
            layer = layui.layer;

        laypage({
            cont: 'page',
            pages: building.pagecount,
            totalcount: totalCount,
            skin: '#BC0000',
            jump: function (obj, first) {
                //得到了当前页，用于向服务端请求对应数据
                var curr = obj.curr;
                if (curr == building.index) { return; } //阻止二次查询
                building.index = curr;
                if (building.enumItemId > 0) {
                    building.buildNameBind(building.enumItemId)
                }
                else {
                    building.initList(building.searchFormD);
                }

            }
        });
    });
}


building.buildNameDimBind = function (buildObj) {
    $(buildObj).autocomplete({
        minLength: 1,
        source: function (request, response) {
            $.ajax({
                type: "POST",
                url: "/EstateManage/est-building-list",
                data: { EstateID: building.estateId, BuildingName: request.term },
                success: function (res) {
                    if (res.ResultNo == 0) {
                        var obj = res.Result || {};
                        response($.map(obj["Data"], function (item) {
                            if (item.BuildingName && item.BuildingName.length > 0) {
                                return { label: item.BuildingName, value: item.BuildingName };
                            }
                        }));
                    } else {
                        layer.msg(res.Message || "栋座信息拉取失败！");
                    }
                }
            });
        }
    }).dblclick(function () {
        $(this).autocomplete("search");
    });
}

//打开加载页面
building.shadeLoad = function (options) { loadingshade(options); }

// 关闭加载页面
building.shadeClose = function (options) { closeshade(options); }

building.openIndx = "";



//栋座编辑
building.edit = function () {
    var obj = $(this);
    var buildingId = $(this).attr("BuildingID"),
        buildingType = $(this).attr("BuildingType"),
        isCheWei = false; //是否为车位
    if (!(buildingId > 0)) {
        layer.msg("此栋座信息异常,请尝试刷新重试！", { icon: 2 });
        return;
    }
    var cheWei = dicItems.getEnumFirst(function (n, i) { return n.EnumName == 'BuildingType' && n.ItemName.indexOf("车位") > -1; });
    if (!cheWei.ItemID || !(cheWei.ItemID > 0)) {
        layer.msg("获取栋座类型失败,请尝试刷新/刷新字典参数！");
        return;
    }
    if (cheWei.ItemID == buildingType) {
        building.openIndx = layer.open({
            title: "编辑车位信息",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['700px', '300px'],
            content: "<div id='buildingedit-box'>" + $("#BuildingEditCW").html() + "</div>"
        });
        isCheWei = true;
    } else {
        //编辑 
        building.openIndx = layer.open({
            title: "编辑栋座信息",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['800px', '520px'],
            content: "<div id='buildingedit-box'>" + $("#BuildingEditHtml").html() + "</div>"
        });
    }


    building.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/est-building-edit-view",
        data: { buildingId: buildingId },
        success: function (res) {
            if (res.ResultNo == "0") {
                var item = res.Result || [];
                var editObj = $("#buildingedit-box");

                $(editObj).find("input[name='BuildingID']").val(item.BuildingID);
                $(editObj).find("input[name='TotalFloors']").val(item.TotalFloors);
                $(editObj).find("input[name='BuildingName']").val(item.BuildingName);//栋座名称
                if (item.DenyAdd == true) {
                    $(editObj).find("input[name='DenyAdd']").attr("checked", item.DenyAdd);
                }
                if (item.DenyDelete == true) {
                    $(editObj).find("input[name='DenyDelete']").attr("checked", item.DenyDelete);
                }
                if (item.BuildingTypeName != "住宅") {
                    $(editObj).find("input[name='DenyDelete']").removeAttr("disabled");
                    $(editObj).find("input[name='DenyAdd']").removeAttr("disabled");
                }
                $(editObj).find("input[name='PropertyManagementFee']").val(item.PropertyManagementFee);//管理费

                if (!isCheWei) {
                    $(editObj).find("select[name='BuildingType']").val(item.BuildingType);//栋座类型
                    $(editObj).find("select[name='HeatingType']").val(item.HeatingType);
                    $(editObj).find("select[name='ArchitecturalStructure']").val(item.ArchitecturalStructure);//建筑结构
                    $(editObj).find("input[name='CertName']").val(item.CertName);//栋座产权名
                    $(editObj).find("input[name='StartFloor']").val(item.StartFloor);//起始层
                    $(editObj).find("input[name='ElevatorNumber']").val(item.ElevatorNumber);//梯数
                    $(editObj).find("input[name='ElevatorRoomNumber']").val(item.ElevatorRoomNumber);//总户数
                    $(editObj).find("input[name='Longitudes']").val(item.Longitudes);
                    $(editObj).find("input[name='Latitudes']").val(item.Latitudes);
                    $(editObj).find("select[name='PropertyUsage']").val(item.PropertyUsage);//物业类型
                    $(editObj).find("select[name='StairType']").val(item.StairType);//楼梯类型
                    $(editObj).find("select[name='ArchitectureType']").val(item.ArchitectureType);//建筑类型
                    $(editObj).find("input[name='BasementFloor']").val(item.BasementFloor);//地下室层数
                    $(editObj).find("input[name='CompleteYear']").val(item.CompleteYear);//竣工年代
                    $(editObj).find("select[name='RoomNoRule']").val(item.RoomNoRule);//房号规则
                    if (item.IsInheritUpdate == true) {
                        $(editObj).find("input[name='IsInheritUpdate']").attr("checked", item.IsInheritUpdate);
                    }
                    var rightYears = [10, 15, 20, 40, 50, 70];
                    $(editObj).find("select[name='PropertyRightYears']").val(rightYears.indexOf(item.PropertyRightYears) > -1 ? item.PropertyRightYears : 70);//产权年限
                    $(editObj).find("select[name='ElectricityType']").val(item.ElectricityType);//用电类型
                    $(editObj).find("select[name='WaterType']").val(item.WaterType);//用水类型
                    if (item.IsPublicHouse) {
                        $(editObj).find("input[name='IsPublicHouse'][value=true]").attr("checked", true);
                    }
                    else {
                        $(editObj).find("input[name='IsPublicHouse'][value=false]").attr("checked", true);
                    }

                } else {
                    $(editObj).find("input[name='BuildingType']").val(item.BuildingType);
                    $(editObj).find("input[name='PropertyUsage']").val(item.PropertyUsage);
                    $(editObj).find("input[name='ArchitectureType']").val(item.ArchitectureType);
                }
                //端口赋值
                for (var i = 0; i < item.BuildingPeerCompanyEstates.length; i++) {
                    $(".EstatePort_" + item.BuildingPeerCompanyEstates[i].EnumItemID).val(item.BuildingPeerCompanyEstates[i].PeerEstate)
                }
                $(".group_box").html(" <span class=\"TypeTitle\">对口学校</span>");
                $("#BuildingSchool").tmpl(item).appendTo(".group_box");
                var schoolItem = $(editObj).find('input[name="BuildingSchool"]');
                school.autoComplete(schoolItem);

                building.shadeClose();
                //动态加载后 重新渲染from控件
                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form();
                    form.render();
                });
            } else {
                layer.close(building.openIndx);
                layer.msg("获取栋座信息失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            layer.close(building.openIndx);
            building.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}




//栋座转移
building.move = function (t) {
    var mtItem = [];
    mtItem[mtItem.length] = { "name": "targetEstId", "value": t };
    var data = $.merge(mtItem, building.move.Selt);
    building.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/est-building-batchtransfer",
        data: data,
        success: function (res) {
            building.shadeClose();
            if (res.ResultNo == "0") {
                layer.close(building.move.index);
                building.initList(building.searchFormD);
                layer.msg("转移成功!", { icon: 1 });
            } else {
                layer.msg("转移失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            layer.msg('请求异常', { icon: 3 });
            building.shadeClose();
        }
    });
}

//栋座解锁、锁定
building.setlock = function (data) {
    building.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/est-building-batchsetlock",
        data: data,
        success: function (res) {
            building.shadeClose();
            if (res.ResultNo == "0") {
                building.initList(building.searchFormD);
                layer.msg(res.Message || "解锁、锁定成功!", { icon: 1 });
            } else {
                layer.msg("解锁、锁定失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            building.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}

//删除栋座
building.delt = function (ids) {
    if (!(ids.length > 0)) {
        layer.msg("请求数据异常，请尝试刷新重试！", { icon: 2 });
        return;
    }
    building.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/est-building-delete",
        data: ids,
        success: function (res) {
            building.shadeClose();
            if (res.ResultNo == "0") {
                building.initList(building.searchFormD);
                layer.msg("删除成功!", { icon: 1 });
            } else {
                layer.msg("删除失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            building.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}

//合并栋座
building.merge = function (d) {
    if (!(building.estateId > 0)) {
        layer.msg("此楼盘信息异常,请尝试刷新！", { icon: 2 });
        return;
    }
    var data = [].concat(d).concat({ name: "orgEstId", value: building.estateId });
    building.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/est-building-batchmerge",
        data: data,
        success: function (res) {
            building.shadeClose();
            if (res.ResultNo == "0") {
                layer.close(building.merge.openIndex);
                building.initList(building.searchFormD);
                layer.msg("合并成功!", { icon: 1 });
            } else {
                layer.msg("合并失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            building.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });

}

building.merge.NameOption = {
    orgEstId: "orgEstId",
    trgEstId: "trgEstId",
    orgBuildId: "orgBuildIds",
    trgBuildId: "trgBuildIds"
};

building.merge.subTempItem = function (n, v) {
    var nOpt = building.merge.NameOption;
    var itemTempl = '<tr>\
                    <td style="width: 30%;"><input name="'+ nOpt.orgBuildId + '" type="hidden" value="' + v + '"/>' + n + '</td>\
                    <td style="width: 30%;">==>></td>\
                    <td style="width: 40%;">\
                       <input type="hidden" name="'+ nOpt.trgBuildId + '" value=""/>\
                       <input type="text" name="BuildingName" lay-verify="required|required_hid_id_byte_val" link="input[name=\'' + nOpt.trgBuildId + '\']" placeholder="请输入栋座名称..." autocomplete="off" class="layui-input tempBuildItem">\
                    </td>\
                </tr>';
    return $(itemTempl);
}

building.btnSetDisStyle = function (lis) {
    var chkSelt = $(lis).find('input[type="checkbox"]:checked.buildingItem');
    if (chkSelt && chkSelt.length > 0) {
        $(".MovesData,.ComData,.DelData,.UnLockData,.LockData,.EditYear,.EditBatchSchool").removeClass("btn-bgcolor-gray");
    } else {
        $(".buildingItemAll").attr("checked", false);
        $(".MovesData,.ComData,.DelData,.UnLockData,.LockData,.EditYear,.EditBatchSchool").addClass("btn-bgcolor-gray");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form(); form.render("checkbox");
        });
    }
}

//学校
var school = {};
school.autoComplete = function (schoolObjs) {
    $(schoolObjs).autocomplete({
        minLength: 0,
        source: function (request, response) {
            if (!(building.districtId > 0)) {
                return;
            }
            $.ajax({
                type: "POST",
                url: "/SchoolManage/dic-searchschool-list",
                data: { index: 1, DistricId: building.districtId, SchoolNameM: request.term },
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

$(function () {
    dicItems.seltEnumItemsInit('#BuildingEditHtml select[name="BuildingType"]', function (n, i) {
        return n.EnumName == "BuildingType" && $.trim(n.ItemName).indexOf("车位") < 0; //栋座类型
    });
    dicItems.seltEnumItemsInit('select[name="PropertyUsage"]', function (n, i) {
        return n.EnumName == "PropertyUsage" //物业用途
    });

    dicItems.seltEnumItemsInit('select[name="ArchitecturalStructure"]', function (n, i) {
        return n.EnumName == "ArchitecturalStructure"  //建筑结构
    });
    dicItems.seltEnumItemsInit('select[name="HeatingType"]', function (n, i) {
        return n.EnumName == "HeatingType"  //供暖类型
    });

    dicItems.seltEnumItemsInit('select[name="StairType"]', function (n, i) {
        return n.EnumName == "StairType" //楼梯类型
    });
    dicItems.seltEnumItemsInit('select[name="RoomNoRule"]', function (n, i) {
        return n.EnumName == "RoomNoRule" //房号规则
    });
    dicItems.seltInit('select[name="DistrictID"]', "District"); //行政区

    dicItems.seltEnumItemsInit('select[name="ArchitectureType"]', function (n, i) {
        return n.EnumName == "ArchitectureType" //物业类型
    });
    building.buildNameDimBind('#buildingSearch input[name="BuildingName"]');
    //控件初始化 表单、菜单、分页组件等
    layui.use('element', function () {
        var element = layui.element();
    });

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        //全选
        form.on('checkbox(buildingAllChoose)', function (data) {
            var table = $(data.elem).parents(".buildinglist");
            var child = $(table).find('tbody input[type="checkbox"].buildingItem');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            //var child = $('table.buildinglist').find('tbody input[type="checkbox"].buildingItem');
            //child.each(function (index, item) {
            //    item.checked = data.elem.checked;
            //});
            building.btnSetDisStyle(table);
            form.render('checkbox');
        });

        form.on("checkbox(buildItemSelt)", function (data) {
            var table = $(data.elem).parents(".buildinglist:eq(0)");
            building.btnSetDisStyle(table);
        });
        //端口勾选
        form.on("radio(IsLockType)", function (data) {
            building.enumItemId = data.elem.value;
            if (building.enumItemId > 0) {
                building.buildNameBind(building.enumItemId)
            }
            else {
                building.initList(building.searchFormD);
            }
        });


        form.on("submit(buildingedit)", function (data) {
            $.ajax({
                type: "Post",
                url: "/EstateManage/est-building-edit-save",
                data: data.field,
                success: function (res) {
                    if (res.ResultNo == "0") {
                        layer.msg("编辑成功！", { icon: 1 });
                        layer.close(building.openIndx);
                        building.initList(building.searchFormD);
                    } else {
                        layer.msg("编辑栋座失败:" + (res.Message || ""), { icon: 2 });
                    }
                },
                error: function () {
                    layer.msg('请求异常', { icon: 3 });
                }
            });
        });

        form.on("submit(buildingMove)", function (data) {
            var subObj = data.elem;

            var formObj = $(subObj).parents(".layui-form:eq(0)");
            var estateNameObj = $(formObj).find("input[name='EstateName']:eq(0)");
            var estateIdObj = $(formObj).find("input[name='EstateID']:eq(0)");
            var isTrue = autocompleteHideVerify(estateNameObj, estateIdObj);
            if ($(".layui-layer-tips").length > 0 || !isTrue) {
                return false;
            }
            building.move(data.aFields.EstateID);
        });

        form.on("submit(buildingMerge)", function (data) {
            building.merge(data.field);
        });
        form.on("submit(buildingEditYear)", function (data) {
       
            building.editYear(data.aFields.CompletedYear);
        })
        form.on("submit(buildingEditBatchSchool)", function (data) {
            if (data.field == undefined || data.field.length <= 0) {
                if (length <= 0) {
                    layer.msg("请选择需要绑定的学校！")
                    return;
                }
            }
            var dataArr = new Array();
            for (var index = 0; index < data.field.length; index++) {
                if (data.field[index].name == "BuildingSchoolID") {
                    if (data.field[index].value != undefined && data.field[index].value != "") {
                        dataArr.push(data.field[index].value);
                    }
                }
            }
            if (dataArr.length == 0) {
                layer.msg("请选择需要绑定的学校！")
                return;
            } 
            building.editBatchSchool(dataArr);
        })

        form.LoadInitDef("body", function (t, tbdy, velem) {
            var iputElem_edit = "#buildingedit-box" + " input" + velem + ","
                + "#buildingMove" + " input" + velem + ","
                + "#buildingMerge" + " input" + velem + ","
                + "#buildingEditYear" + " input" + velem;
            var seltElem_edit = "#buildingedit-box" + " select" + velem + ","
                + "#buildingMove" + " select" + velem + ","
                + "#buildingMerge" + " select" + velem;
            $(tbdy).on("blur", iputElem_edit, function (e) {
                form.chkVerify($(this));
            });
            $(tbdy).on("change", seltElem_edit, function (e) {
                form.chkVerify($(this));
            });
            form.verify({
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

            //合并绑定
            var inputFocus_merge = "#buildingMerge" + " input.tempBuildItem" + velem;
            $(tbdy).on("focus", inputFocus_merge, function (e) {
                var estateIdObj = $("#buildingMerge").find('input[name="trgEstId"]');
                estateIdVal = $(estateIdObj).val();
                if (!(estateIdVal > 0)) {
                    //form.chkVerify($(this), true);
                    form.tempEtips({ vtype: "focus_etips_merge", msg: "请先选择完整楼盘！", labt: true }, $(this));
                }
            });
            //转移绑定
            var inputFocus_move = "#buildingMove" + " input[name='EstateName']" + velem;
            $(tbdy).on("focus", inputFocus_move, function (e) {
                var districtObj = $(this).parents("#buildingMove").find('select[name="DistrictID"]'),
                    districtVal = $(districtObj).val();
                if (!(districtVal > 0)) {
                    form.tempEtips({ vtype: "focus_etips_move", msg: "请先选择行政区！", labt: true }, $(this));
                }
            });
        });
    });


    building.buildNameBind = function (enumItemId) {
        building.shadeLoad();
        $.ajax({
            type: "POST",
            url: "/EstateManage/est-building-peercompany",
            data: { EstateID: building.estateId, EnumItemId: enumItemId, PageIndex: this.index },
            success: function (res) {
                building.LoadList(res);
            },
            error: function () {
                layer.msg('异常错误', { icon: 3 });
                building.shadeClose();
            }
        });
    }


    var autocompleteHideVerify = function (showObj, hidObj) {
        var isTrue = false;
        var sObj = $(showObj), hObj = $(hidObj);
        if ($.trim(sObj.val()).length > 0) {
            if (hObj.val() > 0) {
                isTrue = true;
            } else {
                layer.close(showObj.attr("tips"));
                var tindex = layer.tips("请先从下拉选择框选择完整项！", $(showObj), {
                    tips: [1, '#C21A1A'],
                    time: 0,
                    anim: -1,
                    isOutAnim: false,
                    tipsMore: true
                });
                sObj.attr("tips", tindex);
            }
        }
        return isTrue;
    }

    //查看房间
    $("body").on("click", ".RoomNum", function () {
        var thisObj = $(this);
        var thisNext = $(thisObj).parents("tr:eq(0)").next();
        if (thisNext.hasClass("RoomDetails")) {
            $(thisNext).remove();
        } else {
            building.shadeLoad();
            var tempBuildingId = $(thisObj).attr("buildingId");
            $(".RoomDetails").remove();
            $.ajax({
                type: "Post",
                url: "/EstateManage/build-house",
                data: { buildingId: tempBuildingId },
                success: function (res) {
                    var html = "<tr class='RoomDetails'><td colspan='15' style='padding:3px'>"
                        + res +
                        "</td></tr>";
                    $(thisObj).parents("tr:eq(0)").after(html);
                    building.shadeClose();
                },
                error: function () {
                    layer.msg('请求异常错误', { icon: 3 });
                    building.shadeClose();
                }
            });
        }
    })

    //栋座搜索
    $(".searchBuildingBtn").click(function () {
        building.index = 1;
        var obj = $(this);
        var buildingName = $($(obj).parent().find('[name="BuildingName"]')).val();
        if (building.estateId > 0) {
            $.extend(building.searchFormD, { BuildingName: buildingName });
        }
        building.initList(building.searchFormD);
    });


    //删除信息
    $(".DelData").click(function () {
        var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            var buildS = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return { "name": "buildIds", "value": _item.data.BuildingID };
                }
            });
            layer.confirm('确定要删除勾选的数据吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                var buildS = $.map(checkedS, function (v, i) {
                    var _item = $.tmplItem($(v));
                    if (_item.data.BuildingID > 0) {
                        return { "name": "buildIds", "value": _item.data.BuildingID };
                    }
                });

                building.delt(buildS);

            }, function () {
                layer.close();
            });
        }
    })


    //转移数据
    $(".MovesData").click(function () {
        var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            var buildS = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return { "name": "buildIds", "value": _item.data.BuildingID };
                }
            });
            building.move.Selt = buildS;
            building.move.index = layer.open({
                title: "转移栋座信息",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                //winmove: function () {
                //    layer.readTipsAll();
                //},
                scrollbar: false,
                area: ['490px', '320px'],
                content: '<div id="buildingMove">' + $(".BuildingMoveDataHtml").html() + "</div>"
            });
            var estateNameObj = $("#buildingMove").find('input[name="EstateName"]:eq(0)');
            //$(estateNameObj).focus(function (e) {
            //    var districtObj = $(this).parents(".layui-form:eq(0)").find('select[name="DistrictID"]'),
            //        districtVal = $(districtObj).val();
            //    if (!(districtVal > 0)) {
            //        var tindex = layer.tips("请先选择行政区！", $(this), {
            //            tips: [1, '#C21A1A'],
            //            time: 0,
            //            anim: -1,
            //            isOutAnim: false,
            //            tipsMore: true
            //        });
            //        $(this).attr("tipsId", tindex);
            //    }
            //}).blur(function (e) {
            //    var tipsId = $(this).attr("tipsId");
            //    layer.close(tipsId);
            //});
            $(estateNameObj).autocomplete({
                minLength: 1,
                source: function (request, response) {
                    var districtObj = $("#buildingMove").find('select[name="DistrictID"]'),
                        districtVal = $(districtObj).val();

                    if (!(districtVal > 0)) return;
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/estate-list",
                        data: { DistrictID: districtVal, SearchTypeText: request.term },
                        success: function (res) {
                            var obj = res["Data"];
                            response($.map(res["Data"], function (item) {
                                return { label: item.EstateName, value: item.EstateName, EstID: item.EstateID }
                            }));
                        }
                    });
                },
                select: function (event, ui) {
                    $(event.target).attr("isselect", "true");
                    $(this).parent().find('input[name="EstateID"]:eq(0)').val(ui.item.EstID);
                }
            }).keyup(function (e) {
                $(this).parent().find('input[name="EstateID"]:eq(0)').val("");
            }).dblclick(function () {
                $(this).autocomplete("search");
            });
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render('select'); //刷新select选择框渲染
            });

        }
    })


    ///批量修改竣工年代
    building.editYear = function (t) {
        var mtItem = [];
        mtItem[mtItem.length] = { "name": "completeYear", "value": t };
        var data = $.merge(mtItem, building.editYear.Selt);
        building.shadeLoad();
        $.ajax({
            type: "Post",
            url: "/EstateManage/est-building-edityear",
            data: data,
            success: function (res) {
                building.shadeClose();
                if (res.ResultNo == "0") {
                    layer.close(building.editYear.index);
                    building.initList(building.searchFormD);
                    layer.msg("修改成功!", { icon: 1 });
                } else {
                    layer.msg("修改失败:" + (res.Message || ""), { icon: 2 });
                }
            },
            error: function () {
                layer.msg('请求异常', { icon: 3 });
                building.shadeClose();
            }
        });
    }
    //修改竣工年代按钮点击事件
    $(".EditYear").click(function () {
        var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            var buildS = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return { "name": "buildIds", "value": _item.data.BuildingID };
                }
            });
            building.editYear.Selt = buildS;
            building.editYear.index = layer.open({
                title: "修改竣工年代",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['350px', '200px'],
                content: '<div id="buildingEditYear">' + $(".BuildingEditYearHtml").html() + "</div>"
            });
        }
    })
    function setBindBuilding() {
        var nOpt = building.merge.NameOption;
        var moveBox = $("#buildingMerge");
        var buildingNameObj = $(moveBox).find('input[name="BuildingName"]');
        //$(buildingNameObj).focus(function (e) {
        //    var estateIdObj = $(moveBox).find('input[name="'+ nOpt.trgEstId+'"]')  // EstateID
        //    estateIdVal = $(estateIdObj).val();
        //    if (!(estateIdVal > 0)) {
        //        var tindex = layer.tips("请先选择完整楼盘！", $(this), {
        //            tips: [1, '#C21A1A'],
        //            time: 0,
        //            anim: -1,
        //            isOutAnim: false,
        //            tipsMore: true
        //        });
        //        $(this).attr("tipsId", tindex);
        //    }
        //}).blur(function (e) {
        //    var tipsId = $(this).attr("tipsId");
        //    layer.close(tipsId);
        //});
        $(buildingNameObj).autocomplete({
            minLength: 1,
            source: function (request, response) {
                var estateIdObj = $(moveBox).find('input[name="' + nOpt.trgEstId + '"]'),
                    estateIdVal = $(estateIdObj).val();

                if (!(estateIdVal > 0)) return;
                $.ajax({
                    type: "POST",
                    url: "/EstateManage/est-building-list",
                    data: { EstateID: estateIdVal, BuildingName: request.term },
                    success: function (res) {
                        if (res.ResultNo == 0) {
                            var data = res.Result || [];
                            var obj = data["Data"];
                            response($.map(obj, function (item) {
                                return { label: item.BuildingName, value: item.BuildingName, buidlignId: item.BuildingID }
                            }));
                        } else {
                            layer.msg("加载栋座信息失败:" + (res.Message || ""), { icon: 2 });
                        }
                    }
                });
            },
            select: function (event, ui) {
                $(event.target).attr("isselect", "true");
                $(this).parent().find('input[name="' + nOpt.trgBuildId + '"]:eq(0)').val(ui.item.buidlignId);
            }
        }).keyup(function (e) {
            $(this).parent().find('input[name="' + nOpt.trgBuildId + '"]:eq(0)').val("");
        }).dblclick(function () {
            $(this).autocomplete("search");
        });
    }


    //合并数据
    $(".ComData").click(function () {
        var nOpt = building.merge.NameOption;
        var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            var buildSD = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return _item.data;
                }
            });
            if (!(buildSD.length > 0)) {
                layer.msg("选择数据异常，尝试刷新重试！");
            }
            building.merge.openIndex = layer.open({
                title: "合并栋座信息",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                winmove: function () {
                    layer.readTipsAll();
                },
                scrollbar: false,
                area: ['640px', '490px'],
                content: '<div id="buildingMerge">' + $(".BuildingComHtml").html() + '</div>'
            });
            var mergeBox = $("#buildingMerge");
            $.each(buildSD, function (i, e) {
                var tempItem = building.merge.subTempItem(e.BuildingName, e.BuildingID);
                mergeBox.find("tbody:eq(0)").append(tempItem);
            });
            var estateNameObj = $(mergeBox).find('input[name="EstateName"]:eq(0)');
            $(estateNameObj).focus(function (e) {
                var districtObj = $(this).parents(".layui-form:eq(0)").find('select[name="DistrictID"]'),
                    districtVal = $(districtObj).val();
                if (!(districtVal > 0)) {
                    var tindex = layer.tips("请先选择行政区！", $(this), {
                        tips: [1, '#C21A1A'],
                        time: 0,
                        anim: -1,
                        isOutAnim: false,
                        tipsMore: true
                    });
                    $(this).attr("tipsId", tindex);
                } else {
                    var estateIdObj = $(this).parent().find('input[name="' + nOpt.trgEstId + '"]:eq(0)');
                    if (!(estateIdObj.val() > 0)) {
                        layer.close($(this).attr("tipsId"));
                        var tindex = layer.tips("请从下拉中选择完整数据！", $(this), {
                            tips: [1, '#C21A1A'],
                            time: 0,
                            anim: -1,
                            isOutAnim: false,
                            tipsMore: true
                        });
                        $(this).attr("tipsId", tindex);
                    }
                }
            }).blur(function (e) {
                var tipsId = $(this).attr("tipsId");
                layer.close(tipsId);
            });

            $(estateNameObj).autocomplete({
                minLength: 1,
                source: function (request, response) {
                    var districtObj = $(mergeBox).find('select[name="DistrictID"]'),
                        districtVal = $(districtObj).val();

                    if (!(districtVal > 0)) return;
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/estate-list",
                        data: { DistrictID: districtVal, SearchTypeText: request.term },
                        success: function (res) {
                            var obj = res["Data"];
                            response($.map(res["Data"], function (item) {
                                return { label: item.EstateName, value: item.EstateName, EstID: item.EstateID }
                            }));
                        }
                    });
                },
                select: function (event, ui) {
                    $(event.target).attr("isselect", "true");
                    $(this).parent().find('input[name="' + nOpt.trgEstId + '"]:eq(0)').val(ui.item.EstID);
                }
            }).keyup(function (e) {
                $(this).parent().find('input[name="' + nOpt.trgEstId + '"]:eq(0)').val("");
            }).dblclick(function () {
                $(this).autocomplete("search");
            });

            setBindBuilding();
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render('select'); //刷新select选择框渲染
            });

        }
    })

    //批量解锁显示隐藏
    $(".UnLockData").click(function () {
        if ($(".plunlock").is(":hidden") == true) {
            $(".plunlock").show()
        } else {
            $(".plunlock").hide()
        }
    });



    //批量锁定显示隐藏
    $(".LockData").click(function () {
        if ($(".pllock").is(":hidden") == true) {
            $(".pllock").show()
        } else {
            $(".pllock").hide()
        }
    });

    $("body").on("click", function (e) {
        var obj = e.target;
        if (!$(obj).hasClass("plunlock") && !$(obj).hasClass("UnLockData") && $(obj).parents(".plunlock").length == 0) {
            $(".plunlock").hide();
        }
        if (!$(obj).hasClass("LockData") && !$(obj).hasClass("pllock") && $(obj).parents(".pllock").length == 0) {
            $(".pllock").hide();
        }
    });

    //$("c-table").click(function () {
    //    $(".plunlock").hide()
    //    $(".pllock").hide()
    //})

    //解锁
    $(".btn-unlock").click(function () {
        var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        var opObj = $(".plunlock .layui-form-checked").siblings("input[checked]");
        var oplength = opObj.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else if (oplength <= 0) {
            layer.msg("请选择操作类型！")
            return;
        } else {
            var buildS = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return { "name": "buildIds", "value": _item.data.BuildingID };
                }
            });
            var data = [];
            $.each(opObj, function (i, e) {
                data[data.length] = { "name": e.name, "value": e.value };
            });
            data = $.merge(data, buildS);
            layer.confirm('确定要执行解锁操作吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                //执行解锁逻辑
                building.setlock(data);
                $.each(opObj, function (i, _item) {
                    _item.checked = false;
                });
                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form();
                    form.render("checkbox");
                });
                //layer.alert("提交数据："+ JSON.stringify(data));
                //layer.msg('操作成功', { icon: 1 });
            }, function () {
                layer.close();
            });

        }
    })

    //锁定
    $(".btn-lock").click(function () {
        var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        var opObj = $(".pllock .layui-form-checked").siblings("input[checked]");
        var oplength = opObj.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else if (oplength <= 0) {
            layer.msg("请选择操作类型！")
            return;
        } else {
            var buildS = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return { "name": "buildIds", "value": _item.data.BuildingID };
                }
            });
            var data = [];
            $.each(opObj, function (i, e) {
                data[data.length] = { "name": e.name, "value": e.value };
            });
            data = [].concat(data).concat(buildS);
            layer.confirm('确定要执行锁定操作吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                building.setlock(data);
                $.each(opObj, function (i, _item) {
                    _item.checked = false;
                });
                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form();
                    form.render("checkbox");
                });
                //layer.alert(JSON.stringify(data));
                //执行锁定逻辑
                //layer.msg('操作成功', { icon: 1 });
            }, function () {
                layer.close();
            });

        }
    })

    //编辑
    $(".op-edit").click(function () {
        var index = layer.open({
            title: "编辑栋座信息",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['800px', '520px'],
            content: $(".EditHtml").html()
        });

        //动态加载后 重新渲染from控件
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });

    })

    //取消编辑
    $("body").on("click", ".cancelAdd", function () {
        layer.closeAll();
    })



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


    //批量修改对应学校按钮点击事件
    $(".EditBatchSchool").click(function () {

        var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            var buildS = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return { "name": "buildIds", "value": _item.data.BuildingID };
                }
            });
            building.openIndx =  layer.open({
                title: "修改对应学校",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['800px', '350px'],
                content: '<div id="buildingEditSchool">' + $(".BuildingBatchEditSchoolHtml").html() + "</div>"
            });
            getEstateSchoolById(building.estateId);
        }
    });


    ///批量修改栋座学校
    building.editBatchSchool = function (schools) { 
            var checkedS = $(".buildinglist .layui-form-checked").siblings("input.buildingItem");
        var length = checkedS.length;
        var buildS = new Array();
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else if (schools == undefined || schools.length<=0){
            layer.msg("学校数据不能为空！")
            return;
        } else {
            var buildS = $.map(checkedS, function (v, i) {
                var _item = $.tmplItem($(v));
                if (_item.data.BuildingID > 0) {
                    return { "name": "buildIds", "value": _item.data.BuildingID  };
                }
            });
            for (var ine = 0; ine < schools.length; ine++) {
                buildS.push({ "name": "schoolIds", "value": schools[ine] });
            }
        }
        $.ajax({
            type: "Post",
            url: "/EstateManage/est-building-batchschool",
            data: buildS,
            success: function (res) {
                if (res.ResultNo == "0") {
                    layer.msg("编辑成功！", { icon: 1 });
                    layer.close(building.openIndx);
                    window.setTimeout(function () { window.location.reload() }, 2000);
                } else {
                    layer.msg("编辑栋座学校关系失败:" + (res.Message || ""), { icon: 2 });
                }
            },
            error: function () {
                layer.msg('请求异常', { icon: 3 });
            }
        });
    }
}); 

var getEstateSchoolById = function (estateId) {
    $("#buildingEditSchool").find(".group_box:eq(0)").html("");
    var htmlStr = "";
    htmlStr += '<div class="layui-inline" style="margin-right:0px">' +
        '<span class="mini-titile">学校名称：</span>' +
        '<div class="item-group">' +
        '<input name="BuildingSchoolID" value="" type="hidden" class="BuildingSchoolID" />' +
        '<input type="text" name="BuildingBatchEditSchool" value="" link=".BuildingSchoolID" maxlength="20" lay-verify="required_hid_id_val" autocomplete="off" class="layui-input lp-add">' +
        '<span class="layui-btn item-operate building_batch_editschool"><i class="layui-icon">&#xe654;</i></span>' +
        '</div>' +
        '</div > ';
    $("#buildingEditSchool").find(".group_box:eq(0)").append(htmlStr);
    bindEstateSchool();
    //$.ajax({
    //    type: "GET",
    //    url: "/EstateManage/est-school-id?estateId=" + estateId,
    //    success: function (res) {
    //        $("#buildingEditSchool").find(".group_box:eq(0)").html("");
    //        if (res.ResultNo == "0") {
    //            var htmlStr = "";
    //            if (res.Result.length > 0) {
    //                for (var index = 0; index < res.Result.length; index++) {
    //                    htmlStr += '<div class="layui-inline" style="margin-right:0px">' +
    //                        '<span class="mini-titile">学校名称：</span>' +
    //                        '<div class="item-group">' +
    //                        '<input name="BuildingSchoolID" value="' + res.Result[index].SchoolID+'" type="hidden" class="BuildingSchoolID" />' +
    //                        '<input type="text" name="BuildingBatchEditSchool" value="' + res.Result[index].SchoolName +'" link=".BuildingSchoolID" maxlength="20" lay-verify="required_hid_id_val" autocomplete="off" class="layui-input lp-add">';
    //                    if (index == 0) {
    //                        htmlStr += ' <span class="layui-btn item-operate building_batch_editschool"><i class="layui-icon">&#xe654;</i></span>';
    //                    } else {
    //                        htmlStr += '<span class="layui-btn item-operate item-batchdelschool"><i class="layui-icon">&#x1006;</i></span>';
    //                    }
    //                    htmlStr += '</div>' +
    //                        '</div > ';
    //                }
    //            }
    //            else {
    //                htmlStr += '<div class="layui-inline" style="margin-right:0px">' +
    //                    '<span class="mini-titile">学校名称：</span>' +
    //                    '<div class="item-group">' +
    //                    '<input name="BuildingSchoolID" value="" type="hidden" class="BuildingSchoolID" />' +
    //                    '<input type="text" name="BuildingBatchEditSchool" value="" link=".BuildingSchoolID" maxlength="20" lay-verify="required_hid_id_val" autocomplete="off" class="layui-input lp-add">' +
    //                    '<span class="layui-btn item-operate building_batch_editschool"><i class="layui-icon">&#xe654;</i></span>' +
    //                    '</div>' +
    //                    '</div > ';
    //            }
    //            $("#buildingEditSchool").find(".group_box:eq(0)").append(htmlStr);
    //            bindEstateSchool();
    //        } else {
    //            layer.msg("获取楼盘学校失败:" + res.Message, { icon: 2 });
    //        }
    //    },
    //    error: function () {
    //        layer.msg('获取楼盘学校失败,请求异常错误', { icon: 3 });
    //    }
    //});
}

var bindEstateSchool = function () {
    var schoolItem = $("#buildingEditSchool").find('input[name="BuildingBatchEditSchool"]');
    school.autoComplete(schoolItem);
    $(".building_batch_editschool").unbind();
    //批量修改学校
    $(".building_batch_editschool").click(function () {
        var gbs = $(this).parents(".group_box:eq(0)").find(".item-group");
        if ($(gbs).length >= 10) {
            layer.alert("最多只能添加10个学校");
        } else {
            var html = $($("#BuildingBatchEditSchoolTD").html());
            var schoolItem = html.find('input[name="BuildingBatchEditSchool"]');
            school.autoComplete(schoolItem);
            $(this).parents(".group_box:eq(0)").append(html);
            $(".item-batchdelschool").unbind();
            //批量修改学校
            $(".item-batchdelschool").click(function () {
                $(this).parent().parent().remove();
            });
        }
    });
    $(".item-batchdelschool").unbind();
    //批量修改学校
    $(".item-batchdelschool").click(function () {
        $(this).parent().parent().remove();
    });
}