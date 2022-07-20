

var pageIndex=1;
var pageSize=20;
var tempTotalCount = -1;

var tempCityID = "";
var tempDistrictID = "";
var tempWebDistrictID = "";
var tempShopDistrictID="";
var tempOfficeDistrictID="";


$(function () {
	listPageInit();

	verifyPagePermission("nav.hdc.estate-big.manager","无大盘权限");
	verifyButtonPermission("hdc.estate-big.manager.add");
	verifyButtonPermission("hdc.estate-big.manager.delete");

	queryCommunityInfoList(null, null, render);
	bindCity(false,440300,$("select[name='selectCity']")[0],true);
	$("#btnSearch").click(function () {
		pageIndex = 1;
		queryCommunityInfoList(null, null, render);
	})


	$("#btnReset").click(function () {
		pageIndex = 1;
		tempTotalCount = -1;
		clearSelect("reset");
		$("#communityName").val("");
	})

	$("#main-bottom-btns-del").click(function (e) {
		var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChoose");
		cbxButtonAjax(e.target, checked, function (item) {
			return parseInt(item.attr("estateId"));
		}, function (ids, callback) {
			ajaxDataResult($,"/bigestate/delete",{ "ids": ids},function (data) {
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
				console.log(data.data)
				data.data.unshift({estateID: '大盘ID',estateName: '大盘名称', districtName: '城区', businessZoneName: '地理片区', detailAddress: '大盘地址'});
				// 2. 如果需要调整顺序，请执行梳理函数
				var data = LAY_EXCEL.filterExportData(data.data, [
					'estateID',
					'estateName',
					'districtName',
					'businessZoneName',
					'detailAddress',
				]);

				LAY_EXCEL.exportExcel( {
					sheet1: data
				}, '大盘导出.xlsx', 'xlsx')
				callback();
			})
		})
	})
	

	layui.use('form', function(){
		var form = layui.form;

		form.on("select(selectCity)", function (data) {
			var isCheck= bindDistrict(true, data.value , null,$("select[name='selectDistrict']")[0]);
			bindWebDistrict(isCheck, data.value, null,$("select[name='selectWebDistrict']")[0]);
			bindShopDistrict(isCheck, data.value, null,$("select[name='selectShopDistrict']")[0]);
			bindOfficeDistrict(isCheck, data.value, null,$("select[name='selectOfficeDistrict']")[0]);

			bindGscope(true, isCheck?$("#selectDistrict").val():"", null,$("select[name='selectGscope']")[0]);
			bindBusinessZone(true, isCheck?$("#selectWebDistrict").val():"", null,$("select[name='selectZone']")[0]);
			bindShopZone(true, isCheck?$("#selectShopDistrict").val():"", null,$("select[name='selectShopZone']")[0]);
			bindOfficeZone(true, isCheck?$("#selectOfficeDistrict").val():"", null,$("select[name='selectOfficeZone']")[0]);
		});

		form.on("select(selectSearchStr)", function (data) {
			var name = $(data.elem).find('option:selected').text()
			$('#communityName').attr("placeholder", name)
		});


		form.on("select(selectDistrict)", function (data) {
			bindGscope(true, data.value, null,$("select[name='selectGscope']")[0]);
		});

		form.on("select(selectWebDistrict)", function (data) {
			bindBusinessZone(true, data.value, null,$("select[name='selectZone']")[0]);
		});

		form.on("select(selectShopDistrict)", function (data) {
			bindShopZone(true, data.value, null,$("select[name='selectShopZone']")[0]);
		});

		form.on("select(selectOfficeDistrict)", function (data) {
			bindOfficeZone(true, data.value, null,$("select[name='selectOfficeZone']")[0]);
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
			, limits:[20, 30, 40, 50]
			, layout:['count','limit','prev', 'page', 'next','skip']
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
		var cityID = $("#selectCity").val();
		var zoneID, gscopeID;
		zoneID = $("#selectZone").val();
		gscopeID = $("#selectGscope").val();
		var businessDistrictID=$("#selectWebDistrict").val();

		var selectShopDistrict=$("#selectShopDistrict").val();
		var selectShopZone=$("#selectShopZone").val();
		var selectOfficeDistrict=$("#selectOfficeDistrict").val();
		var selectOfficeZone=$("#selectOfficeZone").val();

		var communityName
		var detailAddress
		var certName

		var selectSearchStr=$('#selectSearchStr').val();
		if(selectSearchStr==="estateName"){
			communityName=$("#communityName").val();
		}
		if(selectSearchStr==="detailAddress"){
			detailAddress=$("#communityName").val();
		}
		if(selectSearchStr==="certName"){
			certName=$("#communityName").val();
		}
		ajaxPagingResult($, "/bigestate/info/list", {
			"pageIndex": pageIndex,
			"pageSize": pageSize,
			"districtID": districtID,
			"businessDistrictID":businessDistrictID,
			"zoneID": zoneID,
			"gscopeID": gscopeID,
			"shopDistrictID":selectShopDistrict,
			"shopZoneID":selectShopZone,
			"officeDistrictID":selectOfficeDistrict,
			"officeZoneID":selectOfficeZone,
			"estateName": communityName,
			"detailAddress":detailAddress,
			"certName":certName,
			"cityId": cityID,

			"isBigEstate":true
		}, function (data) {
			callback(data);
		})
	}
}

var jump=function (obj,first,data) {
	pageIndex = obj.curr;
	pageSize = obj.limit
	queryCommunityInfoList(data,first, function (data) {
		$("#tdCommunityInfo").empty();
		if (data.data.length > 0) {
			$("#tdCommunityInfoTmpl").tmpl(data.data).appendTo("#tdCommunityInfo");
		} else {
			var notHtml = "<tr><td align='center' colspan=" + ($("#tdCommunityInfoTmpl").attr("length")) + ">暂无数据</td></tr>";
			$(notHtml).appendTo("#tdCommunityInfo");
		}
		layui.use('form', function () {
			var form = layui.form;
			form.render("checkbox");
		});
		verifyAPermission("hdc.estate-big.manager.edit","无编辑权限");
		verifyAPermission("nav.hdc.estate.frame","无楼盘框架权限");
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




		