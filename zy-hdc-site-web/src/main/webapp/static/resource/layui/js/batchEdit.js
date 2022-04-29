// 1-7 详情弹层
$(".editFloor").click(function(e) {
	var index = layer.open({
		title: "15号楼1单元",
		type: 1, 
		skin: 'layui-layer-demo', //样式类名
		anim: 2,
		scrollbar: false,
		area: ['1300px', '450px'],
		content: $(".BatchEditHtml").html()
	});
    // 1-8 编辑弹层
$(".sumFloor").click(function(e) {
    console.log('获取元素111123123123123',$(".sumFloor"));
	var index = layer.open({
		title: "15号楼1单元",
		type: 1, 
		skin: 'layui-layer-demo', //样式类名
		anim: 2,
		scrollbar: false,
		area: ['640px', '400px'],
		content: $(".BatchEditHtmlTwo").html()
	});

	//取消添加地理片区
	$(".cancelAdd").click(function() {
		layer.close(index);
	})
})
	
		layui.use('form', function() {
		var $ = layui.jquery,
			form = layui.form();
		form.render('select'); //刷新select选择框渲染
	});

	
    //取消添加地理片区
	$(".cancelAdd").click(function() {
		layer.close(index);
	})
})

// // 1-8 编辑弹层
// $(".sumFloor").click(function(e) {
//     console.log('获取元素111123123123123',$(".sumFloor"));
// 	var index = layer.open({
// 		title: "15号楼1单元",
// 		type: 1, 
// 		skin: 'layui-layer-demo', //样式类名
// 		anim: 2,
// 		scrollbar: false,
// 		area: ['640px', '400px'],
// 		content: $(".BatchEditHtmlTwo").html()
// 	});

// 	//取消添加地理片区
// 	$(".cancelAdd").click(function() {
// 		layer.close(index);
// 	})
// })
	
// 		layui.use('form', function() {
// 		var $ = layui.jquery,
// 			form = layui.form();
// 		form.render('select'); //刷新select选择框渲染
// 	});

// 1-9 编辑弹层
$(".sumFloorTwo").click(function(e) {
	var index = layer.open({
		title: "15号楼1单元",
		type: 1, 
		skin: 'layui-layer-demo', //样式类名
		anim: 2,
		scrollbar: false,
		area: ['600px', '380px'],
		content: $(".BatchEditHtmlThree").html()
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
// console.log('执行',$(".batchBtn-two"));

// <!-- 第四个 1.12楼盘字典-楼盘图片-查看大图--> 
$(".housePic").click(function(e) {
	$('.housePicHtml').toggle()
	// 	var mySwiper = new Swiper ('.swiper', {
	// 	direction: 'horizontal', // 垂直切换选项
	// 	loop: true, // 循环模式选项
				
	// 	// 如果需要分页器
	// 	pagination: {
	// 	  el: '.swiper-pagination',
	// 	},
				
	// 	// 如果需要前进后退按钮
	// 	navigation: {
	// 	  nextEl: '.swiper-button-next',
	// 	  prevEl: '.swiper-button-prev',
	// 	},
				
	// 	// 如果需要滚动条
	// 	scrollbar: {
	// 	  el: '.swiper-scrollbar',
	// 	},
	//   }) 
	var swiper = new Swiper(".mySwiper", {
		spaceBetween: 10,
		slidesPerView: 4,
		freeMode: true,
		watchSlidesProgress: true,
	  });
	  var swiper2 = new Swiper(".mySwiper2", {
		spaceBetween: 10,
		navigation: {
		  nextEl: ".swiper-button-next",
		  prevEl: ".swiper-button-prev",
		},
		thumbs: {
		  swiper: swiper,
		},
	  });
	$(".close").click(function(e) {
		$('.housePicHtml').hide()
})  

})

var swiper = new Swiper(".mySwiper", {
	spaceBetween: 10,
	slidesPerView: 4,
	freeMode: true,
	watchSlidesProgress: true,
  });
  var swiper2 = new Swiper(".mySwiper2", {
	spaceBetween: 10,
	navigation: {
	  nextEl: ".swiper-button-next",
	  prevEl: ".swiper-button-prev",
	},
	thumbs: {
	  swiper: swiper,
	},
  });