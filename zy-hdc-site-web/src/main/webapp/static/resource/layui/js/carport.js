	// // 新增车位
    // $(".main-bottom-btns-add").click(function(e) {
    //     console.log('获取元素111123123123123',$(".main-bottom-btns-add"));
    //     var index = layer.open({
    //         title: "新增车位",
    //         type: 1, 
    //         skin: 'layui-layer-demo', //样式类名
    //         anim: 2,
    //         scrollbar: false,
    //         area: ['600px', '265px'],
    //         content: $(".addCrportHtml").html()
    //     });
    
    //     //取消添加地理片区
    //     $(".crportCancel").click(function() {
    //         layer.close(index);
    //     })
    // })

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