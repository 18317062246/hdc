//控件初始化 表单、菜单、分页组件等
layui.use('element', function() {
	var element = layui.element();
});

//分页初始化
layui.use(['laypage', 'layer'], function() {
	var laypage = layui.laypage,
		layer = layui.layer;

	laypage({
		cont: 'page',
		pages: 10,
		skin: '#BC0000'
	});
});

layui.use('form', function() {
	var $ = layui.jquery,
		form = layui.form();

	//全选
	form.on('checkbox(allChoose)', function(data) {
		var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
		child.each(function(index, item) {
			item.checked = data.elem.checked;
		});
		form.render('checkbox');
	});

});


	for(var i =2;i<=50;i++){
		$(".MetroSort").append("<option>"+i+"</option>")
	}


//新增/编辑
$(".AddData").click(function(e) {
	var index = layer.open({
		title: "新增地铁线路",
		type: 1,
		skin: 'layui-layer-demo', //样式类名
		anim: 2,
		scrollbar: false,
		area: ['450px', '300px'],
		content: $(".AddDataHtml").html()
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


//编辑
$(".EditData").click(function() {
	var length = $(".c-table .layui-form-checked").length;
	if(length <= 0) {
		layer.msg("请勾选一条数据！")
		return;
	} else if(length > 1) {
		layer.msg("每次只能编辑一条数据！")
		return;
	} else {

		var index = layer.open({
			title: "编辑地铁线路",
			type: 1,
			skin: 'layui-layer-demo', //样式类名
			anim: 2,
			scrollbar: false,
			area: ['450px', '300px'],
			content: $(".AddDataHtml").html()
		});

		//动态加载后 重新渲染from控件
		layui.use('form', function() {
			var $ = layui.jquery,
				form = layui.form();
			form.render('select'); //刷新select选择框渲染
		});

		//取消编辑
		$(".cancelAdd").click(function() {
			layer.close(index);
		})

	}

})

//删除信息
$(".DelData").click(function() {
	var length = $(".c-table .layui-form-checked").length;
	if(length <= 0) {
		layer.msg("请选择数据！")
		return;
	} else {
		layer.confirm('确定要删除勾选的数据吗？', {
			btn: ['确认', '取消'] //按钮
		}, function() {
			//执行删除逻辑。。。
			layer.msg('删除成功', { icon: 1 });
		}, function() {
			layer.close();
		});

	}

})