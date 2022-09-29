var locationSelect2 = new LocationSelect2(true);
$(function () {

/*	window.onresize = resetWidth;
	resetWidth();*/
    verifypermissions.verifyPagePermission("nav.hdc.estate-big.manager","无大盘权限");
    verifypermissions.verifyButtonPermission("hdc.estate-big.manager.add");
    verifypermissions.verifyButtonPermission("hdc.estate-big.manager.delete");
	bindEstateName($("#communityNameSelect"),true,null,null,1,true);
	queryCommunityInfoList(null, null, renderCommunityInfoList);

	locationSelect2.bindCity(false,440300,true);
/*	locationSelect.listInit()
	locationSelect.bindCity(false,440300,true);*/
	$("#btnSearch").click(function () {
		pageIndex = 1;
		queryCommunityInfoList(null, null, renderCommunityInfoList);
	})


	$("#btnReset").click(function () {
		pageIndex = 1;
		tempTotalCount = -1;
		locationSelect2.clearSelectAll()
		//locationSelect.clearSelectAll();
		$("#communityName").val("");
		$("#communityNameSelect").empty();
		$("#communityNameSelect").append('<option></option>');
		queryCommunityInfoList(null, null, renderCommunityInfoList);
	})

	$("#main-bottom-btns-del").click(function (e) {
		var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChoose");
		cbxButtonAjax(e.target, checked, function (item) {
			return parseInt(item.attr("estateId"));
		}, function (ids, callback) {
			ajaxDataResult($,"/estateframe/delete",{ "ids": ids},function (data) {
				callback();
				deleteflag=true;
				queryCommunityInfoList(null, null, renderCommunityInfoList);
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
		locationSelect2.listen()
		//locationSelect.listen()

		form.on("select(selectSearchStr)", function (data) {
			var name = $(data.elem).find('option:selected').text()
			$('#communityName').attr("placeholder", name)

			if(name==="大盘名称"){
				$('#communityName').css("display","none");
				$('#communityNameDiv').css("display","block");
			}
			else{
				$('#communityName').css("display","block");
				$('#communityNameDiv').css("display","none");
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



function resetWidth() {
	var width=$(window).width()-$('.el-aside').width()-parseInt($('.main-bottom').css('margin-left').replace('px',''))-parseInt($('.main-bottom').css('margin-right').replace('px',''));
	$('.bigestateTableDiv').css("width",width+"px");
	$('.bigestateTableDiv').css("overflow-x","auto");
}

var renderCommunityInfoList=function (data) {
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
			, limits:[10,20, 30, 40, 50]
			, layout:['count','limit','prev', 'page', 'next','skip']
			, jump: function (obj, first) {
				jumpCommunityInfoList(obj,first,data);
			}
		});
	});
	//resetWidth();
}


var queryCommunityInfoList= function (data,first,callback) {
	if(first===true){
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
			communityName=$("#communityNameSelect").val();
		}
		if(selectSearchStr==="detailAddress"){
			detailAddress=$("#communityName").val();
		}
		if(selectSearchStr==="certName"){
			certName=$("#communityName").val();
		}
		ajaxPagingResult($, "/estateframe/info/list", {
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

var jumpCommunityInfoList=function (obj, first, data) {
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
        verifypermissions.verifyAPermission("hdc.estate-big.manager.edit","无编辑权限");
        verifypermissions.verifyAPermission("nav.hdc.estate.frame","无楼盘框架权限");
		jumpcheck(first, data,queryCommunityInfoList,renderCommunityInfoList);
	});
}





		