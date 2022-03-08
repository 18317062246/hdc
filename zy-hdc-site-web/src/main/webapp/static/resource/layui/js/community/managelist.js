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

	form.on("select(selectDistrict)", function (data) {
		console.log(data.value);

		$.ajax({
			type: "POST",
			url: "/DictionaryList/dic-regions-bydistrict",
			data: { "districtId": districtId },
			success: function (data) {
				if (typeof data == "object") {
					if (data.length > 0) {


					}

				} else {
					layer.msg("获取片区错误:" + data, { icon: 2 });
				}
			},
			error: function () {
				layer.msg('获取片区,请求异常错误', { icon: 3 });
			}
		});
	});


  });

		