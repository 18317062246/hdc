
/// <reference path="../jquery-1.8.3.min.js" />
var estate = {};
estate.detailItem = [];

$(function () {
    //初始化页面字典参数值
    setDetailDicParam("detail_dic_load");

    //控件初始化 表单、菜单、分页组件等
    layui.use('element', function () {
        var element = layui.element();
    });

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
    });

});

//字典项参数初始化
var setDetailDicParam = function (atr) {
    var obj = $("[" + atr + "]");
    $.each($(obj), function (i, e) {
        var titem = $(this), tempEnumId = titem.attr(atr)
            , tStr = "--";
        if (tempEnumId > 0) {
            tStr = dicItems.getEnumItemName(function (n, i) {
                return n.ItemID == tempEnumId;
            });
            $(titem).text(tStr);
        }
    });
}