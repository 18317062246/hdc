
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

//刷新字典参数
$(".RefreshMenu").click(function(){

//执行刷新逻辑。。。

    layer.alert("任务已提交,系统后台正在处理！",{icon:1})


})

var pageIndex=1;
var pageSize=5;
var tempTotalCount = -1;

// 新增栋座
$(function () {
    //分页初始化
    layui.use(['laypage', 'layer'], function() {
        var laypage = layui.laypage,
            layer = layui.layer;


    });
    var estateID = getQueryString("estateID");
    if (estateID != null) {
        queryEstateFrameDetail(estateID, function (data) {
            renderDetail(data);
        });
    }
    else {
        return;
    }

    queryEstateFrameBuildingInfoList(null, null, render);











    $(".main-bottom-btns-add").click(function(e) {
        console.log('获取元素111123123123123',$(".main-bottom-btns-add"));
        var index = layer.open({
            title: "新增栋座",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['786px', '663px'],
            content: $(".addBuildingHtml").html(),
            shade: [0.8, '#393D49']
        });

        //取消添加地理片区
        $(".cancelAdd").click(function() {
            layer.close(index);
        })

        layui.use('form', function() {
            var $ = layui.jquery,
                form = layui.form;
            form.render('select'); //刷新select选择框渲染
        });
    })

//批量编辑
    $(".editFloor").click(function(e) {
        console.log('获取元素111123123123123',$(".editFloor"));
        var index = layer.open({
            title: "编辑栋座",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['470px', '490px'],
            content: $(".batchEditHtml").html()
        });

        //取消添加地理片区
        $(".cancelAdd").click(function() {
            layer.close(index);
        })
        layui.use('form', function() {
            var $ = layui.jquery,
                form = layui.form;
            form.render('select'); //刷新select选择框渲染
        });
    })
// 3-6 楼栋编辑楼层
    $(".sumFloor").click(function(e) {
        console.log('获取元素111123123123123',$(".sumFloor"));
        var index = layer.open({
            title: "编辑楼层",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['900px', '450px'],
            content: $(".editFloorHtml").html()
        });

        //取消添加地理片区
        $(".cancelAdd").click(function() {
            layer.close(index);
        })
        layui.use('form', function() {
            var $ = layui.jquery,
                form = layui.form;
            form.render('select'); //刷新select选择框渲染
        });


        // 3-7 表格中操作中的编辑楼层
        $(".tableEdit1").click(function(e) {
            console.log('获取元素111123123123123',$(".tableEdit1"));
            var index = layer.open({
                title: "编辑楼层",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['400px', '353px'],
                content: $(".tableEditHtml").html()
            });

            //取消添加地理片区
            $(".cancelAdd").click(function() {
                layer.close(index);
            })
            layui.use('form', function() {
                var $ = layui.jquery,
                    form = layui.form;
                form.render('select'); //刷新select选择框渲染
            });
        })

        // 3-7批量编辑
        $(".batchEdit").click(function(e) {
            console.log('批量编辑',$(".batchEdit"));
            var index = layer.open({
                title: "批量编辑楼层",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['460px', '353px'],
                content: $(".batchEditTwoHtml").html()
            });

            //取消添加地理片区
            $(".cancelAdd").click(function() {
                layer.close(index);
            })
            layui.use('form', function() {
                var $ = layui.jquery,
                    form = layui.form;
                form.render('select'); //刷新select选择框渲染
            });
        })
        // 3-8新增楼层
        $(".addFloor").click(function(e) {
            console.log('新增楼层',$(".addFloor"));
            var index = layer.open({
                title: "新增楼层",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['420px', '430px'],
                content: $(".addEstateHtml").html()
            });

            //取消添加地理片区
            $(".cancelAdd").click(function() {
                layer.close(index);
            })
            layui.use('form', function() {
                var $ = layui.jquery,
                    form = layui.form;
                form.render('select'); //刷新select选择框渲染
            });
        })
    })
    console.log(888,$('.sumFloor'));
    console.log(9999,$('.tableEdit'));
})


var renderDetail=function (data){


    $("#estateName").text(data.result.estateName);


}

var queryEstateFrameDetail=function (estateID,callback) {
    ajaxDataResult($,"/estateframe/detail", {"estateID":estateID},function (data) {
        callback(data);
    })
}
var queryEstateFrameBuildingInfoList= function (data, first, callback) {
    var estateID = getQueryString("estateID");
    if(first==true){
        callback(data);
    }
    else{
        console.log("first " + first);
        var $ = layui.jquery;
        ajaxPagingResult($, "/estateframe/building/info/list", {
            "pageIndex": pageIndex,
            "pageSize": pageSize,
            "estateID": estateID
        }, function (data) {
            callback(data);
        })
    }
}

var render=function (data) {
    var laypage = layui.laypage;
    layui.use(['laypage'], function () {
        laypage.render({
            elem: 'page' //注意，这里的 test1 是 ID，不用加 # 号
            , count: data.totalCount //数据总数，从服务端得到
            , limit: pageSize
            , last: '末页'
            , curr:pageIndex
            , first: '首页'
            , prev: '上一页'
            , next: '下一页'
            , jump: function (obj, first) {
                jump(obj,first,data);
            }
        });
    });
}

var jump=function (obj,first,data) {
    pageIndex = obj.curr;
    pageSize = obj.limit
    queryEstateFrameBuildingInfoList(data,first, function (data) {
        if (data.data.length > 0) {
            $("#tdEstateFrameBuildingInfo").empty();
            $("#tdEstateFrameBuildingInfoTmpl").tmpl(data.data).appendTo("#tdEstateFrameBuildingInfo");
        } else {
            var notHtml = "<tr><td align='center' colspan=" + ($("#tdEstateFrameBuildingInfoTmpl").attr("length")) + ">暂无数据</td></tr>";
            $(notHtml).appendTo("#tdEstateFrameBuildingInfo");
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("checkbox");
        });
        check(first,data);
    });
}

var check=function (first,data) {
    console.log("数量对比 " + (tempTotalCount - data.totalCount));
    if ((tempTotalCount - data.totalCount) == 0) {
        console.log("数量无变化 " + tempTotalCount + " " + data.totalCount);
    } else {
        if (first != true) {
            console.log("数量有变化 " + tempTotalCount + " " + data.totalCount);
            queryEstateFrameBuildingInfoList(null,null, render);
        } else {
            console.log("数量有变化但第一次 " + tempTotalCount + " " + data.totalCount);
        }
        tempTotalCount = data.totalCount;
    }
}