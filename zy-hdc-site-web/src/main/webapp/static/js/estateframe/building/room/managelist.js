$(function () {
    layui.use(['laypage', 'layer'], function() {
        var laypage = layui.laypage,
            layer = layui.layer;
    });

    var buildingID = getQueryString("buildingID");
    if(buildingID==null){
        layer.msg("缺少参数", { icon: 2 });
        return;
    }
    queryEstateFrameBuildingDetail(buildingID, function (data) {
        renderEstateFrameBuildingDetail(data);
    });

    // 关联户型图
    $(".layoutPic").click(function(e) {
        console.log('获取元素111123123123123',$(".layoutPic"));
        var index = layer.open({
            title: "户型图关联",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['810px', '500px'],
            content: $(".layoutPicHtml").html()
        });

        //取消添加地理片区
        $(".layoutPicCancel").click(function() {
            layer.close(index);
        })
    })

    layui.use('form', function() {
        var $ = layui.jquery,
            form = layui.form();
        form.render('select'); //刷新select选择框渲染nn
    });
})

var queryEstateFrameBuildingDetail = function (buildingID, callback) {
    ajaxDataResult($, "/estateframe/building/detail", {"buildingID": buildingID}, function (data) {
        callback(data);
    })
}

var renderEstateFrameBuildingDetail = function (data) {

    $("#buildingName").text(data.result.buildingName);
}

