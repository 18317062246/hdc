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
layui.use('element', function(){
	var element = layui.element;
	
	//一些事件监听
	// element.on('tab(demo)', function(data){
	//   console.log(data);
	// });
  });
		