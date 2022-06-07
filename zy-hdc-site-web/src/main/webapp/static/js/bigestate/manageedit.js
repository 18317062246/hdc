var tempCityID = "";
var tempDistrictID = "";
var tempWebDistrictID = "";
$(function () {
    bindPropertyUsage($(".propertyUsage"));
    bindDate("#completeYear");

    var estateID = getQueryString("estateID");
    if (estateID != null) {
        queryCommunityDetail(estateID, function (data) {
            renderCommunityDetail(data);
        });
    } else {
        bindCity(false,null,$("select[name='cityID']")[0]);
    }

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(manageEdit)", function (data) {
            data.field["propertyUsages"] = getSumoSelectValues($(".propertyUsage"));
            data.field["estateID"] = estateID;
            data.field["isBigEstate"]=true;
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
            bindGscope(true, isCheck?$("#districtID").val():"", null,$("select[name='gscopeID']")[0]);
            bindBusinessZone(true, isCheck?$("#webDistrictID").val():"", null,$("select[name='zoneID']")[0]);
        });

        form.on("select(districtID)", function (data) {
            bindGscope(true, data.value, null,$("select[name='gscopeID']")[0]);
        });

        form.on("select(webDistrictID)", function (data) {
            bindBusinessZone(true, data.value, null,$("select[name='zoneID']")[0]);
        });
    });
})

var clearSelect = function (obj) {
    var cityID = $("select[name='cityID']")[0];
    var districtID = $("select[name='districtID']")[0];
    var webDistrictID = $("select[name='webDistrictID']")[0];
    var zoneID = $("select[name='zoneID']")[0];
    var gscopeID = $("select[name='gscopeID']")[0];


    if (obj == "cityID") {
        districtID.value = "";
        webDistrictID.value = "";
        zoneID.value = "";
        gscopeID.value = "";
        $("#districtID option:gt(0)").remove();
        $("#webDistrictID option:gt(0)").remove();
        $("#zoneID option:gt(0)").remove();
        $("#gscopeID option:gt(0)").remove();
        tempCityID = "";
        tempDistrictID = "";
    }
    if (obj == "districtID") {
        gscopeID.value = "";
        $("#gscopeID option:gt(0)").remove();
        tempDistrictID = "";
    }
    if (obj == "webDistrictID") {
        zoneID.value = "";
        $("#zoneID option:gt(0)").remove();
        tempWebDistrictID = "";
    }

    layui.use('form', function () {
        var form = layui.form;
        form.render("select");
    });
}

var renderCommunityDetail = function (data) {
    $("#estateName").val(data.result.estateName);
    $("#estateAlias").val(data.result.estateAlias);
    $("#completeYear").val(data.result.completeYear);
    $("#detailAddress").val(data.result.detailAddress);
    $("#landNumber").val(data.result.landNumber);
    bindCity(false, data.result.cityID,$("select[name='cityID']")[0]);
    bindDistrict(false,data.result.cityID, data.result.districtID,$("select[name='districtID']")[0]);
    bindWebDistrict(false,data.result.cityID, data.result.webDistrictID,$("select[name='webDistrictID']")[0]);
    bindBusinessZone(false,data.result.webDistrictID, data.result.zoneID,$("select[name='zoneID']")[0])
    bindGscope(false,data.result.districtID, data.result.gscopeID,$("select[name='gscopeID']")[0]);
    bindPropertyUsageValue($(".propertyUsage"),data);
}



var queryCommunityDetail = function (estateID, callback) {
    ajaxDataResult($, "/estateframe/detail", {"estateId": estateID}, function (data) {
        callback(data);
    })
}

