
var tempCityID="-1";
var tempDistrictID="-1";
$(function () {
    var estateID = getQueryString("estateID");
    if (estateID != null) {
        queryCommunityDetail(estateID, function (data) {
            renderCommunityDetail(data);
        });
    }
    else {
        bindCity();
    }

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(manageEdit)", function (data) {
            data.field["estateID"]=estateID;
            buttonConfirmAjax($("#manageEdit"), function (callback) {
                ajaxDataResult($, "/community/detail/edit", data.field, function (data) {
                    callback(data);
                })
            })

            return false;
        })

        form.on("select(cityID)", function (data) {
            if(tempCityID==data.value) {
                return;
            }
            else {
                tempCityID = data.value;
            }
            if(data.value=="-1"){
                clearSelect("cityID");
                return;
            }

            bindDistrict(data,null);
            bindWebDistrict(data,null);
        });

        form.on("select(districtID)", function (data) {
            if(tempDistrictID==data.value) {
                return;
            }
            else {
                tempDistrictID = data.value;
            }
            if(data.value=="-1"){
                clearSelect("districtID");
                return;
            }
            bindBusinessZone(data,null);
            bindGscope(data,null);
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

var renderCommunityDetail=function (data){
    $("#estateName").val(data.result.estateName);
    $("#estateAlias").val(data.result.estateAlias);

    $("#completeYear").val(data.result.completeYear);
    $("#detailAddress").val(data.result.detailAddress);
    $("#landNumber").val(data.result.landNumber);
    bindCity(data.result.cityID);
    bindDistrict($("#cityID"),data.result.districtID);
    bindWebDistrict($("#cityID"),data.result.webDistrictID);
    bindBusinessZone($("#districtID"),data.result.zoneID)
    bindGscope($("#districtID"),data.result.gscopeID);
}

var bindGscope=function(data,value){
    if(data.value=="-1"){
        return;
    }
    var request={ "pageIndex": 1, "pageSize": 100,"districtID": data.value};
    ajaxPagingResult($, "/dictionary/gscope/list", request, function (data) {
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
    var request={ "pageIndex": 1, "pageSize": 100,"districtID": data.value};
    ajaxPagingResult($, "/dictionary/businessZone/list", request, function (data) {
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
    var request={ "pageIndex": 1, "pageSize": 100,"cityID": data.value};
    ajaxPagingResult($, "/dictionary/district/list", request, function (data) {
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
}

var queryCommunityDetail=function (estateID,callback) {
    ajaxDataResult($,"/estateframe/detail", {"estateId":estateID},function (data) {
        callback(data);
    })
}

