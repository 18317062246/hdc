// 新增栋座
$(".main-bottom-btns-add").click(function(e) {
    console.log('获取元素111123123123123',$(".main-bottom-btns-add"));
	var index = layer.open({
		title: "新增栋座",
		type: 1, 
		skin: 'layui-layer-demo', //样式类名
		anim: 2,
		scrollbar: false,
		area: ['780px', '535px'],
		content: $(".addBuildingHtml").html(),
		shade: [0.8, '#393D49']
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

//批量编辑
$(".main-bottom-btns-edit").click(function(e) {
    console.log('获取元素111123123123123',$(".main-bottom-btns-edit"));
	var index = layer.open({
		title: "编辑栋座",
		type: 1, 
		skin: 'layui-layer-demo', //样式类名
		anim: 2,
		scrollbar: false,
		area: ['400px', '353px'],
		content: $(".batchEditHtml").html()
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
				form = layui.form();
			form.render('select'); //刷新select选择框渲染
		});
	})
})
console.log(888,$('.sumFloor'));
console.log(9999,$('.tableEdit'));
