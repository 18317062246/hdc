/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var index = 1;/*初始化页面*/
    var pageCount = "";
    var pagezt = 0;
    var DataCount = 0;
    /*清洗工具数据加载*/
    var CleanInfoLoad = function (searchEstate) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/Clean/clean-load",
            data: { "index": index, "size": 10, "searchEstate": searchEstate },
            success: function (res) {
                if (res != null) {
                    if (res.Message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $(".ClaerInfo").empty();
                    if (res["Data"].length > 0) {
                        $(res["Data"]).each(function (index, value) {
                            var time = res["Data"][index].ImportTime;
                            var timestr = new Date(parseInt(time) * 1000);
                            var times = timestr.toLocaleString().replace(/年|月/g, "-").replace(/日/g, " ");
                            res["Data"][index].ImportTime = times;

                            if (res["Data"][index].IsDifferent == false) {
                                res["Data"][index].IsDifferent = "没差异";
                            }
                            if (res["Data"][index].IsDifferent == true) {
                                res["Data"][index].IsDifferent = "有差异";
                            }
                        })

                        $("#claerInfoLoad").tmpl(res["Data"]).appendTo(".ClaerInfo");


                        $(".ExportData").bind("click", ExportData);
                    } else {
                        var notHtml = "<tr><td colspan='13'>暂无数据</td></tr>";
                        $(notHtml).appendTo(".ClaerInfo");
                    }
                    pageCount = Math.ceil(res.TotalCount / 10);
                    DataCount = res.TotalCount;
                    if (pagezt == 0) {
                        FyCSH();
                    }
                    CloseLoading();
                }
            },
            error: function () {
                layer.msg('数据加载失败！', { icon: 3 });
            }
        });

    }
    CleanInfoLoad();

    /*搜索*/
    $(".btn-SearchShcool").click(function () {
        pagezt = 0;
        index = 1
        CleanInfoLoad($(".Estate").val());
    });

    /*导出数据*/
    var ExportData = function () {
        var estateIdDc = $(this).attr("estateid");
        layer.confirm('确定要导出数据吗？', {
            btn: ['确认', '取消']
        }, function () {
            OpenExportFileLoading();
            $.ajax({
                type: "POST",
                url: "/Clean/clean-exportcleandifferent",
                data: { "estateId": estateIdDc },
                success: function (res) {
                    if (res.ResultNo == 0) {
                        window.location.href = res.Result;
                        layer.msg('数据导出成功！', { icon: 1 });
                        CleanInfoLoad();
                    } else {
                        layer.msg(res.Message, { icon: 2 });
                    }
                    CloseExportFileLoading();
                },
                error: function () {
                    layer.msg('未知错误', { icon: 3 });
                }
            });
        }, function () {
            layer.close();
        });
    }

    /*控件初始化 表单、菜单、分页组件等*/
    layui.use('element', function () {
        var element = layui.element();
    });

    /*分页初始化*/
    var FyCSH = function () {
        pagezt = 1;
        layui.use(['laypage', 'layer'], function () {
            var laypage = layui.laypage,
                layer = layui.layer;
            laypage({
                cont: 'page',
                pages: pageCount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    /*得到了当前页，用于向服务端请求对应数据*/
                    var curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    CleanInfoLoad();
                    $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据");
                }
            });
        });

    }

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
    });


    /*下载导入模板*/
    $(".DownloadTmpl").click(function () {
        window.location.href = '/Template/楼盘清洗导入模版.xls';
    });


    /*初始化Web Uploader*/
    var uploader = WebUploader.create({

        /* 选完文件后，是否自动上传。*/
        auto: true,

        /* swf文件路径*/
        swf: '/Resource/js/swfUpload/Uploader.swf',

        /* 文件接收服务端.*/
        server: '/Clean/clean-importclean',

        /* 内部根据当前运行是创建，可能是input元素，也可能是flash.*/
        pick: '.importclean',

        duplicate: true,

        /*设置格式。*/
        accept: {
            title: 'Files',
            extensions: 'xlsx,xls',
            mimeTypes: '.xlsx,.xls'
        }
    });
    /*上传之前*/
    uploader.on('uploadBeforeSend', function (file, data) {
        OpenUpLoadFileLoading();
    });
    /*文件上传成功回调时间，会返回文件对象，以及自定义的json*/
    uploader.on('uploadSuccess', function (file, res) {
        if (res.ResultNo == "0" && res.Result.OperateResult.Result) {
            layer.msg('数据导入成功', { icon: 1 });
            CleanInfoLoad();
        } else {
            $(".tb_ErrorInfo").empty();
            if (res.Result != null && res.Result.ErrorData.length > 0) {
                $('#upErrorInfo').tmpl(res.Result.ErrorData).appendTo('.tb_ErrorInfo');
                /*上传失败事件*/
                layer.open({
                    title: "导入清洗数据错误",
                    type: 1,
                    skin: 'layui-layer-demo', //样式类名
                    anim: 2,
                    scrollbar: false,
                    area: ['650px', '300px'],
                    content: $(".UpErrorHtml").html(),
                });
            }
        }
        if (res.ResultNo == "-1" && res.Message != null) { layer.msg(res.Message, { icon: 2 }); }
        if (res.Message != null) { layer.msg("[提示]" + res.Message, { icon: 2 }); }
        CloseLoading();
    });
    /*失败回调*/
    uploader.on('uploadError', function (file) {
        /*调用layer弹窗事件layer.alert("xxxx")*/
        layer.msg(res.Message || "上传失败！请检查网络！", { icon: 3 });
        CloseUpLoadFileLoading();
    });


    /*搜索楼盘自动填充*/
    $(".Estate").autocomplete({
        source: function (request, response) {
            request["searchEstate"] = $(this).attr("term");
            request["index"] = 1;
            request["size"] = 9999;
            $.ajax({
                type: "POST",
                url: "/Clean/clean-load",
                data: request,
                success: function (res) {
                    var obj = res["Data"];
                    response($.map(obj, function (item) {
                        return { label: item.EstateName + " " + item.DistrictName + " " + item.ZoneName, value: item.EstateName }
                    }));
                }
            });
        },
        select: function (event, ui) {
            $(event.target).attr("isselect", "true");
        }
    });
});