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
