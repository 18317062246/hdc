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

    layui.use('upload', function(){
        var upload = layui.upload;

        //执行实例
        var uploadInst = upload.render({
            elem: '#import' //绑定元素
            ,url: '' //上传接口
            ,auto: false
            ,accept: 'file'
            , choose: function (obj) {// 选择文件回调
                var files = obj.pushFile()
                var fileArr = Object.values(files)// 注意这里的数据需要是数组，所以需要转换一下
                // 用完就清理掉，避免多次选中相同文件时出现问题
                for (var index in files) {
                    if (files.hasOwnProperty(index)) {
                        delete files[index]
                    }
                }
                uploadExcel(fileArr) // 如果只需要最新选择的文件，可以这样写： uploadExcel([files.pop()])
            }
            ,done: function(res){
                //上传完毕回调
                layer.msg('成功', { icon: 1 });
            }
            ,error: function(){
                //请求异常回调
                layer.msg('失败', { icon: 2 });
            }
        });

        function uploadExcel(files){
            try {
                excel.importExcel(files, {
                    // 可以在读取数据的同时梳理数据
                    /*fields: {
                      'id': 'A'
                      , 'username': 'B'
                      , 'experience': 'C'
                      , 'sex': 'D'
                      , 'score': 'E'
                      , 'city': 'F'
                      , 'classify': 'G'
                      , 'wealth': 'H'
                      , 'sign': 'I'
                    }*/
                }, function (data, book) {
                    // data: {1: {sheet1: [{id: 1, name: 2}, {...}]}}// 工作表的数据对象
                    // book: {1: {Sheets: {}, Props: {}, ....}} // 工作表的整个原生对象，https://github.com/SheetJS/js-xlsx#workbook-object
                    // 也可以全部读取出来再进行数据梳理
                    /*        data = excel.filterImportData(data, {
                              'id': 'A'
                              , 'username': 'B'
                              , 'experience': 'C'
                              , 'sex': 'D'
                              , 'score': 'E'
                              , 'city': 'F'
                              , 'classify': 'G'
                              , 'wealth': 'H'
                              , 'sign': 'I'
                            })*/
                    // 如果不需要展示直接上传，可以再次 $.ajax() 将JSON数据通过 JSON.stringify() 处理后传递到后端即可
                    /**
                     * 2019-06-21 JeffreyWang 应群友需求，加一个单元格合并还原转换
                     * 思路：
                     * 1. 渲染时为每个cell加上唯一的ID，demo里边采用 table-export-文件索引-sheet名称-行索引-列索引
                     * 2. 根据 book[文件索引].Sheets[sheet名称]['!merge'] 参数，取左上角元素设置 colspan 以及 rowspan，并删除其他元素
                     */
                    layer.open({
                        title: '文件转换结果'
                        , area: ['799px', '399px']
                        , tipsMore: true
                        , content: laytpl($('#LAY-excel-export-ans').html()).render({data: data, files: files})
                        , success: function () {
                            element.render('tab')
                            layui.code({})
                            // 处理合并
                            for (var file_index in book) {
                                if (!book.hasOwnProperty(file_index)) {
                                    continue
                                }
                                // 遍历每个Sheet
                                for (var sheet_name in book[file_index].Sheets) {
                                    if (!book[file_index].Sheets.hasOwnProperty(sheet_name)) {
                                        continue
                                    }
                                    var sheetObj = book[file_index].Sheets[sheet_name]
                                    // 仅在有合并参数时进行操作
                                    if (!sheetObj['!merges']) {
                                        continue
                                    }
                                    // 遍历每个Sheet中每个 !merges
                                    for (var merge_index = 0; merge_index < sheetObj['!merges'].length; merge_index++) {
                                        var mergeObj = sheetObj['!merges'][merge_index]
                                        // 每个合并参数的 s.c 表示左上角单元格的列，s.r 表示左上角单元格的行，e.c 表示右下角单元格的列，e.r 表示右下角单元格的行，计算时注意 + 1
                                        $('#table-export-' + file_index + '-' + sheet_name + '-' + mergeObj.s.r + '-' + mergeObj.s.c)
                                            .prop('rowspan', mergeObj.e.r - mergeObj.s.r + 1)
                                            .prop('colspan', mergeObj.e.c - mergeObj.s.c + 1)
                                        for (var r = mergeObj.s.r; r <= mergeObj.e.r; r++) {
                                            for (var c = mergeObj.s.c; c <= mergeObj.e.c; c++) {
                                                // 排除左上角
                                                if (r === mergeObj.s.r && c === mergeObj.s.c) {
                                                    continue
                                                }
                                                $('#table-export-' + file_index + '-' + sheet_name + '-' + r + '-' + c).remove()
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    })
                })
            } catch (e) {
                layer.alert(e.message)
            }
        }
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