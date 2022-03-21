

var pageIndex=1;
var pageSize=5;
var tempTotalCount = -1;
var tempSelectCity="-1";
var tempSelectDistrict="-1";
var tempSelectRegionSectionChange="region";
$(function () {
	queryCommunityInfoList(null, null, render);
	bindSelectCity();
	$("#btnSearch").click(function () {
		pageIndex = 1;
		queryCommunityInfoList(null, null, render);
	})

	$("#btnReset").click(function () {
		pageIndex = 1;
		tempTotalCount = -1;
		tempSelectCity = "-1";
		tempSelectDistrict = "-1";
		tempSelectRegionSectionChange = "region";
		clearSelect("reset");
		$("#communityName").val("");
	})

	$("#main-bottom-btns-del").click(function (e) {
		var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChoose");
		cbxButtonAjax(e.target, checked, function (item) {
			return item.attr("estateId");
		}, function (ids, callback) {
			ajaxDataResult($,"/community/delete",{ "estateIds": ids},function (data) {
				callback();
				queryCommunityInfoList(null, null, render);
			})
		})
	})

	$("#main-bottom-btns-export").click(function (e) {
		buttonAjax(e.target, function (callback) {
			var tempPageIndex=pageIndex;
			var temPageSize=pageSize;
			pageIndex=1;
			pageSize=100000;
			queryCommunityInfoList(null,null,function (data) {

				pageIndex=tempPageIndex;
				pageSize=temPageSize;

				callback();
			})
		})
	})


	layui.use('form', function(){
		var form = layui.form;
		form.on("select(selectCity)", function (data) {
			var $ = layui.jquery;
			var selectCity =$("select[name='selectCity']")[0];
			if(tempSelectCity==selectCity.value) {
				return;
			}
			else {
				tempSelectCity = selectCity.value;
			}
			if(data.value=="-1"){
				clearSelect("selectCity");
				return;
			}
			ajaxPagingResult($,"/dictionary/district/list",{ "cityID": selectCity.value },function (data) {
				var selectDistrict =$("select[name='selectDistrict']")[0];
				$(selectDistrict).html("<option value='-1'>行政区</opton>");
				$(data.data).each(function (i, e) {
					$(selectDistrict).append("<option value='" + e.districtID + "'>" +e.districtName + "</option>");
				});
				layui.use('form', function () {
					var form = layui.form;
					form.render("select");
				});
			})
		});

		form.on("select(selectRegionSectionChange)", function (data) {
			var $ = layui.jquery;
			var selectDistrict =$("select[name='selectDistrict']")[0];
			if(tempSelectRegionSectionChange==data.value) {
				return;
			}
			else {
				tempSelectRegionSectionChange = data.value;
			}
			if(selectDistrict.value=="-1"){
				return;
			}
			if(data.value=="region"){
				ajaxPagingResult($,"/dictionary/businessZone/list",{ "districtID": selectDistrict.value },function (data) {
					var selectRegionSection =$("select[name='selectRegionSection']")[0];
					$(selectRegionSection).html("<option value='-1'>地理片区</opton>");
					$(data.data).each(function (i, e) {
						$(selectRegionSection).append("<option value='" + e.zoneID + "'>" +e.zoneName + "</option>");
					});
					layui.use('form', function () {
						var form = layui.form;
						form.render("select");
					});
				})
			}
			else{
				ajaxPagingResult($,"/dictionary/gscope/list",{ "districtID": data.value },function (data) {
					var selectRegionSection =$("select[name='selectRegionSection']")[0];
					$(selectRegionSection).html("<option value='-1'>板块</opton>");
					$(data.data).each(function (i, e) {
						$(selectRegionSection).append("<option value='" + e.gscopeID + "'>" +e.gscopeName + "</option>");
					});
					layui.use('form', function () {
						var form = layui.form;
						form.render("select");
					});
				})
			}
		});

		form.on("select(selectDistrict)", function (data) {
			var $ = layui.jquery;
			var selectRegionSectionChange =$("select[name='selectRegionSectionChange']")[0];
			if(tempSelectDistrict==data.value) {
				return;
			}
			else {
				tempSelectDistrict = data.value;
			}

			if(data.value=="-1"){
				clearSelect("selectDistrict");
				return;
			}
			if(selectRegionSectionChange.value=="region"){
				ajaxPagingResult($,"/dictionary/businessZone/list",{ "districtID": data.value },function (data) {
					var selectRegionSection =$("select[name='selectRegionSection']")[0];
					$(selectRegionSection).html("<option value='-1'>地理片区</opton>");
					$(data.data).each(function (i, e) {
						$(selectRegionSection).append("<option value='" + e.zoneID + "'>" +e.zoneName + "</option>");
					});
					layui.use('form', function () {
						var form = layui.form;
						form.render("select");
					});
				})
			}
			else{
				ajaxPagingResult($,"/dictionary/gscope/list",{ "districtID": data.value },function (data) {
					var selectRegionSection =$("select[name='selectRegionSection']")[0];
					$(selectRegionSection).html("<option value='-1'>板块</opton>");
					$(data.data).each(function (i, e) {
						$(selectRegionSection).append("<option value='" + e.gscopeID + "'>" +e.gscopeName + "</option>");
					});
					layui.use('form', function () {
						var form = layui.form;
						form.render("select");
					});
				})
			}

		});

		form.on('checkbox(cbxChooseAll)', function (data) {
			var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
			child.each(function (index, item) {
				item.checked = data.elem.checked;
			});
			form.render('checkbox');
		});
	});
})

var bindSelectCity=function(){
	ajaxPagingResult($,"/dictionary/city/list",null,function (data) {
		var selectCity =$("select[name='selectCity']")[0];
		$(selectCity).html("<option value='-1'>城市</opton>");
		$(data.data).each(function (i, e) {
			$(selectCity).append("<option value='" + e.cityID + "'>" +e.cityName + "</option>");
		});
		layui.use('form', function () {
			var form = layui.form;
			form.render("select");
		});
	})
}

var clearSelect=function(obj){
	var selectCity =$("select[name='selectCity']")[0];
	var selectDistrict =$("select[name='selectDistrict']")[0];
	var selectRegionSectionChange =$("select[name='selectRegionSectionChange']")[0];
	var selectRegionSection =$("select[name='selectRegionSection']")[0];

	if(obj=="selectCity"){
		selectDistrict.value="-1";
		selectRegionSection.value="-1";
        $("#selectDistrict option:gt(0)").remove();
        $("#selectRegionSection option:gt(0)").remove();
        tempSelectCity="-1";
        tempSelectDistrict="-1";

	}
	if(obj=="selectDistrict"){
		selectRegionSection.value="-1";
        $("#selectRegionSection option:gt(0)").remove();
	}
	if(obj=="reset"){
		selectDistrict.value="-1";
		selectRegionSection.value="-1";
		selectCity.value="-1";
		selectRegionSectionChange.value="region";
        $("#selectDistrict option:gt(0)").remove();
        $("#selectRegionSection option:gt(0)").remove();
        $("#selectCity option:gt(0)").remove();
        $(selectRegionSection).html("<option value='-1'>地理片区</opton>");
        tempSelectCity="-1";
        tempSelectDistrict="-1";
        tempSelectRegionSectionChange="region";
	}
	layui.use('form', function () {
		var form = layui.form;
		form.render("select");
	});
}

var buttonAjax=function(target,callbackAjax){
	layui.use('form', function () {
		var $ = layui.jquery,
			form = layui.form;
		layer.confirm('确定'+$(target).text()+'吗？', {
			btn: ['确定', '取消'] //按钮
		}, function (index) {
			callbackAjax(function () {
				layer.msg('成功', { icon: 1 });
				layer.close();
			});
		}, function () {
			layer.close();
		});
	});
}

var cbxButtonAjax=function (target,checked,callbackArray,callbackAjax) {
	var length = checked.length;
	if (length <= 0) {
		layer.msg("请选择数据(最少勾选一条数据)！")
		return;
	}
	var ids = [];
	$.each(checked, function (i, e) {
		var item = $(e);
		ids.push(callbackArray(item));
	});
	layui.use('form', function () {
		var $ = layui.jquery,
			form = layui.form;
		layer.confirm('确定'+$(target).text()+'吗？', {
			btn: ['确定', '取消'] //按钮
		}, function (index) {
			callbackAjax(ids,function () {
				layer.msg('成功', { icon: 1 });
				layer.close();
			});
		}, function () {
			layer.close();
		});
	});
}

var render=function (data) {
	var laypage = layui.laypage;
	layui.use(['laypage'], function () {
		laypage.render({
			elem: 'page' //注意，这里的 test1 是 ID，不用加 # 号
			, count: data.totalCount //数据总数，从服务端得到
			, limit: pageSize
			, last: '末页'
			, curr:pageIndex
			, first: '首页'
			, prev: '上一页'
			, next: '下一页'
			, jump: function (obj, first) {
				jump(obj,first,data);
			}
		});
	});
}


var queryCommunityInfoList= function (data,first,callback) {
	if(first==true){
		callback(data);
	}
	else{
		console.log("first " + first);
		var $ = layui.jquery;
		var districtID = $("#selectDistrict").val();
		var zoneID, gscopeID;
		var regionSectionChange = $("#selectRegionSectionChange").val();
		if (regionSectionChange == "region") {
			zoneID = $("#selectRegionSection").val();
		} else {
			gscopeID = $("#selectRegionSection").val();
		}
		var communityName = $("#communityName").val();
		ajaxPagingResult($, "/community/info/list", {
			"pageIndex": pageIndex,
			"pageSize": pageSize,
			"districtID": districtID,
			"zoneID": zoneID,
			"gscopeID": gscopeID,
			"communityName": communityName
		}, function (data) {
			callback(data);
		})
	}
}

var jump=function (obj,first,data) {
	pageIndex = obj.curr;
	pageSize = obj.limit
	queryCommunityInfoList(data,first, function (data) {
		if (data.data.length > 0) {
			$("#tdCommunityInfo").empty();
			$("#tdCommunityInfoTmpl").tmpl(data.data).appendTo("#tdCommunityInfo");
		} else {
			var notHtml = "<tr><td align='center' colspan=" + ($("#tdCommunityInfoTmpl").attr("length")) + ">暂无数据</td></tr>";
			$(notHtml).appendTo("#tdCommunityInfo");
		}
		layui.use('form', function () {
			var form = layui.form;
			form.render("checkbox");
		});
		check(first,data);
	});
}

var check=function (first,data) {
	console.log("数量对比 " + (tempTotalCount - data.totalCount));
	if ((tempTotalCount - data.totalCount) == 0) {
		console.log("数量无变化 " + tempTotalCount + " " + data.totalCount);
	} else {
		if (first != true) {
			console.log("数量有变化 " + tempTotalCount + " " + data.totalCount);
			queryCommunityInfoList(null,null, render);
		} else {
			console.log("数量有变化但第一次 " + tempTotalCount + " " + data.totalCount);
		}
		tempTotalCount = data.totalCount;
	}
}


var ajaxDataResult=function($,url,data,callback){
	OpenLoading();
	$.ajax({
		type: "POST",
		url: url,
		data:  JSON.stringify(data),
		contentType: "application/json",
		success: function (data) {
			console.log(data);
			if(data.resultNo==0) {
				callback(data);
			}
			else{
				layer.msg("请求错误:" + data.message, { icon: 2 });
			}
			CloseLoading();
		},
		error: function () {
			layer.msg("请求错误:"+ data.message, { icon: 2 });
			CloseLoading();
		}
	});
}

var ajaxPagingResult=function($,url,data,callback){
	OpenLoading();
	$.ajax({
		type: "POST",
		url: url,
		data:  JSON.stringify(data),
		contentType: "application/json",
		success: function (data) {
			console.log(data);
			if(data!=null) {
				callback(data);
			}
			else{
				layer.msg("请求错误:" + data.message, { icon: 2 });
			}
			CloseLoading();
		},
		error: function () {
			layer.msg("请求错误:"+ data.message, { icon: 2 });
			CloseLoading();
		}
	});
}




		