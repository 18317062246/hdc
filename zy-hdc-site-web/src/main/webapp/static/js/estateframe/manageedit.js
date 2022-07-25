
$(function () {
    verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    bindPropertyUsage($(".propertyUsage"));
    bindFloorHeightType("floorHeightType");
    bindDate("#completeYear");
    locationSelect.selectNameInfoInit()
    var estateID = getQueryString("estateID");
    var bigestateID = getQueryString("bigestateID");
    bindRoomNoRule("roomNoRule");
    if (estateID != null) {
        queryEstateFrameDetail(estateID, function (data) {
            render(data);
        });
    }
    else {
        locationSelect.bindCity(false);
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

    locationSelect.render(data.result)


    var bigestateID = getQueryString("bigestateID");
    if(data.result.parentEstateID!=null){
        bigestateID=data.result.parentEstateID;
    }
    bindEstate2($("#estateSumo2"),true,[{"estateID":bigestateID,"estateName":data.result.communityName}]);
    //bindCommunity(bigestateID);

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

