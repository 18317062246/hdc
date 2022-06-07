var pageIndex=1;
var pageSize=20;
var tempTotalCount = -1;
var tempSelectCity="-1";
var tempSelectDistrict="-1";
var tempSelectRegionSectionChange="region";
$(function () {
    var estateID = getQueryString("estateID");
    bindSelectCity();
    bindSelectPropertyUsage();
    queryEstateFrameInfoList(null, null, render);
    $("#btnSearch").click(function () {
        pageIndex = 1;
        queryEstateFrameInfoList(null, null, render);
    })

    $("#addBtn").click(function () {
        window.open("/estateframe/manage/edit?bigestateID="+estateID);
    })

    $("#btnReset").click(function () {

        tempSelectCity = "-1";
        tempSelectDistrict = "-1";
        tempSelectRegionSectionChange = "region";
        clearSelect("reset");
        $("#communityName").val("");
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
            var request={ "pageIndex": 1, "pageSize": 100,"cityID": selectCity.value};
            ajaxPagingResult($,"/dictionary/district/list",request,function (data) {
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
                var request={ "pageIndex": 1, "pageSize": 100,"cityID": selectCity.value,"districtID": selectDistrict.value};
                ajaxPagingResult($,"/dictionary/businessZone/list",request,function (data) {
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
                var request={ "pageIndex": 1, "pageSize": 100,"districtID": selectDistrict.value};
                ajaxPagingResult($,"/dictionary/gscope/list",request,function (data) {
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
                var request={ "pageIndex": 1, "pageSize": 100,"districtID": data.value};
                ajaxPagingResult($,"/dictionary/businessZone/list",request,function (data) {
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
                var request={ "pageIndex": 1, "pageSize": 100,"districtID": data.value};
                ajaxPagingResult($,"/dictionary/gscope/list",request,function (data) {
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

    });
})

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
        var regionSectionChange = $("#selectRegionSectionChange").val();
        if (regionSectionChange == "region") {
            zoneID = $("#selectRegionSection").val();
        } else {
            gscopeID = $("#selectRegionSection").val();
        }
        var communityName = $("#communityName").val();
        var propertyUsageID = $("#selectPropertyUsage").val();
        var request={
            "pageIndex": pageIndex,
            "pageSize": pageSize,
            "districtID": districtID,
            "zoneID": zoneID,
            "gscopeID": gscopeID,
            "estateName": communityName,
            "cityId": cityID,
            "propertyUsageID": propertyUsageID,
            "parentEstateID":estateID,
            "isBigEstate":false
        };
        var lockID = $("#selectLock").val();
        if(lockID!='-1'){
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

var bindSelectPropertyUsage=function () {
    var request={enumName: "PropertyUsage", isShow: true};
    ajaxPagingResult($,"/dictionary/enumitem/list",request,function (data) {
        var selectPropertyUsage =$("select[name='selectPropertyUsage']")[0];
        $(selectPropertyUsage).html("<option value='-1'>物业类型</opton>");
        $(data.data).each(function (i, e) {
            $(selectPropertyUsage).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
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
    var selectLock =$("select[name='selectLock']")[0];
    var selectPropertyUsage =$("select[name='selectPropertyUsage']")[0];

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
        selectLock.value="-1";
        selectPropertyUsage.value="-1";
        $("#selectDistrict option:gt(0)").remove();
        $("#selectRegionSection option:gt(0)").remove();
        //$("#selectCity option:gt(0)").remove();
        $(selectRegionSection).html("<option value='-1'>地理片区</opton>");
        //$("#selectLock option:gt(0)").remove();
        //$("#selectPropertyUsage option:gt(0)").remove();
        tempSelectCity="-1";
        tempSelectDistrict="-1";
        tempSelectRegionSectionChange="region";
    }
    layui.use('form', function () {
        var form = layui.form;
        form.render("select");
    });
}