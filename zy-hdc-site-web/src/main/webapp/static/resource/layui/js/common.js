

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
