var tempCityID = "-1";
var tempDistrictID = "-1";
$(function () {
    bindPropertyUsage($(".propertyUsage"));
    var estateID = getQueryString("estateID");
    if (estateID != null) {
        queryEstateFrameDetail(estateID, function (data) {
            render(data);
        });
    }
    else {
        bindCity(false,null,$("select[name='cityID']")[0]);
        bindCommunity();
    }

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(manageEdit)", function (data) {
            data.field["propertyUsages"] = getSumoSelectValues($(".propertyUsage"));
            data.field["estateID"]=estateID;
            console.log(data.field);
            buttonConfirmAjax($("#manageEdit"), function (callback) {
                ajaxDataResult($, "/bigestate/detail/edit", data.field, function (data) {
                    callback(data);
                })
            })
            return false;
        })

        form.on("select(cityID)", function (data) {
            var isCheck= bindDistrict(true, data.value , null,$("select[name='districtID']")[0]);
            bindWebDistrict(isCheck, data.value, null,$("select[name='webDistrictID']")[0]);
        });

        form.on("select(districtID)", function (data) {
            bindBusinessZone(true, data.value, null,$("select[name='zoneID']")[0]);
            bindGscope(true, data.value, null,$("select[name='gscopeID']")[0]);
        });
    });
})
var clearSelect=function(obj){
    var cityID =$("select[name='cityID']")[0];
    var districtID =$("select[name='districtID']")[0];
    var webDistrictID =$("select[name='webDistrictID']")[0];
    var zoneID =$("select[name='zoneID']")[0];
    var gscopeID =$("select[name='gscopeID']")[0];


    if(obj=="cityID"){
        districtID.value="-1";
        webDistrictID.value="-1";
        zoneID.value="-1";
        gscopeID.value="-1";
        $("#districtID option:gt(0)").remove();
        $("#webDistrictID option:gt(0)").remove();
        $("#zoneID option:gt(0)").remove();
        $("#gscopeID option:gt(0)").remove();
        tempCityID="-1";
        tempDistrictID="-1";
    }
    if(obj=="districtID"){
        zoneID.value="-1";
        gscopeID.value="-1";
        $("#zoneID option:gt(0)").remove();
        $("#gscopeID option:gt(0)").remove();
        tempDistrictID="-1";
    }

    layui.use('form', function () {
        var form = layui.form;
        form.render("select");
    });
}

var render=function (data){
    $("#estateAlias").val(data.result.estateAlias);
    $("#webEstateName").val(data.result.webEstateName);
    $("#estateName").val(data.result.estateName);
    $("#propertyUsage").val(data.result.propertyUsage);
    $("#certName").val(data.result.certName);
    $("#communityName").val(data.result.communityName);

    $("#landNumber").val(data.result.landNumber);
    $("#avgPrice").val(data.result.avgPrice);
    $("#roomNoRule").val(data.result.roomNoRule);
    $("#estateExpert").val(data.result.estateExpert);
    $("#sinaName").val(data.result.sinaName);
    $("#sofangName").val(data.result.sofangName);
    $("#anjukeName").val(data.result.anjukeName);
    bindCity(false, data.result.cityID,$("select[name='cityID']")[0]);
    bindDistrict(false,data.result.cityID, data.result.districtID,$("select[name='districtID']")[0]);
    bindWebDistrict(false,data.result.cityID, data.result.webDistrictID,$("select[name='webDistrictID']")[0]);
    bindBusinessZone(false,data.result.districtID, data.result.zoneID,$("select[name='zoneID']")[0])
    bindGscope(false,data.result.districtID, data.result.gscopeID,$("select[name='gscopeID']")[0]);

    $('#cbx1').prop("checked", data.result.cbx1);
    $('#cbx2').prop("checked", data.result.cbx2);
    $('#cbx3').prop("checked", data.result.cbx3);
    $('#cbx4').prop("checked", data.result.cbx4);
    $('#cbx5').prop("checked", data.result.cbx5);

    bindPropertyUsageValue($(".propertyUsage"),data);
    layui.use('form', function () {
        var form = layui.form;
        form.render("checkbox");
    });
}

var queryEstateFrameDetail=function (estateID,callback) {
    ajaxDataResult($,"/estateframe/detail", {"estateId":estateID},function (data) {
        callback(data);
    })
}


/*
var bindGscope=function(data,value){
    if(data.value=="-1"){
        return;
    }
    ajaxPagingResult($, "/dictionary/gscope/list", {"districtID": data.value}, function (data) {
        var gscopeID = $("select[name='gscopeID']")[0];
        $(gscopeID).html("<option value='-1'>板块</opton>");
        $(data.data).each(function (i, e) {
            $(gscopeID).append("<option value='" + e.gscopeID + "'>" + e.gscopeName + "</option>");
        });
        if(value!=null){
            $(gscopeID).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindBusinessZone=function (data,value) {
    if(data.value=="-1"){
        return;
    }
    ajaxPagingResult($, "/dictionary/businessZone/list", {"districtID": data.value}, function (data) {
        var zoneID = $("select[name='zoneID']")[0];
        $(zoneID).html("<option value='-1'>地理片区</opton>");
        $(data.data).each(function (i, e) {
            $(zoneID).append("<option value='" + e.zoneID + "'>" + e.zoneName + "</option>");
        });
        if(value!=null){
            $(zoneID).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindDistrict=function (data,value) {
    if(data.value=="-1"){
        return;
    }
    ajaxPagingResult($, "/dictionary/district/list", {"cityID": data.value}, function (data) {
        var districtID = $("select[name='districtID']")[0];
        $(districtID).html("<option value='-1'>行政区</opton>");
        $(data.data).each(function (i, e) {
            $(districtID).append("<option value='" + e.districtID + "'>" + e.districtName + "</option>");
        });
        if(value!=null){
            $(districtID).val(value);
            tempDistrictID=value;
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindWebDistrict=function (data,value) {
    if(data.value=="-1"){
        return;
    }
    ajaxPagingResult($, "/dictionary/webDistrict/list", {"cityID": data.value}, function (data) {
        var webDistrictID = $("select[name='webDistrictID']")[0];
        $(webDistrictID).html("<option value='-1'>城区</opton>");
        $(data.data).each(function (i, e) {
            $(webDistrictID).append("<option value='" + e.districtID + "'>" + e.districtName + "</option>");
        });
        if(value!=null){
            $(webDistrictID).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}


var bindCity=function(value){
    ajaxPagingResult($,"/dictionary/city/list",null,function (data) {
        var cityID =$("select[name='cityID']")[0];
        $(cityID).html("<option value='-1'>城市</opton>");
        $(data.data).each(function (i, e) {
            $(cityID).append("<option value='" + e.cityID + "'>" +e.cityName + "</option>");
        });
        if(value!=null){
            $(cityID).val(value);
            tempCityID=value;
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}*/

var bindCommunity=function(value){
    var districtID = $("#districtID").val();
    var cityID = $("#cityID").val();
    var zoneID, gscopeID;
    zoneID = $("#zoneID").val();
    gscopeID = $("#gscopeID").val();


    ajaxPagingResult($,"/bigestate/info/list",{
        "pageIndex": 1,
        "pageSize": 10000,
        "districtID": districtID,
        "zoneID": zoneID,
        "gscopeID": gscopeID,
        "cityId": cityID,
        "isBigEstate":true
    },function (data) {
        var communityID =$("select[name='communityID']")[0];
        $(communityID).html("<option value='-1'>大盘</opton>");
        $(data.data).each(function (i, e) {
            $(communityID).append("<option value='" + e.estateID + "'>" +e.estateName + "</option>");
        });
        if(value!=null){
            $(communityID).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}