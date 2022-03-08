//分页初始化
layui.use(['laypage', 'layer'], function() {
	var laypage = layui.laypage,
		layer = layui.layer;

	laypage.render({
		elem: 'page' //注意，这里的 test1 是 ID，不用加 # 号
		,count: 50 //数据总数，从服务端得到
	});
});
layui.use('form', function(){
	var form = layui.form;

	form.on("select(selectCity)", function (data) {
		alert(data);
	});
  });

		