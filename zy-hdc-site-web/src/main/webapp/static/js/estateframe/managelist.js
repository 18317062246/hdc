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

    verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    var estateID = getQueryString("estateID");
    bindCity(false,440300,$("select[name='selectCity']")[0],true);
    bindSelectPropertyUsage();
    queryEstateFrameInfoList(null, null, render);
    $("#btnSearch").click(function () {
        pageIndex = 1;
        queryEstateFrameInfoList(null, null, render);
    })

    $("#addBtn").click(function () {
        if(estateID==null){
            window.open("/hdc/estateframe/manage/edit");
        }
        else{
            window.open("/hdc/estateframe/manage/edit?bigestateID="+estateID);
        }


    })

    $("#btnReset").click(function () {
        $("#selectLock").val("");
        $("#selectPropertyUsage").val("");
        clearSelect("reset");

    })

    $("#export").click(function (e) {
        buttonAjax(e.target, function (callback) {
            var tempPageIndex=pageIndex;
            var temPageSize=pageSize;
            pageIndex=1;
            pageSize=100000;
            queryEstateFrameInfoList(null,null,function (data) {
                pageIndex=tempPageIndex;
                pageSize=temPageSize;
                console.log(data.data)
                data.data.unshift({estateID: '楼盘ID',estateName: '楼盘名称', districtName: '城区', businessZoneName: '地理片区', detailAddress: '楼盘地址'});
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
                }, '楼盘框架导出.xlsx', 'xlsx')
                callback();
            })
        })
    })

    layui.use('upload', function() {
        var upload = layui.upload;
        //执行实例
        var uploadInst = upload.render({
            elem: '#import' //绑定元素
            , url: '' //上传接口
            , auto: false
            , accept: 'file'
            , choose: function (obj) {// 选择文件回调
                importExcel(obj, {
                    'id111': 'A'
                    , 'username222': 'B'
                },function (request) {
                    ajaxDataResult($,"/estateframe/estate/import",{"estatePos":request},function (data) {
                        layer.msg('成功', { icon: 1 });
                    })
                });
            }
        });

    });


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
    });
})

var bindSingleGscope = function (districtID,gscopeObj) {
    var request = {"pageIndex": 1, "pageSize": 100, "districtID": districtID};
    ajaxPagingResult($, "/dictionary/gscope/list", request, function (data) {
        $(gscopeObj).html("<option value=''>板块</opton>");
        console.log($(gscopeObj));
        $(data.data).each(function (i, e) {
            $(gscopeObj).append("<option value='" + e.gscopeID + "'>" + e.gscopeName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindSingleBusinessZone = function (webDistrictID,zoneObj) {
    var request = {"pageIndex": 1, "pageSize": 100, "businessDistrictID": webDistrictID};
    ajaxPagingResult($, "/dictionary/businessZone/list", request, function (data) {
        $(zoneObj).html("<option value=''>地理片区</opton>");
        $(data.data).each(function (i, e) {
            $(zoneObj).append("<option value='" + e.zoneID + "'>" + e.zoneName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var transfer=function (e) {
    var index = layer.open({
        title: "转移楼盘信息",
        type: 1,
        skin: 'layui-layer-transferHtml', //样式类名
        anim: 2,
        scrollbar: false,
        area: ['600px', '285px'],
        content: $(".transferHtml").html(),
        shade: [0.8, '#393D49'],
    });

    $("#closeBtn").click(function () {
        layer.close(index);
    })
    var districtID = $(e).attr("districtid");
    var businessDistrictID = $(e).attr("businessDistrictID");
    var estateID = $(e).attr("estateID");

    bindSingleGscope(districtID,$('#selectSingleGscope'))
    bindSingleBusinessZone(businessDistrictID,$('#selectSingleZone'))
    layui.use('form', function () {
        var form = layui.form;
        form.render("select");
    });
    $("#saveBtn").click(function () {
        buttonAjax(this.target,  function (callback) {
            ajaxDataResult($,"/estateframe/transfer",{
                "gscopeID": $('#selectSingleGscope').val(),
                "ids": [
                    estateID
                ],
                "zoneID": $('#selectSingleZone').val()
            },function (data) {
                callback();
                queryEstateFrameInfoList(null, null, render);
                layer.close(index);
            })
        })
    })
}
var del=function (obj){
    var estateID = $(obj).attr("estateID");
    var ids=[];
    ids.push(estateID);
    buttonAjax(obj.target,  function (callback) {
        ajaxDataResult($,"/bigestate/delete",{ "ids": ids},function (data) {
            callback();
            queryEstateFrameInfoList(null, null, render);
        })
    })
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
            , limits:[20, 30, 40, 50]
            , layout:['count','limit','prev', 'page', 'next','skip']
            , jump: function (obj, first) {
                jump(obj,first,data);
            }
        });
    });
}


var queryEstateFrameInfoList= function (data,first,callback) {
    if(first==true){
        callback(data);
    }
    else{
        console.log("first " + first);
        var estateID = getQueryString("estateID");
        var $ = layui.jquery;
        var districtID = $("#selectDistrict").val();
        var cityID = $("#selectCity").val();
        var zoneID, gscopeID;
        zoneID = $("#selectZone").val();
        gscopeID = $("#selectGscope").val();

        var communityName = $("#communityName").val();
        var propertyUsageID = $("#selectPropertyUsage").val();

        var propertyUsages=[];
        if(!!propertyUsageID){
            propertyUsages.push(propertyUsageID)
        }

        var selectShopDistrict=$("#selectShopDistrict").val();
        var selectShopZone=$("#selectShopZone").val();
        var selectOfficeDistrict=$("#selectOfficeDistrict").val();
        var selectOfficeZone=$("#selectOfficeZone").val();

        var request={
            "pageIndex": pageIndex,
            "pageSize": pageSize,
            "districtID": districtID,
            "zoneID": zoneID,
            "gscopeID": gscopeID,
            "estateName": communityName,
            "cityId": cityID,
            "propertyUsageID": propertyUsageID,
            "propertyUsages":propertyUsages,
            "parentEstateID":estateID,
            "shopDistrictID":selectShopDistrict,
            "shopZoneID":selectShopZone,
            "officeDistrictID":selectOfficeDistrict,
            "officeZoneID":selectOfficeZone,
            "isBigEstate":false
        };
        var lockID = $("#selectLock").val();
        if(!!lockID){
            request["isLock"]=lockID;
        }

        ajaxPagingResult($, "/bigestate/info/list", request, function (data) {
            callback(data);
        })
    }
}

var jump=function (obj,first,data) {
    pageIndex = obj.curr;
    pageSize = obj.limit
    queryEstateFrameInfoList(data,first, function (data) {
        $("#tdEstateFrameInfo").empty();
        if (data.data.length > 0) {

            $("#tdEstateFrameInfoTmpl").tmpl(data.data).appendTo("#tdEstateFrameInfo");
        } else {
            var notHtml = "<tr><td align='center' colspan=" + ($("#tdEstateFrameInfoTmpl").attr("length")) + ">暂无数据</td></tr>";
            $(notHtml).appendTo("#tdEstateFrameInfo");
        }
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
            queryEstateFrameInfoList(null,null, render);
        } else {
            console.log("数量有变化但第一次 " + tempTotalCount + " " + data.totalCount);
        }
        tempTotalCount = data.totalCount;
    }
}



var bindSelectPropertyUsage=function () {
    var request={enumName: "PropertyUsage", isShow: true};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var selectPropertyUsage =$("select[name='selectPropertyUsage']")[0];
        $(selectPropertyUsage).html("<option value=''>物业类型</opton>");
        $(data.data).each(function (i, e) {
            $(selectPropertyUsage).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}


