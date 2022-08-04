
$(function () {
    var isFirstChange=true;
    verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    bindPropertyUsage($(".propertyUsage"));
    bindFloorHeightType("floorHeightType");
    bindDate("#completeYear");
    locationSelect.infoInit()
    var estateID = getQueryString("estateID");
    var bigestateID = getQueryString("bigestateID");
    bindRoomNoRule("roomNoRule");
    if (estateID != null) {
        queryEstateFrameDetail(estateID, function (dataEstateFrameDetail) {
            queryCommunityDetail(dataEstateFrameDetail.result.parentEstateID, function (dataCommunityDetail) {
                render(dataEstateFrameDetail,dataCommunityDetail);
            })
        });
    }
    else {
        locationSelect.bindCity(false);
        //bindCommunity(bigestateID);
        if(bigestateID!=null){
            queryCommunityDetail(bigestateID, function (data) {
                bindEstate2($("#estateSumo2"),true,[{"estateID":bigestateID,"estateName":data.result.estateName}]);
                bindBigEstateAddress($("#detailAddress"),data.result.detailAddress);
                renderCommunityDetail(data);
            });
        }
        else{
            bindEstate2($("#estateSumo2"),true,null);
            bindBigEstateAddress($("#detailAddress"));
        }
    }

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(manageEdit)", function (data) {
            var values = $('#detailAddress').val();
            if(!values){
                layer.msg('详细地址不能为空',{icon: 5})
                return false;
            }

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
                ajaxDataResult($, "/estateframe/detail/edit", data.field, function (data) {
                    callback(data);
                })
            })
            return false;
        })

        locationSelect.listen()
    });

    $("#estateSumo2").on("change", function(e) {
        if(isFirstChange===true){
            isFirstChange=false;
        }
        else {

            var values = $('#estateSumo2').val();
            queryEstateFrameDetail(values, function (data){
                bindBigEstateAddress($("#detailAddress"),data.result.detailAddress);
            })
        }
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

    locationSelect.render(data.result)

    bindPropertyUsageValue($(".propertyUsage"),data);
}

var render=function (dataEstateFrameDetail,dataCommunityDetail){
    $(document).attr("title",dataEstateFrameDetail.result.estateName+$(document).attr("title"));


    var estateAliaslist= dataEstateFrameDetail.result.estateAlias.split(',');
    $(estateAliaslist).each(function (index,item) {
        if (index > 0) {
            plusEstateAlias();
        }
    })
    $(".estateAlias").each(function (index,item) {
        $(item).val(estateAliaslist[index])
    })
    //$("#estateAlias").val(dataEstateFrameDetail.result.estateAlias);
    $("#webEstateName").val(dataEstateFrameDetail.result.webEstateName);
    $("#estateName").val(dataEstateFrameDetail.result.estateName);
    $("#propertyUsage").val(dataEstateFrameDetail.result.propertyUsage);
    $("#certName").val(dataEstateFrameDetail.result.certName);
    $("#communityName").val(dataEstateFrameDetail.result.communityName);

    $("#landNumber").val(dataEstateFrameDetail.result.landNumber);
    $("#avgPrice").val(dataEstateFrameDetail.result.avgPrice);
    $("#roomNoRule").val(dataEstateFrameDetail.result.roomNoRule);
    $("#estateExpert").val(dataEstateFrameDetail.result.estateExpert);
    $("#sinaName").val(dataEstateFrameDetail.result.sinaName);
    $("#sofangName").val(dataEstateFrameDetail.result.sofangName);
    $("#anjukeName").val(dataEstateFrameDetail.result.anjukeName);

    $("#completeYear").val(dataEstateFrameDetail.result.completeYear);

    locationSelect.render(dataEstateFrameDetail.result)


    var bigestateID = getQueryString("bigestateID");
    if(dataEstateFrameDetail.result.parentEstateID!=null){
        bigestateID=dataEstateFrameDetail.result.parentEstateID;
    }
    bindEstate2($("#estateSumo2"),true,[{"estateID":bigestateID,"estateName":dataEstateFrameDetail.result.communityName}]);
    //bindCommunity(bigestateID);

    bindBigEstateAddress($("#detailAddress"),dataCommunityDetail.result.detailAddress,dataEstateFrameDetail.result.detailAddress);
    //$("#detailAddress").val(dataEstateFrameDetail.result.detailAddress);

    $('#cbx1').prop("checked", dataEstateFrameDetail.result.cbx1);
    $('#cbx2').prop("checked", dataEstateFrameDetail.result.cbx2);
    $('#cbx3').prop("checked", dataEstateFrameDetail.result.cbx3);
    $('#cbx4').prop("checked", dataEstateFrameDetail.result.cbx4);
    $('#cbx5').prop("checked", dataEstateFrameDetail.result.cbx5);
    $('#cbx6').prop("checked", dataEstateFrameDetail.result.cbx6);

    bindFloorHeightType("floorHeightType",dataEstateFrameDetail.result.floorHeightType);
    bindPropertyUsageValue($(".propertyUsage"),dataEstateFrameDetail);
    layui.use('form', function () {
        var form = layui.form;
        form.render("checkbox");
    });
}

