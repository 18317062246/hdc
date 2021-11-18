/// <reference path="../jquery.min.js" />
$(function () {
    var pagecount = "";
    var pagezt = 0;
    var index = 1;/*初始化页数*/
    var selectType = 0;
    var OperItem = 0;/*操作项*/
    var ModuleTypeID = 0;/*功能模块ID*/
    var OperationTypeID = 0;/*操作类型ID*/
    var selectStar = "";
    var DataCount = 0;
    var CurrentMonth = "";
    /*数据加载*/
    var OperationLogLoab = function () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/OperateLog/oper-operateLogloab",
            data: { "index": index, "keyWord": $(".keyword").val(), "operItem": OperItem, "moduleTypeID": ModuleTypeID, "operationTypeID": OperationTypeID, "staTime": $(".startTime").val(), "endTime": $(".endTime").val() },
            success: function (res) {
                if (res != null) {
                    if (res.Message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $(".OptionGetInfo").empty();
                    if (res["Data"].length > 0) {

                        $(res["Data"]).each(function (index, value) {
                            var time = res["Data"][index].CreateTime;
                            var timestr = new Date(parseInt(time) * 1000);
                            var times = timestr.toLocaleString().replace(/年|月/g, "-").replace(/日/g, " ");
                            res["Data"][index].CreateTime = times;
                        });


                        $("#OptionInfo").tmpl(res["Data"]).appendTo(".OptionGetInfo");
                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo(".OptionGetInfo");
                    }
                    pagecount = Math.ceil(res.TotalCount / 10);
                    DataCount = res.TotalCount;
                }

                if (pagezt == 0) {
                    FyCSH();
                }
                CloseLoading();
            },
            error: function () {
                CloseLoading();
            }
        });
    };
    var myDate = new Date();
    var enddate = myDate.getFullYear() + "-" + (myDate.getMonth() + 1) + "-" + myDate.getDate();
    var startDate = new Date(myDate);
    startDate.setDate(myDate.getDate() - 30);
    var formatwdate = startDate.getFullYear() + "-" + (startDate.getMonth() + 1) + "-" + startDate.getDate();
    CurrentMonth = myDate.getMonth() + 1;
    /*获取系统当前时间的前一个月日期
    myDate.setMonth(myDate.getMonth() - 1);
    var y = myDate.getFullYear();
    var m = myDate.getMonth() + 1;
    CurrentMonth = m;
    if (m == 1 || m == 3 || m == 5 || m == 7 || m == 8 || m == 10 || m == 12) {
        var d = myDate.getDate() + 1;
    } else {
        var d = myDate.getDate();
    }
    if (m == 7 && d == 32) {
        var formatwdate = y + '-' + (m + 1) + '-' + 1;
    } else {
        var formatwdate = y + '-' + m + '-' + d;
    }*/
    /*var formatwdate = y + '-' + m + '-' + d;*/
    $(".startTime").val(formatwdate);
    $(".endTime").val(enddate);


    OperationLogLoab();

    /*关联下拉框*/
    var GetOperItemById = function (sectionItem, ModelId) {
        if (selectType == 0) {
            /*关联操作项*/
            $("#OpertionItemSele").empty();
            $(sectionItem).append("<option value='-2'>全部操作项</option>");
            if (selectStar == "-1") {
                $(sysParam.EnumItem).each(function (index) {
                    if (sysParam.EnumItem[index]["EnumDescription"] == "操作项") {
                        $(sectionItem).append("<option value='" + (sysParam.EnumItem[index]["ItemID"] || "") + "'>" + (sysParam.EnumItem[index]["ItemName"] || "") + "</option>");
                    }
                });
            } else {
                var EnumItemRelation = sysParam.EnumItemRelation;
                $(EnumItemRelation).each(function (index) {
                    if (EnumItemRelation[index].ItemID == ModelId) {
                        SetOpItem(sectionItem, EnumItemRelation[index].RelationItemID);
                    }
                });
            }
            layui.use('form', function () {
                var form = layui.form();
                form.render("select");
            });
        }
        if (selectType == 1) {
            /*关联操作类型*/
            $("#OpertionTypeSele").empty();
            $(sectionItem).append("<option value='0'>全部操作类型</option>");
            if (selectStar == "-2") {
                $(sysParam.EnumItem).each(function (index) {
                    if (sysParam.EnumItem[index]["EnumDescription"] == "操作类型") {
                        $(sectionItem).append("<option value='" + (sysParam.EnumItem[index]["ItemID"] || "") + "'>" + (sysParam.EnumItem[index]["ItemName"] || "") + "</option>");
                    }
                });
            } else {
                var EnumItemRelation = sysParam.EnumItemRelation;
                $(EnumItemRelation).each(function (index) {
                    if (EnumItemRelation[index].ItemID == ModelId) {
                        SetOpType(sectionItem, EnumItemRelation[index].RelationItemID);
                    }
                });
            }

            layui.use('form', function () {
                var form = layui.form();
                form.render("select");
            });
        }
    }
    /*设置操作类型*/
    var SetOpType = function (sectionItem, ItemID) {
        $(sysParam.EnumItem).each(function (indexIt) {
            if (sysParam.EnumItem[indexIt]["ItemID"] == ItemID) {
                $(sectionItem).append("<option value='" + (sysParam.EnumItem[indexIt]["ItemID"] || "") + "'>" + (sysParam.EnumItem[indexIt]["ItemName"] || "") + "</option>");
            }
        });
    }

    /*设置操作项*/
    var SetOpItem = function (sectionItem, ItemID) {
        $(sysParam.EnumItem).each(function (indexIt) {
            if (sysParam.EnumItem[indexIt]["ItemID"] == ItemID) {
                $(sectionItem).append("<option value='" + (sysParam.EnumItem[indexIt]["ItemID"] || "") + "'>" + (sysParam.EnumItem[indexIt]["ItemName"] || "") + "</option>");
            }
        });
    }

    /*搜索*/
    $(".btn_lpSearch").click(function () {
        pagezt = 0;
        index = 1;
        var date1 = $(".startTime").val();
        var date2 = $(".endTime").val();
        function DateDiff(sDate1, sDate2) {  /*sDate1和sDate2是yyyy-MM-dd格式*/
            var aDate, oDate1, oDate2, iDays;

            aDate = sDate1.split("-");

            oDate1 = new Date(aDate[0], aDate[1], aDate[2]);  /*转换为yyyy-MM-dd格式*/

            aDate = sDate2.split("-");

            oDate2 = new Date(aDate[0], aDate[1], aDate[2]);

            iDays = parseInt(Math.abs(oDate1 - oDate2) / 1000 / 60 / 60 / 24); /*把相差的毫秒数转换为天数*/
            /*返回相差天数*/
            if (CurrentMonth == 7 || CurrentMonth == 12) {
                return iDays;
            } else {
                if (CurrentMonth == 1 || CurrentMonth == 3 || CurrentMonth == 5 || CurrentMonth == 8 || CurrentMonth == 10) {
                    return iDays + 1;
                } else {
                    return iDays - 1;
                }
            }
        }
        var days = DateDiff(date1, date2);
        if (days <= 30) {
            OperationLogLoab();
        }
        else {
            layer.msg("为了保证查询速度，请查询少于30天的数据！");
            pagezt = 1;
        }
    });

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
                pages: pagecount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    /*得到了当前页，用于向服务端请求对应数据*/
                    var curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    OperationLogLoab();
                    $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据");
                }
            });
        });

    }

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        /*全选*/
        form.on('checkbox(allChoose)', function (data) {
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });

        /*监听下拉框*/
        /*模块下拉*/
        form.on('select(modelselect)', function (data) {
            if (data.value == -1) {
                OperItem = 0;
            }
            selectType = 0;
            selectStar = data.value;
            ModuleTypeID = data.value;
            var formL = $(this).parents("form")[0] || $();
            var sectionItem = $(formL).find("select[name='OpertionItem']")[0];
            GetOperItemById(sectionItem, data.value)
        });
        /*操作项*/
        form.on('select(OpertionItemselect)', function (data) {
            if (data.value == -2) {
                OperationTypeID = 0;
            }
            selectType = 1;
            selectStar = data.value;
            OperItem = data.value;
            var formL = $(this).parents("form")[0] || $();
            var sectionItem = $(formL).find("select[name='OpertionType']")[0];
            GetOperItemById(sectionItem, data.value)
        });
        /*操作类型*/
        form.on('select(OperationTypeselect)', function (data) {
            OperationTypeID = data.value;
        });
    });


    layui.use('laydate', function () {
        var laydate = layui.laydate;
        var start = {
            min: '2000-06-16 '
            , max: '2099-06-16 '
            , istoday: true
            , choose: function (datas) {
                end.min = datas; /*开始日选好后，重置结束日的最小日期*/
                end.start = datas /*将结束日的初始值设定为开始日*/
            }
        };

        var end = {
            min: '2000-06-16 '
            , max: '2099-06-16 '
            , istoday: true
            , choose: function (datas) {
                start.max = datas; /*结束日选好后，重置开始日的最大日期*/
            }
        };

        var startTimeEle = document.getElementById('LAY_demorange_s');
        if (startTimeEle) {
            startTimeEle.onclick = function () {
                start.elem = this;
                laydate(start);
            }
        }
        var endTimeEle = document.getElementById('LAY_demorange_e');
        if (endTimeEle) {
            endTimeEle.onclick = function () {
                end.elem = this
                laydate(end);
            }
        }
    });
});