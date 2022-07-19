var tempCityID = "";
var tempDistrictID = "";
var tempWebDistrictID = "";
var tempShopDistrictID="";
var tempOfficeDistrictID="";



$(function () {
    verifyPagePermission("nav.hdc.estate-big.manager","无大盘权限");
    bindPropertyUsage($(".propertyUsage"));
    bindDate("#completeYear");

    var estateID = getQueryString("estateID");
    if (estateID != null) {
        queryCommunityDetail(estateID, function (data) {
            renderCommunityDetail(data);
        });
    } else {
        bindCity(false,null,$("select[name='cityID']")[0]);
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
    bindCity(false, data.result.cityID,$("select[name='cityID']")[0]);
    bindDistrict(false,data.result.cityID, data.result.districtID,$("select[name='districtID']")[0]);
    bindWebDistrict(false,data.result.cityID, data.result.webDistrictID,$("select[name='webDistrictID']")[0]);
    bindBusinessZone(false,data.result.webDistrictID, data.result.zoneID,$("select[name='zoneID']")[0])
    bindGscope(false,data.result.districtID, data.result.gscopeID,$("select[name='gscopeID']")[0]);
    bindPropertyUsageValue($(".propertyUsage"),data);

    bindShopDistrict(false,data.result.cityID, data.result.shopDistrictID,$("select[name='shopDistrictID']")[0]);
    bindOfficeDistrict(false,data.result.cityID, data.result.officeDistrictID, $("select[name='officeDistrictID']")[0]);
    bindShopZone(false,data.result.shopDistrictID, data.result.shopZoneID, $("select[name='shopZoneID']")[0]);
    bindOfficeZone(false, data.result.officeDistrictID, data.result.officeZoneID, $("select[name='officeZoneID']")[0]);

    //bindEstate($(".estateSumo"),false, data.result.subEstateIds,100);
    bindEstate2($(".estateSumo2"),false,data.result.subEstateInfo,100,1);

}





