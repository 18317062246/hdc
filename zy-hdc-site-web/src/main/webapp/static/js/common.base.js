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


var bindGscope = function (isCheck,districtID, value,gscopeObj) {
    var returnIsCheck=isCheck;
    if(!returnIsCheck){
        if (tempDistrictID == districtID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempDistrictID = districtID;
        }
        if (districtID == "-1") {
            clearSelect("districtID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }

    if (districtID==null|| districtID == "-1") {
        return;
    }
    var request = {"pageIndex": 1, "pageSize": 100, "districtID": districtID};
    ajaxPagingResult($, "/dictionary/gscope/list", request, function (data) {
        $(gscopeObj).html("<option value='-1'>板块</opton>");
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

var bindBusinessZone = function (isCheck, districtID, value,zoneObj) {
    var returnIsCheck=isCheck;
    if(!returnIsCheck){
        if (tempDistrictID == districtID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempDistrictID = districtID;
        }
        if (districtID == "-1") {
            clearSelect("districtID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (districtID==null|| districtID == "-1") {
        return returnIsCheck;
    }
    var request = {"pageIndex": 1, "pageSize": 100, "districtID": districtID};
    ajaxPagingResult($, "/dictionary/businessZone/list", request, function (data) {
        $(zoneObj).html("<option value='-1'>地理片区</opton>");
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

    var returnIsCheck=isCheck;
    if(isCheck){
        if (tempCityID == cityID) {
            returnIsCheck=true;
            return returnIsCheck;
        } else {
            returnIsCheck=false;
            tempCityID = cityID;
        }
        if (cityID == "-1") {
            clearSelect("cityID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }
    if (cityID==null|| cityID == "-1") {
        return returnIsCheck;
    }
    var request = {"pageIndex": 1, "pageSize": 100, "cityID": cityID};
    ajaxPagingResult($, "/dictionary/district/list", request, function (data) {
        $(districtObj).html("<option value='-1'>行政区</opton>");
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
        if (cityID == "-1") {
            clearSelect("cityID");
            returnIsCheck=true;
            return returnIsCheck;
        }
    }

    if (cityID==null|| cityID == "-1") {
        return returnIsCheck;
    }
    ajaxPagingResult($, "/dictionary/webDistrict/list", {"pageIndex": 1, "pageSize": 100,"cityID": cityID}, function (data) {
        $(webDistrictObj).html("<option value='-1'>城区</opton>");
        $(data.data).each(function (i, e) {
            $(webDistrictObj).append("<option value='" + e.districtID + "'>" + e.districtName + "</option>");
        });
        if (value != null) {
            $(webDistrictObj).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return returnIsCheck;
}

var bindCity = function (isCheck,value,cityObj) {
    ajaxPagingResult($, "/dictionary/city/list", null, function (data) {
        $(cityObj).html("<option value='-1'>城市</opton>");
        $(data.data).each(function (i, e) {
            $(cityObj).append("<option value='" + e.cityID + "'>" + e.cityName + "</option>");
        });
        if (value != null) {
            $(cityObj).val(value);
            tempCityID = value;
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
    return isCheck;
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
    ajaxPagingResult($, "/dictionary/propertyusage/list", request, function (data) {
        var propertyUsage = obj;
        $(data.data).each(function (i, e) {
            $(propertyUsage).append("<option value='" + e.propertyUsageID + "'>" + e.propertyUsageName + "</option>");
        });
        obj.SumoSelect({
            csvDispCount :  3
        });
    })
}
var bindPropertyUsageValue=function (obj,data) {
    $(data.result.propertyUsageObjects).each(function (i, e) {
        $(obj)[0].sumo.selectItem(e.itemID.toString());
    });
}

var bindDate=function (idf){
    layui.use('laydate', function(){
        var laydate = layui.laydate;
        //执行一个laydate实例
        laydate.render({
            elem: idf //指定元素
        });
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
        layer.confirm('确定'+$(target).text()+'吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(function () {
                layer.confirm('成功！是否关闭页面？', {
                    btn: ['关闭'] //按钮
                }, function () {
                    window.close();
                });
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
        layer.confirm('确定'+$(target).text()+'吗？', {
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


var ajaxDataResult=function($,url,data,callback){
    OpenLoading();
    $.ajax({
        type: "POST",
        url: url,
        data:  JSON.stringify(data),
        contentType: "application/json",
        success: function (data) {
            console.log(data);
            if(data!=null){
                if(data.resultNo==0) {
                    callback(data);
                }
                else{
                    layer.msg("请求错误:" + data.message, { icon: 2 });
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

var ajaxPagingResult=function($,url,data,callback){
    OpenLoading();
    $.ajax({
        type: "POST",
        url: url,
        data:  JSON.stringify(data),
        contentType: "application/json",
        success: function (data) {
            console.log(data);
            if(data!=null) {
                if(data.resultNo==0) {
                    callback(data);
                }
                else{
                    layer.msg("请求错误:" + data.message, { icon: 2 });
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

$(document).ready(function() {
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
})
