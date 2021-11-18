var estateDetail = {
    houseRoomNoRule: null
};
//字典项参数初始化(全局预加载)
estateDetail.setDetailDicParam = function (atr) {
    var obj = $("[" + atr + "]");
    $.each($(obj), function (i, e) {
        var titem = $(this), tempEnumId = titem.attr(atr)
            , tStr = "--";
        if (tempEnumId > 0) {
            tStr = dicItems.getEnumItemName(function (n, i) {
                return n.ItemID == tempEnumId;
            });
            $(titem).text(tStr);
        }
    });
}

var building = {
    index: 1,//默认初始化当前第几页,可以不填默认为1  
    //pagezt: 0,//是否已初始化分页 0当前没有初始化分页 1已初始化分页 
    pagecount: 0,
    searchFormD: {},
    dataBody: ".buildinglist tbody",   //数据显示部分对象选择器
    dataTempl: "#BuildingMgrHomeTD",   //模板id
    error: "",          //错误数据记录
    estateId: 0
};
/*栋座数据加载项$(building.dataTempl)*/
building.initList = function (search) {
    building.shadeLoad();
    var data = search || {};
    data["PageIndex"] = this.index;
    $.ajax({
        type: "Post",
        url: "/EstateManageS/est-building-list",
        data: data,
        success: function (res) {
            if (res.ResultNo == 0) {
                $(building.dataBody).empty();
                var data = res.Result;
                if (data["Data"].length > 0) {
                    var result = building.dataFormat(data["Data"]);
                    $(building.dataTempl).tmpl(result).appendTo(building.dataBody);
                    //绑定删除按钮 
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
                building.pagecount = Math.ceil(data.TotalCount / 15);
                if (tempcount != building.pagecount)
                    building.pageInit(data.TotalCount);
            } else {
                layer.msg(("building" + (res.Message || '获取栋座信息错误！')), { icon: 3 });
                building.error = res.Result || "";
            }
            building.shadeClose();
        },
        error: function () {
            layer.msg('异常错误', { icon: 3 });
            building.shadeClose();
        }
    });
}

/*数据格式化*/
building.dataFormat = function (data) {
    $.each($(data), function (i, _item) {
        _item.DenyAdd = _item.DenyAdd == true ? "是" : "否";
        _item.DenyDelete = _item.DenyDelete == true ? "是" : "否";
        _item.StairTypeName = _item.StairTypeName || "-";
        _item.PropertyUsageName = _item.PropertyUsageName || "-";
        _item.PropertyTypeName = _item.PropertyTypeName || "-";
    });
    return data;
}

/*无数据显示html*/
building.notDHtml = function () {
    var notHtml = "<tr><td colspan=" + ($(this.dataTempl).attr("length")) + ">暂无数据</td></tr>";
    return notHtml;
}

/*分页初始化*/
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
                building.initList(building.searchFormD);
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
                url: "/EstateManageS/est-building-list",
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

/*打开加载页面*/
building.shadeLoad = function (options) { loadingshade(options); }

/* 关闭加载页面*/
building.shadeClose = function (options) { closeshade(options); }

var house = {
    index: 1,//默认初始化当前第几页,可以不填默认为1  
    //pagezt: 0,//是否已初始化分页 0当前没有初始化分页 1已初始化分页 
    pagecount: 0,
    searchFormD: {},
    dataBody: ".houselist tbody",   //数据显示部分对象选择器
    dataTempl: "#HouseMgrHomeTD",
    buildingId: 0
};
//房间加载项$(house.dataTempl)
house.initList = function (search) {
    house.shadeLoad({ body: "#houseMgrHome" });
    var data = search || {};
    data["PageIndex"] = this.index;
    $.ajax({
        type: "Post",
        url: "/EstateManageS/build-house-list",
        data: data,
        success: function (res) {
            if (res.ResultNo == 0) {
                $(house.dataBody).empty();
                var data = res.Result;
                if (data["Data"].length > 0) {
                    var result = house.dataFormat(data["Data"]);
                    $(house.dataTempl).tmpl(result).appendTo(house.dataBody);
                    //绑定编辑按钮 
                    $(".op-edit-room").bind("click", house.getEdit);
                    layui.use('form', function () {
                        var form = layui.form();
                        form.render("checkbox");
                    });
                } else {
                    var notHtml = house.notDHtml();
                    $(notHtml).appendTo(house.dataBody);
                }
                var tempcount = house.pagecount;
                house.pagecount = Math.ceil(data.TotalCount / 15);
                if (tempcount != house.pagecount)
                    house.pageInit(data.TotalCount);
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
    var notHtml = "<tr><td colspan=" + ($(house.dataTempl).attr("length")) + ">" + (msg || "暂无数据") + "</td></tr>";
    return notHtml;
}

//分页初始化
house.pageInit = function (totalCount) {

    layui.use(['laypage', 'layer'], function () {
        var laypage = layui.laypage,
            layer = layui.layer;

        laypage({
            cont: 'housepage',
            pages: house.pagecount,
            totalcount: totalCount,
            skin: '#BC0000',
            jump: function (obj, first) {
                //得到了当前页，用于向服务端请求对应数据
                var curr = obj.curr;
                if (curr == house.index) { return; } //阻止二次查询
                house.index = curr;
                house.initList(house.searchFormD);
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

//房间自动提示
house.houseNameDimBind = function (houseObj) {
    $(houseObj).autocomplete({
        minLength: 1,
        source: function (request, response) {
            $.ajax({
                type: "POST",
                url: "/EstateManageS/build-house-list",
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
}

var loader = {};
loader.element = function () {
    layui.use('element', function () {
        var element = layui.element();
    });
}
loader.form = function () {
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
    });
}

$(function () {
    loader.element();

    //初始化页面字典参数值
    estateDetail.setDetailDicParam("detail_dic_load");

    /*全局侦听，主页面加载时注册即可*/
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
                url: "/EstateManageS/show-build-house",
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

    /*此处初始化加载栋座信息可在此处加载搜索事件*/
    $(".searchBuildingBtn").click(function () {
        building.index = 1;
        var obj = $(this);
        var buildingName = $($(obj).parent().find('[name="BuildingName"]')).val();
        if (building.estateId > 0) {
            $.extend(building.searchFormD, { BuildingName: buildingName });
        }
        building.initList(building.searchFormD);
    });
});

