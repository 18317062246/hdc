/*控件初始化 表单、菜单、分页组件等*/
layui.use(['form','laypage'], function () {
    var $ = layui.jquery,
        form = layui.form,
        laypage = layui.laypage;
    $.ajax({
        type: "POST",
        url: "/OpearteLog/enumItemList",
        dataType : 'json',
        contentType: "application/json;charset=utf-8",
        data: JSON.stringify({ "enumId": 11}),
        success: function (res) {
            var html = '<option value="">全部模块</option>';
            for (var i = 0; i < res.result.length; i++) {
                html += ('<option value="' + res.result[i].itemID + '">' + res.result[i].itemName + '</option>');
            };
            $('form [name=enumId]').empty().html(html);
            form.render('select');
        },
        error: function () {
            layer.msg('加载失败', { icon: 2 });
        }
    });
    $.ajax({
        type: "POST",
        url: "/OpearteLog/enumItemList",
        dataType : 'json',
        contentType: "application/json;charset=utf-8",
        data: JSON.stringify({ "enumId": 12}),
        success: function (res) {
            var html = '<option value="">全部操作项</option>';
            for (var i = 0; i < res.result.length; i++) {
                html += ('<option value="' + res.result[i].itemID + '">' + res.result[i].itemName + '</option>');
            };
            $('form [name=OpertionItemSele]').empty().html(html);
            form.render('select');
        },
        error: function () {
            layer.msg('加载失败', { icon: 2 });
        }
    });
    $.ajax({
        type: "POST",
        url: "/OpearteLog/enumItemList",
        dataType : 'json',
        contentType: "application/json;charset=utf-8",
        data: JSON.stringify({ "enumId": 13}),
        success: function (res) {
            var html = '<option value="">全部操作类型</option>';
            for (var i = 0; i < res.result.length; i++) {
                html += ('<option value="' + res.result[i].itemID + '">' + res.result[i].itemName + '</option>');
            };
            $('form [name=OpertionType]').empty().html(html);
            form.render('select');
        },
        error: function () {
            layer.msg('加载失败', { icon: 2 });
        }
    });
    var index = 1;
    var pagezt = 0;
    var opearteLog = {

        PageSize: 10,
        PageIndex: 1,
        /*页面初始化*/
        Init: function () {
            opearteLog.Load();
            /*搜索按钮*/
            $(".btn_logSearch").click(function () {
                // var data = new Object;
                // $('#searchRecycleBin [name]').each(function (index, val) {
                //     recycleBin.PageIndex = 1
                //     data[val.name] = val.val();
                // });
                // $('#searchRecycleBin').data('search', data);
                opearteLog.Load();
            });

        },
        /*数据加载*/
        Load: function () {
            // 需要自己获取jsp页面输入字段值
            let aplusId = 0;
            let buildingNameMatch = $('#searchRecycleBin').data('search') || "";
            let districtId = "";
            let estateNameMatch = $('#searchRecycleBin').data('search') || "";
            let marketLevel = $('#searchRecycleBin').data('search') || "";
            let roomNoMatch = "";
            let zoneId = "";
            OpenLoading();
            $.ajax({
                url: "/OpearteLog/searchOperateLog",
                type: 'POST',
                dataType: 'json',
                contentType: "application/json;charset=utf-8",
                data: JSON.stringify(
                    {
                        "keyWord": $("#keyWord").val(),
                        "OpertionType": $("#OpertionType").val(),
                        "OpertionItemSele": $("#OpertionItemSele").val(),
                        "searchRecycleBin": $("#searchRecycleBin").val(),
                        "pageIndex": opearteLog.PageIndex,
                        "pageSize": opearteLog.PageSize
                    }
                ),
                success: function (res) {
                    if (res.message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $('tbody').empty();
                    let data = res.result.list
                    if (data.length > 0) {
                        $('#opearteLogList').tmpl(data).appendTo('tbody');
                        if (pagezt == 0) {
                            opearteLog.PagesInit(res.result.total);
                        }
                        if ($(".pageCount").text() != "") { $(".pageCount").text("共" + Math.ceil(res.result.total / 10) + "页，" + res.result.total + "条数据"); };
                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo("tbody");
                        opearteLog.PagesInit(res.result.total);
                    }
                    CloseLoading();
                },
                error: function () {
                    CloseLoading();
                    layer.msg('加载出错', { icon: 2 });
                }
            });
        },
        /*分页初始化*/
        PagesInit: function (total) {
            layui.use(['laypage', 'layer'], function () {
                var laypage = layui.laypage,
                    layer = layui.layer;

                laypage.render({
                    elem: 'page',
                    count: total,
                    theme: '#BC0000',
                    limit: 10,
                    layout: ['count', 'prev', 'page', 'next', 'skip'],
                    jump: function (obj, first) {
                        pagezt = total;
                        //得到了当前页，用于向服务端请求对应数据
                        if (obj.curr == opearteLog.PageIndex) {
                            return;
                        }
                        opearteLog.PageIndex = obj.curr;
                        opearteLog.Load();
                    }
                });
            });
        },
    }

    opearteLog.Init();
});