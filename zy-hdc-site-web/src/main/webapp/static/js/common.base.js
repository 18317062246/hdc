/*
document.write(
    '<meta charset="utf-8" />' +
    '<meta name="viewport" content="width=device-width, initial-scale=1.0" />' +
    '<meta http-equiv="X-UA-Compatible" content="IE=edge" />' +
    '<link href="/static/lib/jqueryUI/jquery-ui.min.css" rel="stylesheet" />' +
    '<link href="/static/js/swfUpload/webuploader.css" rel="stylesheet" />' +
    '<link href="/static/css/centanet.css" rel="stylesheet" />' +
    '<script src="/static/lib/jquery.min.js"></script>' +
    '<script src="/static/lib/jqueryUI/jquery-ui.min.js"></script>' +
    '<script src="/static/lib/jquery.tmpl.min.js"></script>' +
    '<script src="/static/lib/json2.js"></script>' +
    '<script src="/static/js/estate.base.js"></script>' +
    '<script src="/static/js/swfUpload/webuploader.min.js"></script>' +
    '<script src="/static/js/common.js"></script>' +
    '<script src="/static/js/head.js"></script>' +
    '<link rel="stylesheet" type="text/css" href="https://unpkg.com/layui@2.6.8/dist/css/layui.css" />' +
    '<script type="text/javascript" src="https://unpkg.com/layui@2.6.8/dist/layui.js"></script>');*/

var cityIDStr="cityID",districtIDStr="districtID",webDistrictIDStr="webDistrictID",zoneIDStr="zoneID",gscopeIDStr="gscopeID";
var shopDistrictIDStr="shopDistrictID" ,shopZoneIDStr="shopZoneID";
var officeDistrictIDStr="officeDistrictID" ,officeZoneIDStr="officeZoneID";

var listPageInit=function () {
    cityIDStr="selectCity"
    districtIDStr="selectDistrict"
    webDistrictIDStr="selectWebDistrict"
    zoneIDStr="selectZone"
    gscopeIDStr="selectGscope";
    shopDistrictIDStr="selectShopDistrict"
    shopZoneIDStr="selectShopZone";
    officeDistrictIDStr="selectOfficeDistrict"
    officeZoneIDStr="selectOfficeZone";
}

var jumpcheck = function (first, data,querycallback,rendercallback) {
    console.log("数量对比 " + (tempTotalCount - data.totalCount));
    if ((tempTotalCount - data.totalCount) == 0) {
        console.log("数量无变化 " + tempTotalCount + " " + data.totalCount);
    } else {
        if (first != true) {//删除数量变化，可能导致页数有问题
            console.log("数量有变化 " + tempTotalCount + " " + data.totalCount);
            querycallback(null, null, rendercallback);
        } else {
            if(deleteflag==true){
                deleteflag=false;
                console.log("数量有变化但第一次 是删除" + tempTotalCount + " " + data.totalCount);
                querycallback(null, null, rendercallback);
            }
            else{
                console.log("数量有变化但第一次 不是删除" + tempTotalCount + " " + data.totalCount);
            }

        }
        tempTotalCount = data.totalCount;
    }
}


var importExcel=function (obj, convert, callback) {
    var files = obj.pushFile()
    var fileArr = Object.values(files)// 注意这里的数据需要是数组，所以需要转换一下
    // 用完就清理掉，避免多次选中相同文件时出现问题
    for (var index in files) {
        if (files.hasOwnProperty(index)) {
            delete files[index]
        }
    }
    try {
        LAY_EXCEL.importExcel(fileArr, {
            // 可以在读取数据的同时梳理数据
            fields: convert
        }, function (data, book) {
            // data: {1: {sheet1: [{id: 1, name: 2}, {...}]}}// 工作表的数据对象
            // book: {1: {Sheets: {}, Props: {}, ....}} // 工作表的整个原生对象，https://github.com/SheetJS/js-xlsx#workbook-object
            // 也可以全部读取出来再进行数据梳理
            /*        data = excel.filterImportData(data, {
                      'id': 'A'
                      , 'username': 'B'
                      , 'experience': 'C'
                      , 'sex': 'D'
                      , 'score': 'E'
                      , 'city': 'F'
                      , 'classify': 'G'
                      , 'wealth': 'H'
                      , 'sign': 'I'
                    })*/
            // 如果不需要展示直接上传，可以再次 $.ajax() 将JSON数据通过 JSON.stringify() 处理后传递到后端即可
            /**
             * 2019-06-21 JeffreyWang 应群友需求，加一个单元格合并还原转换
             * 思路：
             * 1. 渲染时为每个cell加上唯一的ID，demo里边采用 table-export-文件索引-sheet名称-行索引-列索引
             * 2. 根据 book[文件索引].Sheets[sheet名称]['!merge'] 参数，取左上角元素设置 colspan 以及 rowspan，并删除其他元素
             */
            console.log(JSON.stringify(data[0]['Sheet1']))
            callback(data[0]['Sheet1'])

        })
    } catch (e) {
        layer.msg('失败', { icon: 2 });
    }
}

var bindGscope = function (isCheck,districtID, value,gscopeObj) {
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempDistrictID == districtID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempDistrictID = districtID;
        }
        if (districtID == "") {
            clearSelect("districtID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }

    if (districtID==null|| districtID == "") {
        return;
    }
    var request = {"pageIndex": 1, "pageSize": 100, "districtID": districtID};
    ajaxPagingResult($, "/dictionary/gscope/list", request, function (data) {
        $(gscopeObj).html("<option value=''>板块</opton>");
        $(data.data).each(function (i, e) {
            $(gscopeObj).append("<option value='" + e.gscopeID + "'>" + e.gscopeName + "</option>");
        });
        if (value != null) {
            $(gscopeObj).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindBusinessZone = function (isCheck, webDistrictID, value,zoneObj) {
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempWebDistrictID == webDistrictID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempWebDistrictID = webDistrictID;
        }
        if (webDistrictID == "") {
            clearSelect("webDistrictID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (webDistrictID==null|| webDistrictID == "") {
        return returnIsCheck;
    }
    var request = {"pageIndex": 1, "pageSize": 100, "businessDistrictID": webDistrictID};
    ajaxPagingResult($, "/dictionary/businessZone/list", request, function (data) {
        $(zoneObj).html("<option value=''>住宅片区</opton>");
        $(data.data).each(function (i, e) {
            $(zoneObj).append("<option value='" + e.zoneID + "'>" + e.zoneName + "</option>");
        });
        if (value != null) {
            $(zoneObj).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}

var bindDistrict = function (isCheck, cityID, value,districtObj) {
    console.log(1)
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempCityID == cityID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempCityID = cityID;
        }
        if (cityID == "") {
            clearSelect("cityID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (cityID==null|| cityID == "") {
        return returnIsCheck;
    }
    var request = {"pageIndex": 1, "pageSize": 100, "cityID": cityID};
    ajaxPagingResult($, "/dictionary/district/list", request, function (data) {
        $(districtObj).html("<option value=''>行政区</opton>");
        $(data.data).each(function (i, e) {
            $(districtObj).append("<option value='" + e.districtID + "'>" + e.districtName + "</option>");
        });
        if (value != null) {
            $(districtObj).val(value);
            tempDistrictID = value;
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}



var bindShopDistrict = function (isCheck, cityID, value,shopDistrictObj) {
    console.log(1)
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempCityID == cityID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempCityID = cityID;
        }
        if (cityID == "") {
            clearSelect("cityID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (cityID==null|| cityID == "") {
        return returnIsCheck;
    }
    var request = {"pageIndex": 1, "pageSize": 100, "cityID": parseInt(cityID)};
    ajaxPagingResult($, "/dictionarymanage/shopDistrict/searchShopDistrict", request, function (data) {
        $(shopDistrictObj).html("<option value=''>工商铺战区</opton>");
        $(data.result.list).each(function (i, e) {
            $(shopDistrictObj).append("<option value='" + e.shopDistrictID + "'>" + e.shopDistrictName + "</option>");
        });
        if (value != null) {
            $(shopDistrictObj).val(value);
            tempShopDistrictID = value;
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}

var bindOfficeDistrict = function (isCheck, cityID, value,officeDistrictObj) {
    console.log(1)
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempCityID == cityID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempCityID = cityID;
        }
        if (cityID == "") {
            clearSelect("cityID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (cityID==null|| cityID == "") {
        return returnIsCheck;
    }
    var request = {"cityID":parseInt(cityID)};
    ajaxPagingResult($, "/dictionarymanage/officeDistrict/getAllOfficeDistrict", request, function (data) {
        $(officeDistrictObj).html("<option value=''>写字楼战区</opton>");
        $(data.result).each(function (i, e) {
            $(officeDistrictObj).append("<option value='" + e.officeDistrictID + "'>" + e.officeDistrictName + "</option>");
        });
        if (value != null) {
            $(officeDistrictObj).val(value);
            tempShopDistrictID = value;
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}


var bindShopZone = function (isCheck, shopDistrictID, value,shopZoneObj) {
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempShopDistrictID == shopDistrictID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempShopDistrictID = shopDistrictID;
        }
        if (shopDistrictID == "") {
            clearSelect("shopDistrictID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (shopDistrictID==null|| shopDistrictID == "") {
        return returnIsCheck;
    }
    var request = {"shopDistrictID":parseInt(shopDistrictID) };
    ajaxPagingResult($, "/dictionarymanage/shopZone/searchShopZone", request, function (data) {
        $(shopZoneObj).html("<option value=''>工商铺片区</opton>");
        $(data.result).each(function (i, e) {
            $(shopZoneObj).append("<option value='" + e.shopZoneID + "'>" + e.shopZoneName + "</option>");
        });
        if (value != null) {
            $(shopZoneObj).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}

var bindOfficeZone = function (isCheck, officeDistrictID, value,officeZoneObj) {
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempOfficeDistrictID == officeDistrictID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempOfficeDistrictID = officeDistrictID;
        }
        if (officeDistrictID == "") {
            clearSelect("officeDistrictID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (officeDistrictID==null|| officeDistrictID == "") {
        return returnIsCheck;
    }
    var request = {"officeDistrictID":parseInt(officeDistrictID) };
    ajaxPagingResult($, "/dictionarymanage/officeZone/searchOfficeZone", request, function (data) {
        $(officeZoneObj).html("<option value=''>写字楼片区</opton>");
        $(data.result).each(function (i, e) {
            $(officeZoneObj).append("<option value='" + e.officeZoneID + "'>" + e.officeZoneName + "</option>");
        });
        if (value != null) {
            $(officeZoneObj).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}

var bindWebDistrict = function (isCheck,cityID, value,webDistrictObj) {
    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempCityID == cityID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempCityID = cityID;
        }
        if (cityID == "") {
            clearSelect("cityID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }

    if (cityID==null|| cityID == "-1") {
        return returnIsCheck;
    }
    ajaxPagingResult($, "/dictionary/webDistrict/list", {"pageIndex": 1, "pageSize": 100,"cityID": cityID}, function (data) {
        $(webDistrictObj).html("<option value=''>住宅战区</opton>");
        $(data.data).each(function (i, e) {
            $(webDistrictObj).append("<option value='" + e.districtID + "'>" + e.districtName + "</option>");
        });
        if (value != null) {
            $(webDistrictObj).val(value);
            tempWebDistrictID = value;
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}

var bindCity = function (isCheck,value,cityObj,isChange) {
    ajaxPagingResult($, "/dictionary/city/list", null, function (data) {
        $(cityObj).html("<option value=''>城市</opton>");
        $(data.data).each(function (i, e) {
            $(cityObj).append("<option value='" + e.cityID + "'>" + e.cityName + "</option>");
        });
        if (value != null) {
            if(isChange==null){
                $(cityObj).val(value);
                tempCityID = value;
            }
            //$(cityObj).val(value).change();

        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
/*            $('select[name="modules"]').next().find('.layui-select-title input').click();
            $('select[name="modules"]').next().find('.layui-anim').children('dd[lay-value="20"]').click();*/
            if(isChange!=null){
                var select = 'dd[lay-value="' + value + '"]';
                $(cityObj).siblings("div.layui-form-select").find(select).click();//触发
            }
        });
    })
    return isCheck;
}

var bindSelectDirection=function (name,value) {
    var request={enumName: "Direction"};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var selectDirection =$("select[name='"+name+"']")[0];
        console.log("select[name='"+name+"']")
        $(selectDirection).html("<option value=''>朝向</opton>");
        $(data.data).each(function (i, e) {
            $(selectDirection).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        if (value != null) {
            $(selectDirection).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindSelectBuildingNoSuffix=function (name,value) {
    var request={enumName: "BuildingNoSuffix"};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var selectDirection =$("select[name='"+name+"']")[0];
        console.log("select[name='"+name+"']")
        $(selectDirection).html("<option value=''>后缀</opton>");
        $(data.data).each(function (i, e) {
            $(selectDirection).append("<option value='" + e.enumItemName + "'>" +e.enumItemName + "</option>");
        });
        if (value != null) {
            $(selectDirection).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindFloorHeightType=function (name,value) {
    var request={enumName: "FloorHeightType"};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var select =$("select[name='"+name+"']")[0];
        console.log("select[name='"+name+"']")
        $(select).html("<option value=''>物业类型</opton>");
        $(data.data).each(function (i, e) {
            $(select).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        if (value != null) {
            $(select).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindSelectPropertyUsage=function (name) {
    var request={enumName: "PropertyUsage", isShow: true};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var selectPropertyUsage =$("select[name='"+name+"']")[0];
        $(selectPropertyUsage).html("<option value=''>物业类型</opton>");
        $(data.data).each(function (i, e) {

            $(selectPropertyUsage).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    },false)
}

var bindSelectEstateBusinessType=function (estateBusinessTypeName) {
    var request={enumName: "EstateBusinessType", isShow: true};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var selectEstateBusinessType =$("select[name='"+estateBusinessTypeName+"']")[0];
        console.log("select[name='"+estateBusinessTypeName+"']")
        $(selectEstateBusinessType).html("<option value=''>划盘用途</opton>");
        $(data.data).each(function (i, e) {
            $(selectEstateBusinessType).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    },false)
}

var bindRoomNoRule=function (roomNoRuleName) {
    var request={enumName: "RoomNoRule"};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var roomNoRule =$("select[name='"+roomNoRuleName+"']")[0];

        $(roomNoRule).html("<option value=''>房号规则</opton>");
        $(data.data).each(function (i, e) {
            $(roomNoRule).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    },false)
}

var clearSelect = function (obj) {
    var cityID = $("select[name='"+cityIDStr+"']")[0];
    var districtID = $("select[name='"+districtIDStr+"']")[0];
    var webDistrictID = $("select[name='"+webDistrictIDStr+"']")[0];
    var zoneID = $("select[name='"+zoneIDStr+"']")[0];
    var gscopeID = $("select[name='"+gscopeIDStr+"']")[0];
    var shopDistrictID=$("select[name='"+shopDistrictIDStr+"']")[0];
    var shopZoneID=$("select[name='"+shopZoneIDStr+"']")[0];
    var officeDistrictID=$("select[name='"+officeDistrictIDStr+"']")[0];
    var officeZoneID=$("select[name='"+officeZoneIDStr+"']")[0];

    if (obj == "cityID"||obj=="reset") {
        cityID.value="";
        districtID.value = "";
        webDistrictID.value = "";
        zoneID.value = "";
        gscopeID.value = "";
        shopDistrictID.value="";
        officeDistrictID.value="";
        shopZoneID.value = "";
        officeZoneID.value="";
        $("#"+districtIDStr+" option:gt(0)").remove();
        $("#"+webDistrictIDStr+" option:gt(0)").remove();
        $("#"+zoneIDStr+" option:gt(0)").remove();
        $("#"+gscopeIDStr+" option:gt(0)").remove();
        $("#"+shopDistrictIDStr+" option:gt(0)").remove();
        $("#"+shopZoneIDStr+" option:gt(0)").remove();
        $("#"+officeDistrictIDStr+" option:gt(0)").remove();
        $("#"+officeZoneIDStr+" option:gt(0)").remove();
        tempCityID = "";
        tempDistrictID = "";
        tempWebDistrictID="";
        tempShopDistrictID="";
        tempOfficeDistrictID="";
    }
    if (obj == "districtID") {
        gscopeID.value = "";
        $("#"+gscopeIDStr+" option:gt(0)").remove();
        tempDistrictID = "";
    }
    if (obj == "webDistrictID") {
        zoneID.value = "";
        $("#"+zoneIDStr+" option:gt(0)").remove();
        tempWebDistrictID = "";
    }
    if(obj=="shopDistrictID"){
        shopZoneID.value = "";
        $("#"+shopZoneIDStr+" option:gt(0)").remove();
        tempShopDistrictID = "";
    }
    if(obj="officeDistrictID"){
        officeZoneID.value = "";
        $("#"+officeZoneIDStr+" option:gt(0)").remove();
        tempOfficeDistrictID = "";
    }

/*    if(obj=="reset"){
        cityID.value="";
        districtID.value = "";
        shopDistrictID.value="";
        webDistrictID.value = "";
        zoneID.value = "";
        gscopeID.value = "";
        $("#"+districtIDStr+" option:gt(0)").remove();
        $("#"+webDistrictIDStr+" option:gt(0)").remove();
        $("#"+zoneIDStr+" option:gt(0)").remove();
        $("#"+gscopeIDStr+" option:gt(0)").remove();
        tempCityID = "";
        tempDistrictID = "";
        tempWebDistrictID="";
    }*/

    layui.use('form', function () {
        var form = layui.form;
        form.render("select");
    });
}

var getSumoSelectValues=function (obj){
    var lis=obj.next().find("li.selected");
    var arr=[];
    $.each(lis, function (i, e) {
        arr.push($(e).find("label").text())
    });
    return arr;
}

var bindPropertyUsage=function (obj) {
    var request = {enumName: "PropertyUsage", isShow: true};
    ajaxPagingResult($, "/dictionary/enumitem/list", request, function (data) {
        var propertyUsage = obj;
        $(data.data).each(function (i, e) {
            $(propertyUsage).append("<option value='" + e.enumItemID + "'>" + e.enumItemName + "</option>");
        });
        obj.SumoSelect({
            csvDispCount :  0
        });
    })
}

var bindEstate2=function(obj,isBigEstate,estates,max,type) {
    $(obj).select2({
        //laceholderOption: "first",
        placeholder: '请选择',
        allowClear: true,
        ajax: {
            async:true,
            url: '/bigestate/info/list',
            type: "POST",
            contentType: "application/json",
            data: function (params) {
                var query = {
                    "pageIndex": 1,
                    "pageSize": 20,
                    "isBigEstate": isBigEstate == null ? false : isBigEstate,
                    "estateName": params.term
                }
                return JSON.stringify(query);
            },
            processResults: function (data) {
                var list = [];
                console.log(data);
                $(data.data).each(function (i, e) {
                    var name = "";
                    if(type==1){
                        name =  e.estateName;
                    }
                    else{
                        name = e.businessDistrictName + " " + e.businessZoneName + " " + e.estateName;
                    }
                    list.push({"id": e.estateID, "text": name})
                });
                console.log(list);
                return {
                    results: list
                };
            }
        }
    });

    $(estates).each(function (index,item) {
        // create the option and append to Select2
        if(item.estateID!=null&&item.estateID!=0){
            console.log("123",item.estateID)
            var option = new Option(item.estateName, item.estateID, false, true);
            obj.append(option).trigger('change');
        }

        //obj.select2('val',item.estateID)
        //obj.val([item.estateID]).trigger('change');

    })

/*    // manually trigger the `select2:select` event
    studentSelect.trigger({
        type: 'select2:select',
        params: {
            data: data
        }
    });*/


}

var bindEstate=function(obj,isBigEstate,bigestateIDs,max){
    ajaxPagingResult($,"/bigestate/info/list",{
        "pageIndex": 1,
        "pageSize": 10000,
        "isBigEstate":isBigEstate==null?false:isBigEstate,
    },function (data) {
        $(data.data).each(function (i, e) {
            $(obj).append("<option value='" + e.estateID + "'>"+e.businessDistrictName+" " +e.businessZoneName+" "+ e.estateName + "</option>");
        });
        var sumo= obj.SumoSelect({
            max:max==null?1:max,
            search:true,
            csvDispCount :  5
        });
        if(bigestateIDs!=null){
            console.log("aaa"+bigestateIDs)
            $(bigestateIDs).each(function (index,item) {
                $(obj)[0].sumo.selectItem(item.toString());
            })
            $(obj)[0].sumo.reload()
        }
    })
}

var initBuildingSumo=function (obj) {
    $(obj).empty();
    obj.SumoSelect({
        max:1,
        search:true,
        csvDispCount :  5
    });
}
var clearBuildingSumo=function (obj) {
    $(obj).empty();
    var buildingSumoObj = $(obj)[0].sumo
    console.log("111",buildingSumoObj)
    buildingSumoObj.reload()
}
var bindBuildingSumo=function(obj,estateID){
    ajaxPagingResult($,"/estateframe/building/info/list",{
        "pageIndex": 1,
        "pageSize": 10000,
        "estateID":estateID,
    },function (data) {
        $(obj).empty();
        $(data.data).each(function (i, e) {
            $(obj).append("<option value='" + e.buildingID + "'>" +e.buildingName + "</option>");
        });
        console.log(2222,$(obj))
        obj.each(function (index, item) {
            //console.log(1111)
            var buildingSumoObj = item.sumo
            console.log("111", buildingSumoObj)
            buildingSumoObj.reload()
            //console.log(item)
        });

/*        var buildingSumoObj = $(obj)[0].sumo
        console.log("111",buildingSumoObj)
        buildingSumoObj.reload()*/

    })
}


var bindBuildingSumo2=function(obj,estateID,pageSize) {
    $(obj).select2({
        //laceholderOption: "first",
        placeholder: '请选择',
        allowClear: true,
        ajax: {
            async:true,
            url: '/estateframe/building/info/list',
            type: "POST",
            contentType: "application/json",
            data: function (params) {
                var query = {
                    "pageIndex": 1,
                    "pageSize":pageSize==null? 20:pageSize,
                    "estateID":estateID,
                    "buildingName": params.term
                }
                return JSON.stringify(query);
            },
            processResults: function (data) {
                var list = [];
                console.log(data);
                $(data.data).each(function (i, e) {
                    list.push({"id": e.buildingID, "text": e.buildingName})
                });
                console.log(list);
                return {
                    results: list
                };
            }
        }
    });


}

var bindPropertyUsageValue=function (obj,data) {
    $(data.result.propertyUsageObjects).each(function (i, e) {
        $(obj)[0].sumo.selectItem(e.itemID.toString());
    });
    $(obj)[0].sumo.reload()
}



var displaynone2=function (obj) {
    $(obj).css("display","none");
    $(obj).find('input').each(function (index,item) {
        console.log("bbb",$(item).attr("lay-verify"))
        $(item).attr("lay-verify",$(item).attr("lay-verify")+"close");
    })
}

var displayblock2=function (obj) {

    $(obj).find('input').each(function (index,item) {
        console.log("ccc",$(item).attr("lay-verify"))
        $(item).attr("lay-verify",$(item).attr("lay-verify").replace("close", ""));
    })
    $(obj).css("display","block");
}

var displaynone=function (obj) {
    $(obj).css("display","none");
    $(obj +" :input").attr("lay-verify","");
    $(obj).attr("lay-verify","");
}

var displayblock=function (obj) {
    $(obj).css("display","block");
}

var addVerifyNumber=function (obj) {
    $(obj).attr("lay-verify","number");
}

var addVerifyRequired=function (obj) {
    $(obj).attr("lay-verify","required");
}

var bindDate=function (idf,callback,type){

    layui.use('laydate', function(){
        var laydate = layui.laydate;
        //执行一个laydate实例
        laydate.render({
            elem: idf, //指定元素
            type:(!type==true)?"year":type
        });
        if(callback!=null){
            callback();
        }

    });
}

var buttonAjax=function(target,callbackAjax){
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;
        layer.confirm('确定'+$(target).text()+'吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(function () {
                layer.msg('成功', { icon: 1 });
                layer.close();
            });
        }, function () {
            layer.close();
        });
    });
}



var buttonConfirmAjax=function(target,callbackAjax){
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;
        layer.confirm('确定吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(function () {
                layer.msg('成功', { icon: 1 });
                layer.close();
                /*layer.confirm('成功！是否关闭页面？', {
                    btn: ['关闭'] //按钮
                }, function () {
                    window.close();
                });*/
            });
        }, function () {
            layer.close();
        });
    });
}



var cbxButtonAjax=function (target,checked,callbackArray,callbackAjax) {
    var length = checked.length;
    if (length <= 0) {
        layer.msg("请选择数据(最少勾选一条数据)！")
        return;
    }
    var ids = [];
    $.each(checked, function (i, e) {
        var item = $(e);
        ids.push(callbackArray(item));
    });
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;
        layer.confirm('确定吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(ids,function () {
                layer.msg('成功', { icon: 1 });
                layer.close();
            });
        }, function () {
            layer.close();
        });
    });
}


var ajaxDataResult=function($,url,data,callback,async){
    OpenLoading();
    $.ajax({
        type: "POST",
        async:async==null?true:async,
        url: url,
        data:  JSON.stringify(data),
        contentType: "application/json",
        success: function (data) {
            console.log(data);
            if(data!=null){
                if(data.resultNo==null){
                    layer.msg("登陆过期，请重新登陆", { icon: 2 });
                }
                else {
                    if(data.resultNo==0) {
                        callback(data);
                    }
                    else{
                        layer.msg("请求错误:" + data.message, { icon: 2 });
                    }
                }
            }
            else {
                layer.msg("请求错误:data为空", { icon: 2 });
            }
            CloseLoading();
        },
        error: function () {
            layer.msg("请求错误", { icon: 2 });
            CloseLoading();
        }
    });
}

var queryEstateFrameDetail=function (estateID,callback) {
    ajaxDataResult($,"/estateframe/detail", {"estateId":estateID},function (data) {
        callback(data);
    })
}

var queryCommunityDetail = function (estateID, callback) {
    ajaxDataResult($, "/estateframe/detail", {"estateId": estateID}, function (data) {
        callback(data);
    })
}


var verifyLayerMsg=function (msg){
    layer.msg(msg, { icon: 2 });
    return false;
}

function winClose() {
    window.history.back()
    window.opener = null;
    window.open('', '_self');
    window.close();
}

var verifyAPermission=function (code, msg) {
    var result=false;
    ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
        if(!!data.result[code]){
            //data.result[code]=false
            if(!data.result[code]){

            }
            result= data.result[code];
        }
    },false)
    console.log("result",result)

    if(result==false){
        var cstr="."+code.replace(/\./g,'');
        console.log("cstr",cstr)
        $(cstr).attr('onclick', 'return verifyLayerMsg("'+msg+'")');
        $(cstr).attr('href', '/');
    }
    return result;
}


var verifyPagePermission=function (code, msg) {
    var result=false;
    ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
        if(!!data.result[code]){
            //data.result[code]=false
            if(!data.result[code]){
                var loading = layer.msg(msg, { icon: 2, shade: 1, time: 5000 }, function(){
                    winClose();
                });
            }
            result= data.result[code];
        }
    },false)
    console.log("result",result)

}

var verifySubmitPermission=function (code, msg) {
    var result=false;
    ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
        if(!!data.result[code]){
            //data.result[code]=false
            if(!data.result[code]){
                layer.msg(msg, { icon: 2 });
            }
            result= data.result[code];
        }
    },false)
    console.log("result",result)
    return result;
}

var verifyButtonPermission=function (code) {
    var result=false;
    ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
        if(!!data.result[code]){
            //data.result[code]=false
            if(!data.result[code]){
                //layer.msg('没有权限', { icon: 2 });
            }
            result= data.result[code];
        }
    },false)
    console.log("result",result)

    if(result==false){
        var cstr="."+code.replace(/\./g,'');
        console.log("cstr",cstr)
        $(cstr).css("display","none")
    }
    return result;
}

var queryRoomHouseTypeImg = function (houseId, callback) {
    ajaxPagingResult($, "/estateframe/room/housetypeimg", {
        "houseId": houseId
    }, function (data) {
        callback(data);
    })
}

var ajaxPagingResult=function($,url,data,callback,async){
    OpenLoading();
    $.ajax({
        type: "POST",
        url: url,
        data:  JSON.stringify(data),
        async:async==null?true:async,
        contentType: "application/json",
        success: function (data) {
            console.log(data);
            if(data!=null) {
                if(data.resultNo==null){
                    layer.msg("登陆过期，请重新登陆", { icon: 2 });
                }
                else {
                    if(data.resultNo==0) {
                        callback(data);
                    }
                    else{
                        layer.msg("请求错误:" + data.message, { icon: 2 });
                    }
                }
            }
            else{
                layer.msg("请求错误:data为空", { icon: 2 });
            }
            CloseLoading();
        },
        error: function () {
            layer.msg("请求错误", { icon: 2 });
            CloseLoading();
        }
    });
}

var getQueryString =function(name)
{
    var reg = new RegExp("(^|&)"+ name +"=([^&]*)(&|$)",'i');
    var r = window.location.search.substr(1).match(reg);
    if(r!=null)return  unescape(r[2]); return null;
}

var checkMultipleSelectRequired=function (obj) {
    var val=$(obj).val();
    console.log(val,"aaaaaaaaaaaaa")
    if(val==null||val==""){
        var cname = $(obj).attr("cname");
        if(cname==null||cname==""){
            cname="必填项"
        }
        layer.msg(cname+'不能为空',{icon: 5})
        return false
    }
    return true;
}

var checkDataFiled=function (data) {
    for(var p in data.field){
        if(data.field[p]==""){
            data.field[p]=null
        }
    }
}
/*$(document).ready(function() {
    //窗口被放大和缩小时自动适配
    ChangeWindow();
    function ChangeWindow() {
        var width = document.body.clientWidth;
        var height = document.body.clientHeight;
        console.log(height)
        var menuwidth = $(".c-left").width();
        $(".c-left,.c-center").height(height - 20);
        $(".c-right").width(width - menuwidth - 20).height(height - 20)
    }

    window.onresize = function() {
        ChangeWindow();
    }
})*/
