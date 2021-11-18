/// <reference path="../../lib/jquery.min.js" />
//var layui = parent.layui || layui;
//var layer = layui.layer;

var house = {
    index: 1,//默认初始化当前第几页,可以不填默认为1  
    pagezt: 0,//是否已初始化分页 0当前没有初始化分页 1已初始化分页 
    pagecount: 0,
    pagesize: 15,
    searchFormD: {},
    dataBody: ".houselist tbody",   //数据显示部分对象选择器
    dataTempl: "#HouseMgrHomeTD",
    buildingId: 0,
    estateId: 0,//楼盘id
    marketLevel: 0,//市场级别
    buildItemD: {},
    hInitListOpt: function () { this.ispage = false; this.pidxCurr = 0; },
    listDBox: {
        isCrossPage: true,
        chkListBoxElem: ".houselist",
        checkItem: ".layui-form-checked",  //$(".houselist .layui-form-checked").siblings("input.houseItem"); 值对象
        checkedS: [],
        chkMaxcount: 15,
        chkBoxElem: "#chkBoxItemTD",
        showBoxItemTD: function (topt) {
            var chkListBox = house.listDBox;
            var tempOpt = $.extend(new chkListBox.option, topt);
            var ertm = "";
            if (!tempOpt.isflax || !(tempOpt.id > 0)) {
                tempOpt.ertm = "此信息状态错误!";
            }
            var tempHtml = $(chkListBox.chkBoxElem).tmpl(tempOpt);
            return tempHtml[0];
        },
        option: function () {
            this.id = 0;
            this.isflax = true; //状态是否正常,fals 处理时忽略
            this.page = null;
            this.labelN = "";
            this.original = [];
        },
        checkedSVerifyOpt: function (dopts, tpage) {
            var d = dopts;
            var tempOpt = this.option;
            var tempChkS = this.checkedS.filter(function (idx, _item) {
                var itemOpt = $.extend(new tempOpt, _item);
                return itemOpt.page == tpage;
            });
            tempChkS.forEach(function (_item, idx) {
                var itemOpt = $.extend(new tempOpt, _item);
                if (!(d && typeof d == 'object' && d.length > 0)) {
                    itemOpt.isflax = false;
                    return false;
                } var isHavF = false;
                $.each(d, function (_item, idx) {
                    var citemOpt = $.extend(new tempOpt, _item);
                    if (citemOpt.id == itemOpt.id) {
                        isHavF = true;
                    }
                });
                if (!isHavF) {
                    itemOpt.isflax = false;
                } else {
                    itemOpt.isflax = true;
                }
            });
        },
        formatDOpts: function (d) {
            var tempOpt = this.option;
            var lst = $.map(d, function (_item, i) {
                var itemOpt = new tempOpt();
                itemOpt.labelN = _item.RoomNo;
                itemOpt.id = _item.HouseID;
                itemOpt.page = house.index;
            });
            return lst || {};
        },
        InitHtml: function (dtops) {
            var tempOpt = this.option;
            var tempTD = this.showBoxItemTD;
            this.checkedSVerifyOpt(dtops, house.index);
            var temChkSHtml = "";
            this.checkedS.forEach(function (_item, idx) {
                var tOpt = $.extend(new tempOpt, _item);
                temxItem = tempTD(tOpt);
                temChkSHtml += (temxItem ? temxItem.outerHTML : "");
            });
            $("#CrossPage .CrossPage_Box").data("CrossPageD", this.checkedS);
            $("#CrossPage .CrossPage_Box").html(temChkSHtml);
        }
    }
};
var GetUnitName = function () {
    var a = 0;
    $.ajax({
        type: "Post",
        url: "/EstateManage/build-unitname",
        data: { buildingId: house.buildingId },
        success: function (res) {
            $("select[name='UnitName']").empty();
            var html = "  <option value=\"no\">-请选择-</option>";
            if (res.ResultNo == "0") {
                for (var i = 0; i < res.Result.length; i++) {
                    if (res.Result[i] != null && res.Result[i] != "") {
                        html += "<option value=\"" + res.Result[i] + "\">" + res.Result[i] + "</option>";
                        a++;
                    }
                }
            }
            $("select[name='UnitName']").append(html);
            $("select[name='UnitName']").val($(".UnitN").attr("data-name"));
            if (a == 0) {
                $(".UnitName").remove();
            }
            layui.use('form', function () {//要重新渲染一下
                var $ = layui.jquery,
                    form = layui.form();
                form.render();
            });

        }
    })
}
house.listDBox.setCheckedS = function (v) {
    var tempOpt = this.option;
    var vOpt = $.extend(new tempOpt, v);
    var tempItem = $.grep(this.checkedS, function (n, i) {
        var tOpt = $.extend(new tempOpt, n);
        return tOpt.id == vOpt.id;
    });
    if (!(tempItem && tempItem.length > 0) && vOpt.id > 0) {
        this.checkedS[this.checkedS.length] = vOpt;
    }
}
house.listDBox.clrCheckedS = function (k) {
    var tempOpt = this.option;
    var tChkS = this.checkedS;
    var lt = [];
    tChkS.forEach(function (_item, idx) {
        var topt = $.extend(new tempOpt, _item);
        if (k == topt.id) {
            lt[lt.length] = idx;
        }
    });
    if (lt.length > 0) {
        lt.forEach(function (n, i) {
            tChkS.splice(n, 1);
        });
    }
}
house.listDBox.getflaxTrue = function () {
    var tempOpt = this.option;
    return this.checkedS.filter(function (_item, i) {
        var ctempOpt = $.extend(new tempOpt, _item);
        return ctempOpt.isflax;
    });
}
house.listDBox.removeItem = function (t) {
    var tObj = $(t);
    var k = (tObj).attr("houseId");
    this.clrCheckedS(k);
    this.chkCurrentS_clr(k);
    tObj.parents(".cp_box_item:eq(0)").remove();
}
house.listDBox.removeChkSAll = function (box) { // box 此处暂为隐藏显示数据
    var tempOpt = this.option;
    $(box).html("");
    var ks = $.map(this.checkedS, function (item) {
        var txOpt = $.extend(new tempOpt, item);
        return txOpt.id;
    });
    var tboxChk_All_Elem = this.chkListBoxElem + " input.houseItemAll";
    $(tboxChk_All_Elem).attr("checked", false);
    this.chkCurrentS_clr(ks);
    this.checkedS = [];
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form(); form.render("checkbox");
    });
    house.btnSetDisStyle();
}
house.listDBox.chkCurrentS = function () {
    var tboxChk_UI_Elem = this.chkListBoxElem + " " + this.checkItem;
    var tempChkCurtS = $(tboxChk_UI_Elem).siblings("input.houseItem");
    return tempChkCurtS;
}
house.listDBox.chkCurrentS_clr = function (ks) {
    var tempChkCurtS = this.chkCurrentS();
    if (typeof ks != "object") {
        var temElem = 'input[houseid="' + ks + '"]';
        tempChkCurtS.filter(temElem).each(function (i, _item) {
            _item.checked = false;
        });
    } else {
        $(ks).each(function (i, _item) {
            var temElem = 'input[houseid="' + _item + '"]';
            tempChkCurtS.filter(temElem).each(function (i, _titem) {
                _titem.checked = false;
            });
        });
    }
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form(); form.render("checkbox");
    });
}
house.listDBox.chkMaxIsOk = function () {
    if (this.checkedS.length + 1 <= this.chkMaxcount) {
        return true;
    } else {
        layer.msg("选择数据项过多(小于等于" + this.chkMaxcount + ")！")
        return false;
    }
}

//房间加载项$(house.dataTempl)
house.initList = function (search, opt) { // opt:支持多重格式传参处理
    var txOpt = new this.hInitListOpt;
    /*
    ispage:标识当前调用方来源-true:来源分页点击 flase:其他来源非分页途径
    pidxCurr:标识当前来源是否附带分页数据参数，直接初始化来源！外部手动操作使用
    */
    if (typeof opt === "boolean") {
        txOpt.ispage = opt;
    } else if (typeof opt === "number") {
        txOpt.pidxCurr = Math.floor(opt);
    } else {
        $.extend(txOpt, opt);
    }
    if (!txOpt.ispage) { house.listDBox.checkedS = []; }
    house.shadeLoad({ body: "#houseMgrHome" });
    //house.btnSetDisStyle(".houst-opt.menuButton");
    house.btnSetDisStyle();
    var tboxChk_All_Elem = house.listDBox.chkListBoxElem + " input.houseItemAll";
    $(tboxChk_All_Elem).attr("checked", false);
    var data = search || {};
    data["PageIndex"] = this.index;
    $.ajax({
        type: "Post",
        url: "/EstateManage/build-house-list",
        data: data,
        success: function (res) {
            if (res.ResultNo == 0) {
                $(house.dataBody).empty();
                var data = res.Result;
                if (data["Data"].length > 0) {
                    var result = house.dataFormat(data["Data"]);
                    /*此处追加选中状态*/
                    /*--------start--------*/
                    if (txOpt.ispage) {
                        var chkListBox = house.listDBox;
                        var selectedCount = 0;
                        chkListBox.checkedS.forEach(function (_item, idx) {
                            var tempOpt = $.extend(new chkListBox.option, _item);
                            var tempChkS = $(result).filter(function (cidx, _titem) {
                                var isT = tempOpt.id == _titem.HouseID;
                                if (isT) {
                                    _titem.IsCheckedFlag = true;
                                    selectedCount += 1;
                                }
                                return isT;
                            });
                            if (!(tempChkS && tempChkS.length > 0)) {
                                tempOpt.isflax = false;
                            }
                            
                        });
                        if (selectedCount === $(result).length) {
                            $('.houseItemAll').attr("checked", true);
                        }
                    }
                    /*---------end---------*/
                    $(house.dataTempl).tmpl(result).appendTo(house.dataBody);
                    //绑定编辑按钮 
                    if (house.buildItemD.buildingTypeName == "车位") {
                        $(".op-edit-room").bind("click", house.getEditCW);
                    } else {
                        $(".op-edit-room").bind("click", house.getEdit);
                    }
                    layui.use('form', function () {
                        var form = layui.form();
                        form.render("checkbox");
                    });
                } else {
                    var notHtml = house.notDHtml();
                    $(notHtml).appendTo(house.dataBody);
                }
                var tempcount = house.pagecount;
                house.pagecount = Math.ceil(data.TotalCount / house.pagesize);
                //if (tempcount != house.pagecount)
                house.pageInit(data.TotalCount, txOpt.pidxCurr);
            } else {
                layer.msg("获取房间列表失败:" + res.Message, { icon: 3 });
                house.error = res.Result || "";
            }
            house.shadeClose();
        },
        error: function () {
            layer.msg('异常错误', { icon: 3 });
            house.shadeClose();
        }
    });
}



//数据格式化
house.dataFormat = function (data) {
    $.each($(data), function (i, _item) {
        _item.IsLock = (_item.IsLock == true ? "是" : "否");
    });
    return data;
}

//无数据显示html
house.notDHtml = function (msg) {
    var notHtml = "<tr><td colspan=\"9\" style='height: 78px;background:#FCF8E3'>" + (msg || "提示：没有查找到相关数据！") + "</td></tr>";
    return notHtml;
}

//分页初始化
house.pageInit = function (totalCount, currIndex) {
    house.pagezt = 1;
    if (currIndex == house.index) { return; } //阻止二次查询
    layui.use(['laypage', 'layer'], function () {
        var laypage = layui.laypage,
            layer = layui.layer;
        laypage({
            cont: 'housepage',
            pages: house.pagecount,
            totalcount: totalCount,
            curr: currIndex,
            skin: '#BC0000',
            jump: function (obj, first) {
                //得到了当前页，用于向服务端请求对应数据
                var curr = obj.curr;
                if (curr == house.index) { return; } //阻止二次查询
                house.index = curr;
                var txOpt = new house.hInitListOpt;
                txOpt.ispage = true;
                txOpt.pidxCurr = curr;
                house.initList(house.searchFormD, txOpt);
            }
        });
    });
}

//打开加载页面
house.shadeLoad = function (options) {
    loadingshade(options);
}

// 关闭加载页面
house.shadeClose = function (options) {
    closeshade(options);
}

house.isStatus = function () {
    if (!(house.buildingId > 0)) {
        layer.msg(">所属栋座异常，请尝试刷新重试！", { icon: 2 });
        return;
    }
    return true;
}
//房间添加
house.add = function (item) {
    if (!house.isStatus()) return;
    house.shadeLoad();
    item = item || [];
    item[item.length] = { name: "BuildingID", value: house.buildingId };
    $.ajax({
        type: "Post",
        url: "/EstateManage/build-house-add",
        data: item,
        success: function (res) {
            if (res.ResultNo == "0") {
                house.index = 1;
                house.initList(house.searchFormD);
                layer.close(house.add.index);
                layer.msg("添加成功!", { icon: 1 });
            } else {
                layer.msg("添加失败:" + (res.Message || ""), { icon: 2 });
            }
            house.shadeClose();
        },
        error: function () {
            layer.msg('请求异常', { icon: 3 });
            house.shadeClose();
        }
    });
}
//房间批量新增
house.batchAdd = function (item) {
    if (!house.isStatus()) return;
    $.extend(item, { BuildingID: house.buildingId });
    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/build-house-batchgenerate",
        data: item,
        success: function (res) {
            if (res.ResultNo == "0") {
                house.index = 1;
                house.initList(house.searchFormD);
                layer.close(house.add.index);
                layer.msg("添加成功!", { icon: 1 });
            } else {
                layer.msg("添加失败:" + (res.Message || ""), { icon: 2 });
            }
            house.shadeClose();
        },
        error: function () {
            layer.msg('请求异常', { icon: 3 });
            house.shadeClose();
        }
    });
}

house.btnSetDisStyle = function (lis) {
    var chkSelt = house.listDBox.getflaxTrue();
    if (chkSelt && chkSelt.length > 0) {
        $(".MoveRoom,.LockRoom,.UnlockRoom,.SetNewHouse,.DelRoom").each(function () {
            var tItem = $(this);
            if (tItem.attr("disabled") != true) {
                $(tItem).removeClass("opt-font-color-gray");
            }
        });
    } else {
        $(".MoveRoom,.LockRoom,.UnlockRoom,.SetNewHouse,.DelRoom").each(function () {
            var tItem = $(this);
            if (tItem.prop("disabled") != true) {
                $(tItem).addClass("opt-font-color-gray");
            }
        });
        $(".houseItemAll").attr("checked", false);
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form(); form.render("checkbox");
        });
    }
    if (chkSelt && chkSelt.length == 2) {
        $(".ComRoom").removeClass("opt-font-color-gray");
    } else {
        $(".ComRoom").addClass("opt-font-color-gray");
    }
}

//获取房间编辑
house.getEdit = function () {
    var id = $(this).attr("HouseID");
    if (!(id > 0)) {
        layer.msg("操作房间信息异常，请尝试刷新！");
        return;
    }
    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/house-edit-view",
        data: { id: id, marketLevel: house.marketLevel },
        success: function (res) {
            house.getEdit.index = layer.open({
                title: "编辑房间信息",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['630px', '460px'],
                content: "<div id='houseEdit'>" + $(res).html() + "</div>"
            });

            //单元名称下拉框绑定
            GetUnitName();

            $.ajax({
                type: "Post",
                url: "/EstateManage/estate-house-type",
                data: { estId: building.estateId },
                success: function (res) {
                    $("select[name='HouseTypeImgID']").empty();
                    var html = "  <option value=\"no\">-请选择-</option>";
                    if (res.ResultNo == "0") {
                        for (var i = 0; i < res.Result.length; i++) {
                            if (res.Result[i]["HouseTypeName"] != null && res.Result[i]["HouseTypeName"] != "") {
                                html += "<option value=\"" + res.Result[i]["HouseTypeImgID"] + "\"  data-ShareArea=\"" + res.Result[i]["ShareArea"] + "\" data-BuildingArea=\"" + res.Result[i]["BuildingArea"] + "\"  data-ActualArea=\"" + res.Result[i]["ActualArea"] + "\">" + res.Result[i]["HouseTypeName"] + "</option>";
                            }
                        }
                    }
                    $("select[name='HouseTypeImgID']").append(html);
                    $("select[name='HouseTypeImgID']").val($(".houseN").attr("data-id"));
                    layui.use('form', function () {//要重新渲染一下
                        var $ = layui.jquery,
                            form = layui.form();
                        form.render();
                    });
                }
            })
            $("#houseEdit .item-group-add:eq(0)").click(function () {
                var box = $("#houseEdit .HouseRightNameIdBox");
                var obj = $(this);
                var length = $(obj).parents(".HouseRightNameIdBox:eq(0)").find(".item-group").length;
                if (length >= 5) {
                    layer.msg("房号产证名最多添加五个！");
                    return;
                }
                var houseRightNameTemp = $('<div class="item-group" style="display:inline-block; margin-bottom:15px; margin-right:15px;">\
                   <input type="text" name="HouseRightName" value="" maxlength="20" class="layui-input" style="display:inline-block; width:145px;" /><span class="layui-btn item-group-del deleteInput" style="background-color: #BC0000;width:32px; padding:0px 8px; "><i class="layui-icon">ဆ</i></span>\
                   </div>');

                var delObj = houseRightNameTemp.find(".item-group-del:eq(0)");
                $(delObj).click(function () {
                    $(this).parents(".item-group:eq(0)").remove();
                });
                $(box).append(houseRightNameTemp);
            });
            

            $("#houseEdit .item-group-del:eq(0)").click(function () { $(this).parents(".item-group:eq(0)").remove(); });
            house.shadeClose();
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render();
            });
        },
        error: function () {
            layer.close(house.getEdit.index);
            house.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}

//获取房间车位编辑
house.getEditCW = function () {
    var id = $(this).attr("HouseID");
    if (!(id > 0)) {
        layer.msg("操作车位信息异常，请尝试刷新！");
        return;
    }
    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/house-editcw-view",
        data: { id: id },
        success: function (res) {
            house.getEditCW.index = layer.open({
                title: "编辑车位信息",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['625px', '200px'],
                content: "<div id='houseEditCW'>" + $(res).html() + "</div>"
            });
            house.shadeClose();
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render();
            });
        },
        error: function () {
            layer.close(house.getEditCW.index);
            house.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}


//房间编辑
house.edit = function (item) {
    house.shadeLoad();
    item = item || [];
    $.ajax({
        type: "Post",
        url: "/EstateManage/house-edit-save",
        data: item,
        success: function (res) {
            if (res.ResultNo == "0") {
                layer.msg("编辑成功!", { icon: 1 });
                house.initList(house.searchFormD, house.index);
            } else {
                layer.msg("编辑失败:" + (res.Message || ""), { icon: 2 });
            }
            house.shadeClose();
            layer.close(house.getEdit.index);
            layer.close(house.getEditCW.index);
        },
        error: function () {
            layer.msg('请求异常', { icon: 3 });
            house.shadeClose();
        }
    });
}

//房间转移
house.move = function (t) {
    if (!house.isStatus()) return;
    var mtItem = [];
    mtItem[mtItem.length] = { "name": "tBuildId", "value": t };
    mtItem[mtItem.length] = { "name": "oBuildId", "value": house.buildingId };
    var data = $.merge(mtItem, house.move.Selt);

    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/house-batchtransfer",
        data: data,
        success: function (res) {
            house.shadeClose();
            if (res.ResultNo == "0") {
                house.initList(house.searchFormD);
                layer.close(house.move.index);
                layer.msg("转移成功!", { icon: 1 });
            } else {
                layer.msg("转移失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            house.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}

//房间删除
house.delt = function (ids) {
    if (!house.isStatus()) return;
    if (!(ids.length > 0)) {
        layer.msg("请求数据异常，请尝试刷新重试！", { icon: 2 });
        return;
    }
    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/build-house-delete",
        data: ids,
        success: function (res) {
            house.shadeClose();
            if (res.ResultNo == "0") {
                house.initList(house.searchFormD);
                layer.msg("删除成功!", { icon: 1 });
            } else {
                layer.msg("删除失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            house.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}

//房间锁定
house.lock = function (ids) {
    if (!house.isStatus()) return;
    if (!(ids.length > 0)) {
        layer.msg("请求数据异常，请尝试刷新重试！", { icon: 2 });
        return;
    }
    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/house-lock",
        data: ids,
        success: function (res) {
            house.shadeClose();
            if (res.ResultNo == "0") {
                house.initList(house.searchFormD, house.index);
                layer.msg("锁定成功!", { icon: 1 });
            } else {
                layer.msg("锁定失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            house.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}

//房间解锁
house.unlock = function (ids) {
    if (!house.isStatus()) return;
    if (!(ids.length > 0)) {
        layer.msg("请求数据异常，请尝试刷新重试！", { icon: 2 });
        return;
    }
    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/house-unlock",
        data: ids,
        success: function (res) {
            house.shadeClose();
            if (res.ResultNo == "0") {
                house.initList(house.searchFormD, house.index);
                layer.msg("解锁成功!", { icon: 1 });
            } else {
                layer.msg("解锁失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            house.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}

//房间合并
house.merge = function (data) {
    if (!house.isStatus()) return; if (!(data.oHouseId > 0) && !(data.tHouseId > 0)) {
        layer.msg("合并房间信息异常:请尝试刷新!", { icon: 2 });
        return;
    }
    house.shadeLoad();
    $.ajax({
        type: "Post",
        url: "/EstateManage/house-merge",
        data: data,
        success: function (res) {
            house.shadeClose();
            if (res.ResultNo == "0") {
                house.initList(house.searchFormD);
                layer.close(house.merge.index);
                layer.msg("合并成功!", { icon: 1 });
            } else {
                layer.msg("合并失败:" + (res.Message || ""), { icon: 2 });
            }
        },
        error: function () {
            house.shadeClose();
            layer.msg('请求异常', { icon: 3 });
        }
    });
}


///户型名下拉框改变事件
var form = layui.form();
form.on('select(houseNameType)', function (data) {
    var type = $(data.elem).attr("data-type");//1是生成单个  2批量生成
    if (type == 1 || type == 2) {
        $(".look-" + type + " input[name='ShareArea']").val($(data.elem).find("option:selected").attr("data-ShareArea"));
        $(".look-" + type + " input[name='BuildingArea']").val($(data.elem).find("option:selected").attr("data-BuildingArea"));
        $(".look-" + type + " input[name='ActualArea']").val($(data.elem).find("option:selected").attr("data-ActualArea"));
    }
    else {//修改
        $("input[name='ShareArea']").val($(data.elem).find("option:selected").attr("data-ShareArea"));
        $("input[name='BuildingArea']").val($(data.elem).find("option:selected").attr("data-BuildingArea"));
        $("input[name='ActualArea']").val($(data.elem).find("option:selected").attr("data-ActualArea"));
    }
});


$(function () {
    if (building.marketLevel == 3) {
        $(".hiddenBtn").css("display", "")
    }
    else {
        $(".hiddenBtn").css("display", "none")
    }
    ///户型名下拉框绑定
    $.ajax({
        type: "Post",
        url: "/EstateManage/estate-house-type",
        data: { estId: building.estateId },
        success: function (res) {
            $("select[name='HouseTypeImgID']").empty();
            var html = "  <option value=\"no\">-请选择-</option>";
            var strVar = "";
            if (res.ResultNo == "0") {
                for (var i = 0; i < res.Result.length; i++) {
                    if (res.Result[i]["HouseTypeName"] != null && res.Result[i]["HouseTypeName"] != "") {
                        html += "<option value=\"" + res.Result[i]["HouseTypeImgID"] + "\"   data-ShareArea=\"" + res.Result[i]["ShareArea"] + "\" data-BuildingArea=\"" + res.Result[i]["BuildingArea"] + "\"  data-ActualArea=\"" + res.Result[i]["ActualArea"] + "\">" + res.Result[i]["HouseTypeName"] + "</option>";
                    }
                }
            }
            $("select[name='HouseTypeImgID']").append(html);
        }
    })

    dicItems.seltInit('select[name="DistrictID"]', "District");  //行政区
    dicItems.seltEnumItemsInit('select[name="Direction"]', function (n, i) {
        return n.EnumName == "Direction" //朝向
    });
    //控件初始化 表单、菜单、分页组件等
    layui.use('element', function () {
        var element = layui.element();
        var form = layui.form();
        form.render();
    });

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        /*全选*/
        form.on('checkbox(houseAllChoose)', function (data) {

            var table = $(data.elem).parents(".houselist");
            var child = $(table).find('tbody input[type="checkbox"].houseItem');
            var chkListBox = house.listDBox;
            child.each(function (index, item) {
                var titem = $.tmplItem($(item)).data || {};
                if (data.elem.checked) {
                    if (!chkListBox.chkMaxIsOk()) {
                        data.elem.checked = false;
                        return false;
                    }
                    var d = new chkListBox.option;
                    d.id = titem.HouseID;
                    d.labelN = titem.RoomNo;
                    d.page = house.index;
                    d.original = titem;
                    chkListBox.setCheckedS(d);
                } else {
                    chkListBox.clrCheckedS(titem.HouseID);
                }
                item.checked = data.elem.checked;
            });
            //house.btnSetDisStyle(table);
            house.btnSetDisStyle();
            form.render('checkbox');
        });

        form.on("checkbox(houseItemSelt)", function (data) {
            var item = $.tmplItem($(data.elem)).data || {};
            var chkListBox = house.listDBox;
            if (data.elem.checked) {
                if (!chkListBox.chkMaxIsOk()) {
                    data.elem.checked = false;
                    form.render('checkbox');
                    return true;
                }
                var d = new chkListBox.option;
                d.id = item.HouseID;
                d.labelN = item.RoomNo;
                d.page = house.index;
                d.original = item;
                chkListBox.setCheckedS(d);
            } else {
                chkListBox.clrCheckedS(item.HouseID);
            }
            house.btnSetDisStyle();
        });
        /*房间添加*/
        form.on("submit(houseadd)", function (data) {
            var item = data.field;
            house.add(item);
        });
        /*批量添加*/
        form.on("submit(housebatchadd)", function (data) {
            var item = data.aFields;
            house.batchAdd(item);
        });
        /*编辑*/
        form.on("submit(houseEditConven)", function (data) {
            var field = data.field;
            house.edit(field);
        });
        /*合并*/
        form.on("submit(housemerge)", function (data) {
            var tdata = data.aFields,
                oHouseId = $(data.elem).parents(".layui-form").find('.room1 input[name="RoomNoID"]:eq(0)').val(),
                tHouseId = $(data.elem).parents(".layui-form").find('.room2 input[name="RoomNoID"]:eq(0)').val(),
                propertyChiefDept = $(data.elem).parents(".layui-form").find('select[name="beLonger"] option:selected').data("propertychiefdept");
            var item = {
                oBuild: house.buildingId,
                oHouseId: oHouseId,
                tHouseId: tHouseId,
                IsMergeFollow: tdata["IsMergeFollow"],
                IsMergeContact: tdata["IsMergeContact"],
                IsMergeLog: tdata["IsMergeLog"],
                PropertyChiefKeyId: tdata["beLonger"],
                PropertyChiefDeptKeyId: propertyChiefDept
            };
            house.merge(item);
        });
        /*转移*/
        form.on("submit(housemove)", function (data) {
            var subObj = data.elem;

            var formObj = $(subObj).parents(".layui-form:eq(0)");
            var buildingNameObj = $(formObj).find("input[name='BuildingName']:eq(0)");
            var buildingIdObj = $(formObj).find("input[name='BuildingID']:eq(0)");
            var isTrue = autocompleteHideVerify(buildingNameObj, buildingIdObj);
            if ($(".layui-layer-tips").length > 0 || !isTrue) {
                return false;
            }
            house.move(data.aFields.BuildingID);
        });

        /*是否双拼*/
        form.on("checkbox(IsDuplexHouseCheck)", function (data) {
            var obj = data.elem;
            var box = $(obj).parents(".layui-form");
            IsDuplexHouse(box, obj.checked);
        });

        form.LoadInitDef("body", function (t, tbdy, velem) {
            var iputElem = "#houseAdd input" + velem + "," + "#houseAddCW input" + velem
                + "," + "#houseEdit input" + velem + "," + "#houseEditCW input" + velem
                + "," + "#houseMove input" + velem;
            var seltElem = "#houseAdd select" + velem
                + "," + "#houseEdit select" + velem
                + "," + "#houseMove select" + velem;
            $(tbdy).off("blur", iputElem).on("blur", iputElem, function (e) {
                form.chkVerify($(this));
            });
            $(tbdy).off("change", seltElem).on("change", seltElem, function (e) {
                form.chkVerify($(this));
            });
            var inputFocus_hmove = "#houseMove" + " input[name='BuildingName']:eq(0)" + velem;
            $(tbdy).off("focus", inputFocus_hmove).on("focus", inputFocus_hmove, function (e) {
                var estateIdObj = $(this).parents("#houseMove").find('input[name="EstateID"]')
                estateIdVal = $(estateIdObj).val();
                if (!(estateIdVal > 0)) {
                    form.tempEtips({ vtype: "focus_etips_move", msg: "请先选择完整楼盘！", labt: true }, $(this));
                }
            });
        });

        form.verify({
            bro_integer_tmin: function (value, item) {
                var reg = this.integer_num(value, item);
                if (reg && reg.length > 0) {
                    return reg;
                }
                var bro_integer_max = $(item).attr("max_integer");
                var maxVal = "";
                if ((bro_integer_max - 0).toString() != "NaN") {  //判断是否为字符类型还是数值类型
                    maxVal = bro_integer_max;
                    if ((maxVal - 0) < value) {
                        return "此项值必须小于" + maxVal + "的值！";
                    }
                } else {
                    var tempObj = $(item).parents(".layui-form:eq(0)").find(bro_integer_max);
                    var maxObj = $($(tempObj)[0]);
                    maxVal = maxObj.val();
                    if ($.trim(maxVal).length > 0 && (maxVal - 0) < value) {
                        var tempVal = value;
                        $(item).val(maxVal);
                        $(maxObj).val(tempVal);
                    }
                }
            },
            bro_integer_tmax: function (value, item) {
                var reg = this.integer_num(value, item);
                if (reg && reg.length > 0) {
                    return reg;
                }
                if ($.trim(value).length == 0) { return; }
                var bro_integer_min = $(item).attr("mix_integer");
                var minVal = "";
                if ((bro_integer_min - 0).toString() != "NaN") {  //判断是否为字符类型还是数值类型
                    minVal = bro_integer_min;
                    if ((minVal - 0) > value) {
                        return "此项值必须大于" + minVal + "的值！";
                    }
                } else {
                    var tempObj = $(item).parents(".layui-form:eq(0)").find(bro_integer_min);
                    var minObj = $($(tempObj)[0]);
                    minVal = minObj.val();
                    if ($.trim(minVal).length > 0 && (minVal - 0) > value) {
                        var tempVal = value;
                        $(item).val(minVal);
                        $(minObj).val(tempVal);
                    }
                }
            },
            houseno_batch_rangerule: function (value, item) { //批量添加房号起始和结束范围
                var regnum2 = /(^0$)|(^[1-9]?[1-9]$)/;
                var regstr = /(^[a-z]$)|(^[A-Z]$)/;
                if (regnum2.test(value)) {
                    if ($.trim(value).length > 0 && (value - 0).toString() != "NaN") {
                        if (!((value - 0) >= 0 && (value - 0) <= 99)) {
                            return "值不能超出0-99";
                        }
                    }
                } else if (!regstr.test(value)) {
                    return "此项值只能为单个字母，或两位正整数！";
                }
            },
            houseno_add_rule: function (value, item) {  //房号规则验证

                if (!($.trim(value).length > 0)) { return; }
                var houseRule = estate.houseRoomNoRule;
                var isexc = $(item).parents(".layui-form").find('[name="IsSpecialRoomNo"]:checked');
                if (!(isexc.length > 0)) {
                    if (houseRule) {
                        var reg = new RegExp(houseRule);
                        if (typeof hosueRule === "object" && !reg.test(value)) {
                            return "房号格式错误！";
                        }
                    }

                }
            }
        });
    });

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
    $(".searchHouse input[name='RoomNo']").autocomplete({
        minLength: 1,
        source: function (request, response) {
            $.ajax({
                type: "POST",
                url: "/EstateManage/build-house-list",
                data: { BuildingID: house.buildingId, RoomNo: request.term },
                success: function (res) {
                    if (res.ResultNo == "0") {
                        var resd = res.Result || {};
                        var obj = resd["Data"];
                        response($.map(obj, function (item) {
                            return { label: item.RoomNo, value: item.RoomNo }
                        }));
                    }
                }
            });
        }
    }).dblclick(function () {
        $(this).autocomplete("search");
    });
    /*双拼房-- 房号产证名*/
    var IsDuplexHouse = function (box, isTrue) {
        var box = $(box).find(".HouseRightNameIdBox");
        var item0 = $(box).find(".item-group:eq(0)");
        var addHav = $(item0).find(".item-group-add");
        if (isTrue) {
            $(addHav).show();
        } else {
            $(addHav).hide();
            $(item0).siblings(".item-group").remove();
        }
    }
    /*房间搜索*/
    $(".searchHouseBtn").click(function () {
        house.index = 1;
        var obj = $(this);
        var roomNo = $($(obj).parents(".searchHouse:eq(0)").find('[name="RoomNo"]')).val();
        if (house.buildingId > 0) {
            $.extend(house.searchFormD, { RoomNo: roomNo });
            house.initList(house.searchFormD);
        }
    });


    /*新增房间*/
    $(".AddRoom").click(function () {
        GetUnitName();
        //单元名称下拉框绑定
        var html = "";
        if (building.marketLevel == 3) {
            html = $(".AddHtml").html();
        }
        else {
            html = $(".AddHtmlNew").html();
        }
        house.add.index = layer.open({
            title: "新增房间信息",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['630px', '460px'],
            content: "<div id='houseAdd'>" + html + "</div>"
        });
        /*产证名绑定事件*/
        $("#houseAdd .item-group-add:eq(0)").click(function () {
            var box = $("#houseAdd .HouseRightNameIdBox");
            var obj = $(this);
            var length = $(obj).parents(".HouseRightNameIdBox:eq(0)").find(".item-group").length;
            if (length >= 5) {
                layer.msg("房号产证名最多添加五个！");
                return;
            }
            var houseRightNameTemp = $('<div class="item-group" style="display:inline-block; margin-bottom:15px; margin-right:15px;">\
                   <input type="text" name="HouseRightName" value="" maxlength="20" class="layui-input" style="display:inline-block; width:145px;" /><span class="layui-btn item-group-del" style="background-color: #BC0000;width:32px; padding:0px 8px; "><i class="layui-icon">ဆ</i></span>\
                   </div>');

            var delObj = houseRightNameTemp.find(".item-group-del:eq(0)");
            $(delObj).click(function () {
                $(this).parents(".item-group:eq(0)").remove();
            });
            $(box).append(houseRightNameTemp);
        });
        //动态加载后 重新渲染from控件
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
    });

    /*新增车位*/
    $(".AddRoomCW").click(function () {
        house.add.index = layer.open({
            title: "新增车位信息",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            winmove: function () {
                layer.readTipsAll();
            },
            area: ['650px', '280px'],
            content: "<div id='houseAddCW'>" + $(".AddHtmlCW").html() + "</div>"
        });
        //动态加载后 重新渲染from控件
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
    });

    $("#CrossPage").click(function (e) {
        var tagObj = e.target;
        var showChkBox = $(this).find(".CrossPage_Box");
        var btnIcon = $(this).find(".CrossPage_Icon_State");
        if ($(tagObj).hasClass("CrossPage_Icon_State") || $(tagObj).hasClass("arrow")) {
            showChkBox.toggle(0, function (e) {
                if ($(this).is(":visible") || $.trim($(this).html()) == "") {
                    btnIcon.find("i.arrow").html("&#xe619;");
                    btnIcon.find("i.del").show();
                    var chkListBox = house.listDBox;
                    var chkSItem = chkListBox.InitHtml(chkListBox.checkedS);
                }
                if (!$(this).is(":visible")) {
                    btnIcon.find("i.arrow").html("&#xe61a;");
                    btnIcon.find("i.del").hide();
                }
            });
        }
        if ($(tagObj).hasClass("del")) {
            house.listDBox.removeChkSAll();
            showChkBox.hide();
            btnIcon.find("i.arrow").html("&#xe61a;");
            btnIcon.find("i.del").hide();

        }
    }).mouseleave(function (e) {
        var showChkBox = $(this).find(".CrossPage_Box");
        var btnIcon = $(this).find(".CrossPage_Icon_State");
        btnIcon.find("i.arrow").html("&#xe61a;");
        btnIcon.find("i.del").hide();
        $(showChkBox).hide();
    });
    /*删除房间*/
    $(".DelRoom").click(function () {
        var chkListBox = house.listDBox;
        var checkedS = chkListBox.getflaxTrue();
        var length = checkedS.length;
        if (length <= 0) {
            parent.layer.msg("请选择数据！")
            return;
        } else {
            var buildHouseS = $.map(checkedS, function (v, i) {
                var txOpt = $.extend(new chkListBox.option, v);
                return { "name": "ids", "value": txOpt.id };
            });
            if (buildHouseS.length <= 0) {
                layer.msg("选择数据异常:请尝试刷新重试！")
                return;
            }
            layer.confirm('确定要删除勾选的数据吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                house.delt(buildHouseS);
            }, function () {
                layer.close();
            });

        }
    })


    /*锁定房间*/
    $(".LockRoom").click(function () {
        var chkListBox = house.listDBox;
        var checkedS = chkListBox.getflaxTrue();
        var length = checkedS.length;
        if (length <= 0) {
            parent.layer.msg("请选择数据！")
            return;
        } else {
            var ids = [];
            $.each(checkedS, function (i, _item) {
                var tempOpt = $.extend(new chkListBox.option, _item);
                ids[ids.length] = { name: "ids", value: tempOpt.id };
            });
            layer.confirm('确定要锁定勾选的房间吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                house.lock(ids);
            }, function () {
                layer.close();
            });

        }
    })

    /*解锁房间*/
    $(".UnlockRoom").click(function () {
        var chkListBox = house.listDBox;
        var checkedS = chkListBox.getflaxTrue();
        var length = checkedS.length;
        if (length <= 0) {
            parent.layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        } else {
            var ids = [];
            $.each(checkedS, function (i, _item) {
                var tempOpt = $.extend(new chkListBox.option, _item);
                ids[ids.length] = { name: "ids", value: tempOpt.id };
            });
            layer.confirm('确定要解锁勾选的房间吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                house.unlock(ids);
            }, function () {
                layer.close();
            });

        }
    })

    /*转移房间*/
    $(".MoveRoom").click(function () {
        var chkListBox = house.listDBox;
        var checkedS = chkListBox.getflaxTrue();
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        }
        var buildHouseS = $.map(checkedS, function (_item, i) {
            var tempOpt = $.extend(new chkListBox.option, _item);
            return { "name": "ids", "value": tempOpt.id };
        });

        house.move.Selt = buildHouseS;
        house.move.index = parent.layer.open({
            title: "转移房间",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            winmove: function () {
                layer.readTipsAll();
            },
            delay: 500,
            scroll: true,
            scrollbar: false,
            area: ['590px', '300px'],
            content: "<div id='houseMove'>" + $(".HouseMoveHtml").html() + "</div>"
        });

        var estateNameObj = $("#houseMove").find('input[name="EstateName"]:eq(0)');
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
            }
        }).blur(function (e) {
            var tipsId = $(this).attr("tipsId");
            layer.close(tipsId);
        });
        $(estateNameObj).autocomplete({
            minLength: 0,
            source: function (request, response) {
                var districtObj = $("#houseMove").find('select[name="DistrictID"]'),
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
        var buildingNameObj = $("#houseMove").find('input[name="BuildingName"]:eq(0)');

        $(buildingNameObj).autocomplete({
            minLength: 0,
            source: function (request, response) {
                var estateIdObj = $("#houseMove").find('input[name="EstateID"]'),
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
                $(this).parent().find('input[name="BuildingID"]:eq(0)').val(ui.item.buidlignId);
            }
        }).keyup(function (e) {
            $(this).parent().find('input[name="BuildingID"]:eq(0)').val("");
        }).dblclick(function () {
            $(this).autocomplete("search");
        });

        //动态加载后 重新渲染from控件
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
    })

    $(".SetNewHouse").click(function () {
        var chkListBox = house.listDBox;
        var checkedS = chkListBox.getflaxTrue();
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        }

        var buildHouseS = $.map(checkedS, function (_item, i) {
            var tempOpt = $.extend(new chkListBox.option, _item);
            return { "name": "ids", "value": tempOpt.id };
        });
        layer.confirm('你确定将选中的房间设置为一手房源吗？', {
            btn: ['确认', '取消'] //按钮
        }, function () {
            house.shadeLoad();
            $.ajax({
                type: "POST",
                url: "/EstateManage/house-set-isnew",
                data: buildHouseS,
                success: function (res) {
                    if (res.ResultNo == "0") {
                        var chkListBox = house.listDBox;
                        chkListBox.removeChkSAll();
                        house.initList(house.searchFormD, house.index);
                        $.each(checkedS, function (i, e) {
                            e.checked = false;
                        });
                        house.btnSetDisStyle();
                        layer.msg('设置一手房源成功！', { icon: 1 });
                    } else {
                        layer.msg('操作失败:' + res.Message, { icon: 2 });
                    }
                    house.shadeClose();

                },
                error: function () {
                    layer.msg('异常错误', { icon: 3 });
                    house.shadeClose();
                }
            });
        }, function () {
            layer.close();
        });
    });

    /*合并房间*/
    $(".ComRoom").click(function () {
        //var checkedS = $(".houselist .layui-form-checked").siblings("input.houseItem");
        var chkListBox = house.listDBox;
        var checkedS = chkListBox.getflaxTrue();
        var length = checkedS.length;
        if (length != 2) {
            parent.layer.msg("必须选择两条数据才能合并操作！")
            return;
        }
        //var buildHouseS = $.map(checkedS, function (v, i) {
        //    var _item = $.tmplItem($(v));
        //    if (_item.data.HouseID > 0) {
        //        return { roomNo: _item.data.RoomNo, houseId: _item.data.HouseID ,AplusID:_item.data.AplusID };
        //    }
        //});

        //if (buildHouseS.length != 2) {
        //    layer.msg("选择数据异常:请尝试刷新重试！")
        //    return;
        //}
        var buildHouseS = $.map(checkedS, function (_item, i) {
            var tempOpt = $.extend(new chkListBox.option, _item);
            return { roomNo: tempOpt.labelN, houseId: tempOpt.id, AplusID: tempOpt.original.AplusID };

        });

        var coefD = $.map(buildHouseS, function (v, i) {
            return { "name": "ids", "value": v.houseId };
        });

        house.shadeLoad();
        $.ajax({
            type: "Post",
            url: "/EstateManage/house-merge-coef",
            data: coefD,
            success: function (res) {
                if (res.ResultNo == 0) {
                    var d = res.Result;

                    var roomNo1 = buildHouseS[0].roomNo,
                        roomNoId1 = buildHouseS[0].houseId,
                        roomAplusID1 = buildHouseS[0].AplusID;

                    var roomNo2 = buildHouseS[1].roomNo,
                        roomNoId2 = buildHouseS[1].houseId,
                        roomAplusID2 = buildHouseS[1].AplusID;

                    var room1D = $.grep(d, function (n, i) {
                        return n.HouseKeyId == roomAplusID1;
                    }),
                        room2D = $.grep(d, function (n, i) {
                            return n.HouseKeyId == roomAplusID2;
                        });
                    if (!(room1D.length > 0) || !(room2D.length > 0)) {
                        layer.msg("与房源匹配对应信息异常，请尝试刷新重试！");
                    } else {
                        house.merge.openInitPropertyInfo = d;
                        house.merge.index = parent.layer.open({
                            title: "合并房间",
                            type: 1,
                            skin: 'layui-layer-demo', //样式类名
                            anim: 2,
                            scrollbar: false,
                            area: ['660px', '320px'],
                            content: "<div id='houseMerge'>" + $(".HouseMergeHtml").html() + "</div>"
                        });
                        var room1 = $("#houseMerge .room1"),
                            room2 = $("#houseMerge .room2");
                        room1.children(".RoomNo").text(roomNo1 + "[" + (room1D[0].PropertyNo || "") + "]");
                        room1.children('input[name="RoomNoID"]').val(roomNoId1);

                        room2.children(".RoomNo").text(roomNo2 + "[" + (room2D[0].PropertyNo || "") + "]");
                        room2.children('input[name="RoomNoID"]').val(roomNoId2);

                        var beLonger = $('#houseMerge select[name="beLonger"]');
                        $.each(d, function (i, _item) {
                            var sOption = '<option value="' + _item.PropertyChiefKeyId + '"data-propertychiefdept="' + _item.PropertyChiefDeptKeyId + '">' + (_item.PropertyChiefName || "") + '</option>';
                            beLonger.append(sOption);
                        });
                        //动态加载后 重新渲染from控件
                        layui.use('form', function () {
                            var $ = layui.jquery,
                                form = layui.form();
                            form.render();
                        });
                    }

                } else {
                    layer.msg("获取房源相关信息失败:" + res.Message, { icon: 3 });
                    house.error = res.Result || "";
                }

                house.shadeClose();
            },
            error: function () {
                layer.msg('异常错误', { icon: 3 });
                house.shadeClose();
            }
        });

    })

    /*交换房间*/
    $("html").off("click", "#houseMerge .ChangeRoom").on("click", "#houseMerge .ChangeRoom", function () {
        var obj = $(this), formElem = $(obj).parents(".layui-form:eq(0)"),
            room1 = $(formElem).find(".room1:eq(0)"),
            room2 = $(formElem).find(".room2:eq(0)");
        var tempRoomHtml = $(room1).html();
        room1.html(room2.html());
        room2.html(tempRoomHtml);
    })
    /*取消编辑*/
    $("html").off("click", "#houseMgrHome.cancelAdd").on("click", "#houseMgrHome.cancelAdd", function () {
        layer.closeAll();
    })

});
