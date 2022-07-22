
$(function () {
    verifyPagePermission("nav.hdc.estate-big.manager","无大盘权限");
    bindPropertyUsage($(".propertyUsage"));
    bindDate("#completeYear");
    locationSelect.selectNameInfoInit()
    var estateID = getQueryString("estateID");
    if (estateID != null) {
        queryCommunityDetail(estateID, function (data) {
            renderCommunityDetail(data);
        });
    } else {

        locationSelect.bindCity(false);
        //bindEstate($(".estateSumo"),false,null,100);
        bindEstate2($(".estateSumo2"),false,null,100,1);
    }


    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(manageEdit)", function (data) {
            if(!estateID){
                if(!verifySubmitPermission("hdc.estate-big.manager.add","无添加权限")){
                    return false;
                }
            }
            else {
                if(!verifySubmitPermission("hdc.estate-big.manager.edit","无编辑权限")){
                    return false;
                }
            }

            //data.field["propertyUsages"] = getSumoSelectValues($(".propertyUsage"));
            data.field["propertyUsages"] = $(".propertyUsage").val();
            data.field["estateID"] = estateID;
            data.field["isBigEstate"]=true;
            console.log(data.field);

            if(!checkMultipleSelectRequired($(".propertyUsage"))){
                return false;
            }

/*            if($('.estateSumo').val()!=null){
                data.field["subEstateIds"]= $('.estateSumo').val()
            }*/
            if($('.estateSumo2').val()!=null){
                data.field["subEstateIds"]= $('.estateSumo2').val()
            }


            var estateAlias=""
            $(".estateAlias").each(function (index,item) {
                estateAlias+=$(item).val()+','
            })
            if(estateAlias!==""){
                estateAlias=estateAlias.substring(0,estateAlias.length-1)
            }
            data.field["estateAlias"]=estateAlias;
            console.log("bbb",data.field)
            buttonConfirmAjax($("#manageEdit"), function (callback) {
                ajaxDataResult($, "/bigestate/detail/edit", data.field, function (data) {
                    callback(data);
                })
            })
            return false;
        })

        locationSelect.listen()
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
    $(document).attr("title",data.result.estateName+$(document).attr("title"));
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

    $("#completeYear").val(data.result.completeYear);
    $("#detailAddress").val(data.result.detailAddress);
    $("#landNumber").val(data.result.landNumber);
    locationSelect.bindCity(false, data.result.cityID);
    locationSelect.bindDistrict(false,data.result.cityID, data.result.districtID,$("select[name='districtID']")[0]);
    locationSelect.bindWebDistrict(false,data.result.cityID, data.result.webDistrictID,$("select[name='webDistrictID']")[0]);
    locationSelect.bindBusinessZone(false,data.result.webDistrictID, data.result.zoneID,$("select[name='zoneID']")[0])
    locationSelect.bindGscope(false,data.result.districtID, data.result.gscopeID,$("select[name='gscopeID']")[0]);
    bindPropertyUsageValue($(".propertyUsage"),data);

    locationSelect.bindShopDistrict(false,data.result.cityID, data.result.shopDistrictID,$("select[name='shopDistrictID']")[0]);
    locationSelect.bindOfficeDistrict(false,data.result.cityID, data.result.officeDistrictID, $("select[name='officeDistrictID']")[0]);
    locationSelect.bindShopZone(false,data.result.shopDistrictID, data.result.shopZoneID, $("select[name='shopZoneID']")[0]);
    locationSelect.bindOfficeZone(false, data.result.officeDistrictID, data.result.officeZoneID, $("select[name='officeZoneID']")[0]);

    //bindEstate($(".estateSumo"),false, data.result.subEstateIds,100);
    bindEstate2($(".estateSumo2"),false,data.result.subEstateInfo,100,1);

}





