var tempCityID = "";
var tempDistrictID = "";
var tempWebDistrictID = "";
var tempShopDistrictID="";
var tempOfficeDistrictID="";

$(function () {
    verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    bindPropertyUsage($(".propertyUsage"));
    bindFloorHeightType("floorHeightType");
    bindDate("#completeYear");
    var estateID = getQueryString("estateID");
    var bigestateID = getQueryString("bigestateID");
    bindRoomNoRule("roomNoRule");
    if (estateID != null) {
        queryEstateFrameDetail(estateID, function (data) {
            render(data);
        });
    }
    else {
        bindCity(false,null,$("select[name='cityID']")[0]);
        //bindCommunity(bigestateID);
        if(bigestateID!=null){
            queryCommunityDetail(bigestateID, function (data) {
                bindEstate2($("#estateSumo2"),true,[{"estateID":bigestateID,"estateName":data.result.estateName}]);
                renderCommunityDetail(data);
            });
        }
        else{
            bindEstate2($("#estateSumo2"),true,null);
        }
    }

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(manageEdit)", function (data) {
            //data.field["propertyUsages"] = getSumoSelectValues($(".propertyUsage"));
            data.field["propertyUsages"] = $(".propertyUsage").val();
            data.field["estateID"]=estateID;
            data.field["isBigEstate"]=false;

            var values = $('#estateSumo2').val();
            if(values!=null){
                data.field["parentEstateID"]=parseInt(values);
            }

            if(!checkMultipleSelectRequired($(".propertyUsage"))){
                return false;
            }

            console.log(parseInt(values),"11111");

            var estateAlias=""
            $(".estateAlias").each(function (index,item) {
                estateAlias+=$(item).val()+','
            })
            if(estateAlias!==""){
                estateAlias=estateAlias.substring(0,estateAlias.length-1)
            }
            data.field["estateAlias"]=estateAlias;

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
            bindShopDistrict(isCheck, data.value, null,$("select[name='shopDistrictID']")[0]);
            bindOfficeDistrict(isCheck, data.value, null,$("select[name='officeDistrictID']")[0]);

            bindGscope(true, isCheck?$("#districtID").val():"", null,$("select[name='gscopeID']")[0]);
            bindBusinessZone(true, isCheck?$("#webDistrictID").val():"", null,$("select[name='zoneID']")[0]);
            bindShopZone(true, isCheck?$("#shopDistrictID").val():"", null,$("select[name='shopZoneID']")[0]);
            bindOfficeZone(true, isCheck?$("#officeDistrictID").val():"", null,$("select[name='officeZoneID']")[0]);
        });

        form.on("select(districtID)", function (data) {
            bindGscope(true, data.value, null,$("select[name='gscopeID']")[0]);
        });

        form.on("select(webDistrictID)", function (data) {
            bindBusinessZone(true, data.value, null,$("select[name='zoneID']")[0]);
        });

        form.on("select(shopDistrictID)", function (data) {
            bindShopZone(true, data.value, null,$("select[name='shopZoneID']")[0]);
        });

        form.on("select(officeDistrictID)", function (data) {
            bindOfficeZone(true, data.value, null,$("select[name='officeZoneID']")[0]);
        });
    });
})

var plusEstateAlias=function () {
    $(".estateAliasHtml").after($("#estateAliasTmpl").tmpl());
}

var reduceEstateAlias=function (e) {
    console.log(e)
    $(e).parent().remove();
}

var renderCommunityDetail = function (data) {
    $("#estateName").val(data.result.estateName);

    var estateAliaslist= data.result.estateAlias.split(',');
    $(estateAliaslist).each(function (index,item) {
        if (index > 0) {
            plusEstateAlias();
        }
    })
    $(".estateAlias").each(function (index,item) {
        $(item).val(estateAliaslist[index])
    })

    //$("#estateAlias").val(data.result.estateAlias);
    $("#detailAddress").val(data.result.detailAddress);
    $("#landNumber").val(data.result.landNumber);
    bindCity(false, data.result.cityID,$("select[name='cityID']")[0]);
    bindDistrict(false,data.result.cityID, data.result.districtID,$("select[name='districtID']")[0]);
    bindWebDistrict(false,data.result.cityID, data.result.webDistrictID,$("select[name='webDistrictID']")[0]);
    bindBusinessZone(false,data.result.webDistrictID, data.result.zoneID,$("select[name='zoneID']")[0])
    bindGscope(false,data.result.districtID, data.result.gscopeID,$("select[name='gscopeID']")[0]);
    bindPropertyUsageValue($(".propertyUsage"),data);
}

var render=function (data){
    $(document).attr("title",data.result.estateName+$(document).attr("title"));


    var estateAliaslist= data.result.estateAlias.split(',');
    $(estateAliaslist).each(function (index,item) {
        if (index > 0) {
            plusEstateAlias();
        }
    })
    $(".estateAlias").each(function (index,item) {
        $(item).val(estateAliaslist[index])
    })
    //$("#estateAlias").val(data.result.estateAlias);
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
    $("#detailAddress").val(data.result.detailAddress);
    $("#completeYear").val(data.result.completeYear);

    bindCity(false, data.result.cityID,$("select[name='cityID']")[0]);
    bindDistrict(false,data.result.cityID, data.result.districtID,$("select[name='districtID']")[0]);
    bindWebDistrict(false,data.result.cityID, data.result.webDistrictID,$("select[name='webDistrictID']")[0]);
    bindBusinessZone(false,data.result.webDistrictID, data.result.zoneID,$("select[name='zoneID']")[0])
    bindGscope(false,data.result.districtID, data.result.gscopeID,$("select[name='gscopeID']")[0]);
    var bigestateID = getQueryString("bigestateID");
    if(data.result.parentEstateID!=null){
        bigestateID=data.result.parentEstateID;
    }
    bindEstate2($("#estateSumo2"),true,[{"estateID":bigestateID,"estateName":data.result.communityName}]);
    //bindCommunity(bigestateID);

    bindShopDistrict(false,data.result.cityID, data.result.shopDistrictID,$("select[name='shopDistrictID']")[0]);
    bindOfficeDistrict(false,data.result.cityID, data.result.officeDistrictID, $("select[name='officeDistrictID']")[0]);
    bindShopZone(false,data.result.shopDistrictID, data.result.shopZoneID, $("select[name='shopZoneID']")[0]);
    bindOfficeZone(false, data.result.officeDistrictID, data.result.officeZoneID, $("select[name='officeZoneID']")[0]);

    $('#cbx1').prop("checked", data.result.cbx1);
    $('#cbx2').prop("checked", data.result.cbx2);
    $('#cbx3').prop("checked", data.result.cbx3);
    $('#cbx4').prop("checked", data.result.cbx4);
    $('#cbx5').prop("checked", data.result.cbx5);
    $('#cbx6').prop("checked", data.result.cbx6);

    bindFloorHeightType("floorHeightType",data.result.floorHeightType);
    bindPropertyUsageValue($(".propertyUsage"),data);
    layui.use('form', function () {
        var form = layui.form;
        form.render("checkbox");
    });
}




var bindCommunity=function(value){
    return;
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
        var parentEstateID =$("select[name='parentEstateID']")[0];
        $(parentEstateID).html("<option value='-1'>大盘</opton>");
        $(data.data).each(function (i, e) {
            $(parentEstateID).append("<option value='" + e.estateID + "'>" +e.estateName + "</option>");
        });
        if(value!=null){
            $(parentEstateID).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}