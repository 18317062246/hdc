/// <reference path="../../lib/jquery.min.js" />
$(function () {
    /*获取URL参数*/
    function GetQueryString(name) {
        var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)");
        var r = window.location.search.substr(1).match(reg);
        if (r != null) return unescape(r[2]); return null;
    }
    var pageCount = "";
    var pagezt = 0;
    var estateid = GetQueryString("estateid");
    var index = 1;
    var contrastType = 1;/*对比类型 0房号 1栋座*/
    var differentType = 0;/*差异类型 0全部 1多余 2缺少*/
    var estateCode;/*楼盘编码*/
    var DataCount = 0;

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        form.render();

        /*差异类型选中事件*/
        form.on('radio(differentType)', function (data) {
            pagezt = 0;
            index = 1
            $(".buildinginfo").empty();
            $(".roomInfo").empty();
            differentType = data.value
            ResultInfoLoad();
        });
    });

    /*通过楼盘id获取楼盘详细信息*/
    var GetCleanEstateByEstateID = function (estateid) {
        $.ajax({
            type: "POST",
            url: "/Clean/result-getestateinfobyid",
            data: { "estateId": estateid },
            success: function (res) {
                if (res != null) {
                    estateCode = res.EstateCode;
                    $("#estateInfo").tmpl(res).appendTo(".estateInfoData");
                    ResultInfoLoad();
                }
            },
            error: function () {
                layer.msg('未知错误', { icon: 3 });
            }
        });
    };


    /*对比结果数据加载*/
    var ResultInfoLoad = function () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/Clean/resulr-load",
            data: { "index": index, "contrastType": contrastType, "differentType": differentType, "estateCode": estateCode },
            success: function (res) {
                if (res != null) {
                    if (res.Message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    if (contrastType == 1) {
                        /*栋座数据*/
                        if (res["Data"].length > 0) {
                            $(".buildinginfo").empty();
                            $("#BuildingData").tmpl(res["Data"]).appendTo(".buildinginfo");
                        } else {
                            var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                            $(notHtml).appendTo(".buildinginfo");
                        }
                    }
                    if (contrastType == 0) {
                        /*房号数据*/
                        if (res["Data"].length > 0) {
                            $(".roomInfo").empty();
                            $("#RoomnoData").tmpl(res["Data"]).appendTo(".roomInfo");
                        } else {
                            var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                            $(notHtml).appendTo(".roomInfo");
                        }

                    }

                    pageCount = Math.ceil(res.TotalCount / 10);
                    DataCount = res.TotalCount;
                    if (pagezt == 0) {
                        FyCSH();
                    }
                }
                CloseLoading();
            },
            error: function () {
                 layer.msg(res.Message, { icon: 3 });
            }
        });
    };
    GetCleanEstateByEstateID(estateid);

    var FyCSH = function () {
        /*分页初始化*/
        layui.use(['laypage', 'layer'], function () {
            pagezt = 1;
            var laypage = layui.laypage,
                layer = layui.layer;

            /*栋座对比结果分页*/
            laypage({
                cont: 'page',
                pages: pageCount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    /*得到了当前页，用于向服务端请求对应数据*/
                    var curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    ResultInfoLoad();
                    $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据");
                }
            });

            /*房号对比结果分页*/
            laypage({
                cont: 'page1',
                pages: pageCount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    /*得到了当前页，用于向服务端请求对应数据*/
                    var curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    ResultInfoLoad();
                    $(".pageCount").text("共" + pageCount + "页，" + DataCount + "条数据");
                }
            });
        });
    }

    /*tab切换*/
    layui.use(['layer', 'laypage', 'element'], function () {
        var element = layui.element();
        element.on('tab(ClearResultTab)', function (data) {
            pagezt = 0;
            index = 1
            if (this.innerHTML == "栋座对比结果") {
                $(".buildinginfo").empty();
                /*document.getElementsByClassName('all').checked = true;*/
                $(".all").attr("checked", "true");
                differentType = 0;
                contrastType = 1;
                ResultInfoLoad();
            }
            if (this.innerHTML == "房号对比结果") {
                $(".roomInfo").empty();
                $(".alla").attr("checked", "true");
                differentType = 0;
                contrastType = 0;
                ResultInfoLoad();
            }
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render();
            });
        });
    });

    /*刷新对比*/
    $(".RefreshResult").click(function () {
        $(".roomInfo").empty();
        $(".buildinginfo").empty();
        ResultInfoLoad();
    });
});