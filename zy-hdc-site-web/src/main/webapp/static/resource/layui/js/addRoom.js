	// 新增房间
    $(".mainAddRoom").click(function(e) {
        console.log('获取元素111123123123123',$(".mainAddRoom"));
        var index = layer.open({
            title: "新增房间",
            type: 1, 
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['600px', '385px'],
            content: $(".addRoomHtml").html()
        });
    
        //取消添加地理片区
        $(".roomCancel").click(function() {
            layer.close(index);
        })
    })
        
            layui.use('form', function() {
            var $ = layui.jquery,
                form = layui.form();
            form.render('select'); //刷新select选择框渲染
        });

	// 新增车位
    $(".addaddCrport").click(function(e) {
        console.log('获取元素111123123123123',$(".addaddCrport"));
        var index = layer.open({
            title: "新增车位",
            type: 1, 
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['600px', '265px'],
            content: $(".addCrportHtml").html()
        });
    
        //取消添加地理片区
        $(".crportCancel").click(function() {
            layer.close(index);
        })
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
			form = layui.form();
		form.render('select'); //刷新select选择框渲染
	});


	// 3-7 表格中操作中的编辑楼层
	$(".sumFloor").click(function(e) {
		console.log('获取元素111123123123123',$(".sumFloor"));
		var index = layer.open({
			title: "编辑楼层",
			type: 1, 
			skin: 'layui-layer-demo', //样式类名
			anim: 2,
			scrollbar: false,
			area: ['400px', '353px'],
			content: $(".editFloorHtml").html()
		});

		//取消添加地理片区
		$(".cancelAdd").click(function() {
			layer.close(index);
		})
		layui.use('form', function() {
			var $ = layui.jquery,
				form = layui.form();
			form.render('select'); //刷新select选择框渲染
		});
	})
})