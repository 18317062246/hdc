var estate = function () { };

estate.estateNameDimBind = function (estObj) {
    $(estObj).autocomplete({
        minLength:1,
        source: function (request, response) {
            var typeCodeObj = $("#estateSearch").find('select[name="StrTypeCode"]'),
                typeCodeVal = $(typeCodeObj).val();

            if (!(typeCodeVal > 0) && typeCodeVal == 3) return;
            $.ajax({
                type: "POST",
                url: "/EstateManage/estate-list",
                dataType : 'json',
                contentType: "application/json;charset=utf-8",
                data: { SearchStrTypeCode: typeCodeVal, SearchTypeText: request.term },
                success: function (res) {
                    response($.map(res["Data"], function (item) {
                        if (typeCodeVal == 1) {
                            return { label: (item.EstateName + " " + item.DistrictName + " " + item.ZoneName), value: item.EstateName, EstID: item.EstateID }
                        } else if (typeCodeVal == 2) {
                            return { label: item.CertName, value: item.CertName, EstID: item.EstateID }
                        }
                    }));
                }
            });
        },
        select: function (event, ui) {
            $(event.target).attr("isselect", "true");
        }
    }).dblclick(function () {
        $(this).autocomplete("search");
    });
}

estate.SchoolNameDimBind = function (schoolObj) {
    $(schoolObj).autocomplete({
        minLength: 1,
        source: function (request, response) {
            $(".layui-form").find('input[name="SchoolID"]').val("");
            $.ajax({
                type: "POST",
                url: "/SchoolManage/dic-searchschool-list",
                dataType : 'json',
                contentType: "application/json;charset=utf-8",
                data: { index: 1,  SchoolNameM: request.term },
                success: function (res) {
                    var data = res["Data"];
                    response($.map(data, function (item) {
                        return { label: item.SchoolName, value: item.SchoolName, EstID: item.SchoolID }
                    }));
                }
            });
        },
        select: function (event, ui) {
            var tObjLineItem = $(event.target).parents(".group_box:eq(0)");
            var hidVal = $(tObjLineItem).find('input[name="SchoolID"]');
            $(event.target).attr("isselect", "true");
            $(this).parent().find('input[name="SchoolID"]:eq(0)').val(ui.item.EstID);
        }
    }).dblclick(function () {
        $(this).autocomplete("search");
    });
}
estate.btnSetDisStyle = function (lis) {
    var tx_box = lis || $(".estate_list_table");
    var chkSelt = $(tx_box).find('input[type="checkbox"]:checked.estateItem');
    if (chkSelt && chkSelt.length > 0) { } else {
        $(".estateItemAll").attr("checked", false);
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render("checkbox");
        });
    }
}

$(function () {
    var index = 1; //默认初始化当前第几页,可以不填默认为1  
    var pagecount = 0;
    var pagesize = 10;
    var tempTotalCount = 0;
    var searchFormD = {};
    var tempSeltD = {};

    // estate.estateNameDimBind('#estateSearch input[name="SearchTypeText"]');
    // estate.SchoolNameDimBind('#estateSearch input[name="SearchSchoolText"]');
    // //设置地理片区
    // var setRegionByDistrict = function (regionObj, id) {
    //     var data = {};
    //     var districtId = parseInt(id);
    //     if (!(districtId > 0)) {
    //         layer.msg("此项值无效，请刷新重试！", { icon: 2 });
    //         return;
    //     }
    //     $.ajax({
    //         type: "POST",
    //         url: "/DictionaryList/dic-regions-bydistrict",
    //         dataType : 'json',
    //         contentType: "application/json;charset=utf-8",
    //         data: { "districtId": districtId },
    //         success: function (data) {
    //             if (typeof data == "object") {
    //                 if (data.length > 0) {
    //
    //                     $(data).each(function (i, e) {
    //                         $(regionObj).append("<option value='" + (e.ZoneID || "") + "'>" + (e.ZoneName || "") + "</option>");
    //                     });
    //                     layui.use('form', function () {
    //                         var form = layui.form();
    //                         form.render("select");
    //                     });
    //                 }
    //
    //             } else {
    //                 layer.msg("获取片区错误:" + data, { icon: 2 });
    //             }
    //         },
    //         error: function () {
    //             layer.msg('获取片区,请求异常错误', { icon: 3 });
    //         }
    //     });
    // }
    //
    // //设置板块
    // var setSectionByDistrict = function (sectionObj, id) {
    //     var districtId = parseInt(id);
    //     if (!(districtId > 0)) {
    //         layer.msg("此项值无效，请刷新重试！", { icon: 2 });
    //         return;
    //     }
    //     $.ajax({
    //         type: "POST",
    //         url: "/DictionaryList/dic-section-bydistrict",
    //         dataType : 'json',
    //         contentType: "application/json;charset=utf-8",
    //         data: { "districtId": districtId },
    //         success: function (data) {
    //             if (typeof data == "object") {
    //                 if (data.length > 0) {
    //
    //                     $(data).each(function (i, e) {
    //                         $(sectionObj).append("<option value='" + (e.GscopeID || "") + "'>" + (e.GscopeName || "") + "</option>");
    //                     });
    //                     layui.use('form', function () {
    //                         var form = layui.form();
    //                         form.render("select");
    //                     });
    //                 }
    //             } else {
    //                 layer.msg("获取板块错误:" + res.Message, { icon: 2 });
    //             }
    //         },
    //         error: function () {
    //             layer.msg('获取板块,请求异常错误', { icon: 3 });
    //         }
    //     });
    // }
    //
    // //设置站点
    // var setStationByLine = function (stationObj, id) {
    //     var lineId = parseInt(id);
    //     if (!(lineId > 0)) {
    //         layer.msg("此项值无效，请刷新重试！", { icon: 2 });
    //         return;
    //     }
    //     $.ajax({
    //         type: "POST",
    //         url: "/DictionaryList/dic-siteload-byline",
    //         dataType : 'json',
    //         contentType: "application/json;charset=utf-8",
    //         data: { "lineId": lineId },
    //         success: function (data) {
    //             if (typeof data == "object") {
    //                 if (data.length > 0) {
    //                     $(data).each(function (i, e) {
    //                         $(stationObj).append("<option value='" + (e.StationID || "") + "'>" + (e.StationName || "") + "</option>");
    //                     });
    //                     layui.use('form', function () {
    //                         var form = layui.form();
    //                         form.render("select");
    //                     });
    //                 }
    //             } else {
    //                 layer.msg("获取站点错误:" + res.Message, { icon: 2 });
    //             }
    //         },
    //         error: function () {
    //             layer.msg('获取站点,请求异常错误', { icon: 3 });
    //         }
    //     });
    // }

    //数据加载
    var Estates = function (data) {
        // OpenLoading();
        $.ajax({
            type: "POST",
            url: "/estatemanage/searchEstate",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify(
                {
                    // "businessDistrictID": 0,
                    // "cityId": 0,
                    // "districtID": 0,
                    // "estateBusinessType": 0,
                    // "estateID": 0,
                    // "gscopeID": 0,
                    // "isBigEstate": true,
                    // "isHouseTypeImgLock": true,
                    // "isLock": true,
                    // "isPublic": true,
                    // "lineID": 0,
                    // "marketLevel": 0,
                    // "parentEstateID": 0,
                    // "schoolID": 0,
                    // "stationID": 0,
                    // "zoneID": 0,
                    "pageIndex": index,
                    "pageSize": pagesize
                }
            ),
            success: function (res) {
                if (res != null) {
                    $("tbody").empty();
                    let data = res.result.list;
                    if(data.length > 0)
                    {
                        $("#estateTmpl").tmpl(data).appendTo("#rows");
                        // $(".op-del").bind("click",delEstateItems);
                        layui.use('form', function () {
                            let form = layui.form();
                            form.render("checkbox");
                        });
                    }else{
                        let notHtml = "<tr><td colspan=" + ($("#estateTmpl").attr("length")) +">暂无数据</td></tr>";
                        $(notHtml).appendTo("#rows");
                    }
                    let totalCount = res.result.total;
                    pagecount = Math.ceil(totalCount / pagesize);
                    if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); };
                    if (tempTotalCount != totalCount) {
                        tempTotalCount = totalCount;
                        FyCSH(totalCount);
                    }
                    estate.btnSetDisStyle();
                }
                // CloseLoading();
            },
            error: function () {
                layer.msg('异常错误', { icon: 3 });
                // CloseLoading();
            }
        });
    }

    Estates();  
    //分页初始化
    // var FyCSH = function () {
    //     layui.use(['laypage', 'layer'], function () {
    //         var laypage = layui.laypage,
    //             layer = layui.layer;
    //
    //         laypage.render({
    //             elem: 'page',
    //             count: pagecount,
    //             theme: '#BC0000',
    //             limit: 10,
    //             layout: ['count', 'prev', 'page', 'next', 'limit', 'skip'],
    //             jump: function (obj, first) {
    //                 //得到了当前页，用于向服务端请求对应数据
    //                 var curr = obj.curr;
    //                 if (curr == index) {
    //                     return;
    //                 }
    //                 index = curr;
    //                 Estates();
    //             }
    //         });
    //     });
    // }
    var FyCSH = function () {
        layui.use(['laypage', 'layer'], function () {
            var laypage = layui.laypage,
                layer = layui.layer;
            laypage({
                cont: 'page',
                pages: pagecount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    //得到了当前页，用于向服务端请求对应数据
                    var curr = obj.curr;
                    if (curr == index) { return; } //阻止二次查询
                    index = curr;
                    Estates();
                }
            });
        });
    }

    //控件初始化 表单、菜单、分页组件等
    layui.use('element', function () {
        var element = layui.element();
    });

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        //地理片区事件
        form.on("select(searchDistrict)", function (data) {
            var formL = $(this).parents("form")[0] || $(); 
            var typeCodeVal = tempSeltD.TypeCode || 1;  //默认为地理片区1
            var typeCodeItem = $(formL).find("select[name='TypeCodeItem']")[0];
            if (data.value != tempSeltD.DistrictID) {
                if (data.value > 0) {
                    if (typeCodeVal == 2) {//判断是否为板块2 ，默认为地理片区1
                        $(typeCodeItem).html("<option value='all'>全部板块</opton>");
                        setSectionByDistrict(typeCodeItem, data.value);
                    }
                    else {
                        $(typeCodeItem).html("<option value='all'>全部地理片区</opton>");
                        setRegionByDistrict(typeCodeItem, data.value);
                    }
                } else {
                    if (typeCodeVal == 2) {
                        $(typeCodeItem).html("<option value='all'>全部板块</opton>");
                    } else {
                        $(typeCodeItem).html("<option value='all'>全部地理片区</opton>");
                    }
                }
            }
            tempSeltD.DistrictID = data.value;
            form.render("select");
        });
        //区域类别
        form.on("select(searchTypeCode)", function (data) {
            var formL = $(this).parents("form")[0] || $();
            var typeCodeItem = $(formL).find("select[name='TypeCodeItem']")[0];
            var districtVal = tempSeltD.DistrictID;
            if (data.value == 2 && data.value != tempSeltD.TypeCode) {
                $(typeCodeItem).html("<option value='all'>全部板块</opton>");
                if (districtVal > 0)
                    setSectionByDistrict(typeCodeItem, districtVal);
            } else if (data.value != tempSeltD.TypeCode) {
                $(typeCodeItem).html("<option value='all'>全部地理片区</opton>");
                if (districtVal > 0)
                    setRegionByDistrict(typeCodeItem, districtVal);
            }

            tempSeltD.TypeCode = data.value;
            form.render("select");
        });
        //搜索文本类型
        form.on("select(searchStrTypeCode)", function (data) {
            var formL = $(this).parents("form")[0] || $();
            var strTypeCode = data.value || 1;
            var searchTypeText = $(formL).find("input[name='StrTypeText']")[0];
            if (tempSeltD.SearchStrTypeCode != strTypeCode) {
                tempSeltD.SearchStrTypeCode = strTypeCode;
                $(searchTypeText).value = "";
            }
            tempSeltD.SearchStrTypeCode = strTypeCode;
            if (data.value == 2) {
                $(data.elem).parents(".layui-form:eq(0)")
                    .find('input[name="SearchTypeText"]:eq(0)')
                    .attr("placeholder", "请输入楼盘产证名");
            } else if(data.value == 3){
                $(data.elem).parents(".layui-form:eq(0)")
                    .find('input[name="SearchTypeText"]:eq(0)')
                    .attr("placeholder", "请输入地址");
            }else{
                $(data.elem).parents(".layui-form:eq(0)")
                    .find('input[name="SearchTypeText"]:eq(0)')
                    .attr("placeholder", "请输入楼盘名称");
            }
            form.render("select");
            form.render("input");
        });
        
        //地铁选择
        form.on("select(searchLineId)", function (data) {
            var formL = $(this).parents("form")[0] || $();
            var sectionItem = $(formL).find("select[name='StationId']")[0];
            if (data.value > 0) {
                if (data.value != tempSeltD.LineId) {
                    $(sectionItem).html("<option value='all'>全部站点</opton>");
                    setStationByLine(sectionItem, data.value);
                }
            } else {
                $(sectionItem).html("<option value='all'>全部站点</opton>");
            }
            tempSeltD.LineId = data.value;
            form.render("select");
        });

        ////一手楼盘/二手楼盘的选择
        //form.on("select(MLevelId)", function (data) {
        //    var formL = $(this).parents("form")[0] || $();
        //    var MLevelItem = data.value || all;
        //    //var MLevelItem = $(formL).find("select[name='StationId']")[0];
        //    if (data.val > 0) {
        //        if (tempSeltD.MarketLevel != MLevelItem) {
        //            tempSeltD.MarketLevel = MLevelItem;
        //        }
        //    }
        //    tempSeltD.MarketLevel = MLevelItem;
        //    form.render("select");
        //    form.render("input");
        //});

        //全选
        form.on('checkbox(estateChooseAll)', function (data) {
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });

        form.on("checkbox(estateItemSelt)", function (data) {
            estate.btnSetDisStyle();
        });

        form.on("radio(IsLockType)", function (data) {
            //pagezt = 0;
            var searchForm = $("#btn_lpSearch").parents('form')[0];
            index = 1;
            if (data.value == "true") {
                searchFormD.IsLock = true;
            } else if (data.value == "false") {
                searchFormD.IsLock = false;
            } else {
                searchFormD.IsLock = null;
            }
            Estates(searchFormD); 
        });

        form.on("checkbox(IsPublic)", function (data) {
            index = 1;
            if (data.elem.checked) {
                searchFormD.IsPublic = true;
            } else {
                searchFormD.IsPublic = false;
            }
            Estates(searchFormD);
        });
        
    });

    //一手楼盘转为二手楼盘
    $(".onechange").click(function (e) {
        var checkedS = $(".c-table .layui-form-checked").siblings("input.btnValue");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        }
        var marketleave;
        var estateIds = [];
        var flag;
        $.each(checkedS, function (i, e) {
            var item = $(e);
            marketleave = item.attr("marketleave");
            if (marketleave != 2) {
                flag = true;
                return false;
            }
             estateIds.push(item.attr("estateId"));
        });
        if (flag) {
            layer.msg('所选楼盘必须为一手代理楼盘!');
            return;
        }
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            layer.confirm('是否确定转为二手楼盘？', {
                btn: ['确定', '取消'] //按钮
            }, function (index) {
                if (estateIds.length > 0) {
                    OpenLoading();
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/estate-onechangetwo",
                        dataType : 'json',
                        contentType: "application/json;charset=utf-8",
                        data: JSON.stringify({ IdList: estateIds}),
                        contentType: 'application/json', 
                        success: function (res) {
							CloseLoading();
                            if (res.ResultNo == 0) {
                                layer.msg('成功', { icon: 1 });
                                Estates(searchFormD);
                            } else {
                                layer.msg('失败:' + res.Message, { icon: 2 });
                            }
                        },
                        error: function () {
                            layer.msg('未知错误', { icon: 3 });
                            CloseLoading();

                        }
                    });
                }
            }, function () {
                layer.close();
            });
        });
    });


    //转移区域
    $(".MoveData").click(function () {  
        var checkedS = $(".c-table .layui-form-checked").siblings("input.btnValue");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        } else {
            var districtId;
            var estateIds = [];
            var isRep;
            $.each(checkedS, function (i, e) {
                var item = $(e);
                if (i == 0) {
                    districtId = item.attr("districtId");
                } else if (districtId != item.attr("districtId")) {
                    isRep = true;
                    return false;
                } 
                estateIds[estateIds.length] = { name: "Ids", value: item.attr("estateId") };
            });
            if (isRep) { 
                layer.msg("所选楼盘必须在同一行政区！")
                return;
            }
            var moveIndex = layer.open({
                title: "转移区域",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['550px', '404px'],
                content: ("<div class='moveData_temp'>" + $(".MoveDataHtml").html() + "</div>")
            });
            dicItems.seltInit('.moveData_temp  select[name="ZoneID"]', "Zone", function (n, i) { return n.DistrictID == districtId; });
            dicItems.seltInit('.moveData_temp  select[name="GscopeID"]', "Gscope", function (n, i) { return n.DistrictID == districtId; });
            //动态加载后 重新渲染from控件
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render('select'); //刷新select选择框渲染 
                form.on("submit(movesubmit)", function (data) {
                    var data = $.merge(data.field || [],estateIds ||[]); 
                    OpenLoading();
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/estate-items-move",
                        dataType : 'json',
                        contentType: "application/json;charset=utf-8",
                        data: data ,
                        success: function (res) {
                            CloseLoading();
                            if (res.ResultNo == 0) {
                                layer.msg('转移成功', { icon: 1 });
                                layer.close(moveIndex);
                                Estates(searchFormD);
                            } else if (res.ResultNo == 2) {
                                layer.msg('转移失败.' + (res.Message ||""), { icon: 2 });
                            } else {
                                layer.msg('转移失败', { icon: 2 });
                            }
                        },
                        error: function () {
                            layer.msg('未知错误', { icon: 3 });
                            CloseLoading();
                        }
                    });
                    return false;
                });
            });

            //取消编辑
            //$(".cancelAdd").click(function () {
            //    layer.close(index);
            //})
            $(".moveCancel").click(function () {
                layer.close(moveIndex);
            });

        }

    })
    /*设置公共*/
    $(".setIsPublic").click(function () {
        var checkedS = $(".c-table .layui-form-checked").siblings("input.btnValue");
        var length = checkedS.length;
        if (length <= 0) {
            layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        } else {
            var districtId;
            var estateIds = [];
            $.each(checkedS, function (i, e) {
                var item = $(e);
                estateIds[estateIds.length] = { name: "Ids", value: item.attr("estateId") };
            });
             
            var isPublicIndex = layer.open({
                title: "设置公共盘",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['300px', '200px'],
                content: ("<div class='setIsPublicHtml_temp' style='text-align:center;'>" + $(".setIsPublicHtml").html() + "</div>")
            }); 
            //动态加载后 重新渲染from控件
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render("checkbox");
                form.on("submit(isPublicsubmit)", function (data) { 
                    var data = $.merge(data.field || [], estateIds || []);
                    OpenLoading();
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/estate-set-ispublic",
                        dataType : 'json',
                        contentType: "application/json;charset=utf-8",
                        data: data ,
                        success: function (res) {
                            CloseLoading();
                            if (res.ResultNo == 0) {
                                layer.msg('设置成功！', { icon: 1 });
                                layer.close(isPublicIndex);
                                Estates(searchFormD);
                            } else {
                                layer.msg('操作失败.' + (res.Message ||""), { icon: 2 });
                            }
                        },
                        error: function () {
                            layer.msg('异常错误!', { icon: 3 });
                            CloseLoading();
                        }
                    });
                    return false;
                });
            }); 
            $(".setIsPublicHtml_temp .isPublicCancel").click(function () {
                layer.close(isPublicIndex);
            });

        }

    })

    //删除楼盘
    var delEstateItems = function (e) {
        var estateId = $(this).attr("estateId");
        layer.confirm('确定要删除此条数据吗？', {
            btn: ['确认', '取消'] //按钮
        }, function () { 
            OpenLoading();
            if (estateId > 0) {
                $.ajax({
                    type: "POST",
                    url: "/EstateManage/estate-items-delete",
                    dataType : 'json',
                    contentType: "application/json;charset=utf-8",
                    data: { IdList: estateId },
                    success: function (res) {
                        CloseLoading();
                        if (res.ResultNo == 0) {
                            layer.msg('删除成功', { icon: 1 });
                            Estates(searchFormD);
                        } else {
                            layer.msg('删除失败:'+ res.Message, { icon: 2 });
                        }
                    },
                    error: function () {
                        layer.msg('未知错误', { icon: 3 });
                        CloseLoading();
                    }
                });
            } else {
                layer.msg('此楼盘信息错误，请刷新重试！', { icon: 3 });
            }
        }, function () {
            layer.close();
        });
    }

    //重置搜索
    $(".btn_lpReset").click(function () {

        $(".layui-elem-field select").val("all");
        $(".lpName").val("");
        $(".schoolName").val("");
        
        tempSeltD = {};
        $("#estateSearch")
            .find('input[name="SearchTypeText"]:eq(0)')
            .attr("placeholder", "请输入楼盘名称");
        $("#estateSearch")
            .find('input[name="SearchSchoolText"]:eq(0)')
            .attr("placeholder", "请输入学校名称");
        $("#estateSearch").find('select[name="TypeCodeItem"]:eq(0)')
            .html('<option value="all">全部地理片区</option>');
        //将原始select标签设置成默认后，重新渲染select 
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render('select');
        });
    })
    //搜索
    $("#btn_lpSearch").click(function () {
        pagezt = 0;
        index = 1;
        var field = {}
            , formElem = $(this).parents('form')[0] //获取当前所在的form元素，如果存在的话
            , fieldElem = $(formElem).find('input,select,textarea') //获取所有表单域
        layui.each(fieldElem, function (_, item) {
            if (!item.name) return;
            if (/^checkbox|radio$/.test(item.type) && !item.checked) return;
            field[item.name] = item.value;
        });

        var lockTypeField = $(".lockType").find("input[name='IsLock']:checked")[0];
        if (lockTypeField && lockTypeField.value == "true")
            field["IsLock"] = true;
        else if (lockTypeField && lockTypeField.value == "false")
            field["IsLock"] = false;
        var isPublic = $(".chkSeltBox").find("input[name='IsPublic']:checked")[0];
        if (isPublic && isPublic.value == "true") {
            field["IsPublic"] = true;
        } else {
            field["IsPublic"] = false;
        }
        searchFormD = $.extend(field,tempSeltD);
        Estates(searchFormD);
    });

    var importEstate = function (url) {

        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/EstateManage/import-estate-p",
            dataType : 'json',
            contentType: "application/json;charset=utf-8",
            data: { fileUrl: url },
            success: function (res) {
                var result = res.Result;
                if (res.ResultNo == 0) {
                    if (typeof result === "object" && result && result.ErrorData && result.ErrorData.length > 0) {
                        var data = result.ErrorData || [];
                        var tempt = $("<temp>").html($("#ImportEstateTableTD").html());
                        var tempItems = $("#ImportEstateItemTD");
                        $(tempItems).tmpl(data).appendTo(tempt.find("tbody"));
                        var errorIndex = layer.open({
                            title: "错误数据",
                            type: 1,
                            skin: 'layui-layer-demo', //样式类名
                            anim: 2,
                            btn: '关闭',
                            btnAlign: 'c',
                            scrollbar: "auto",
                            area: ['550px', '340px'],
                            content: ("<div class='importError_temp'>" + $(tempt).html() + "</div>")
                        });
                    } else {
                        layer.msg('导入成功！', { icon: 1 });
                    }
                } else {
                    layer.msg(reg.Message || "导入失败！", { icon: 2 });
                }
                CloseLoading();
            },
            error: function () {
                CloseLoading();
                layer.msg('未知错误', { icon: 3 }); 
            }
        });
    }
    // 初始化Web Uploader
    var uploader = WebUploader.create({

        // 选完文件后，是否自动上传。
        auto: true,

        // swf文件路径
        swf: '/Resource/js/swfUpload/Uploader.swf',

        // 文件接收服务端.
        server: "/EstateManage/import-estate-f",

        // 内部根据当前运行是创建，可能是input元素，也可能是flash.
        pick: '.filePicker',
        duplicate: true,

        fileSingleSizeLimit: 6 * 1024 * 1024,
        // 只允许选择图片文件。
        accept: {
            //title: 'Images',
            //extensions: 'jpg,jpeg,png',
            //mimeTypes: 'image/*'
            title: 'Files',
            extensions: 'xlsx,xls',
            mimeTypes: '.xlsx,.xls'
        }
    });
    //上传前之前
    uploader.on('uploadBeforeSend', function (file, data) {
        OpenLoading();
    });
    /*图片上传成功回调时间，会返回文件对象，以及自定义的json*/
    uploader.on('uploadSuccess', function (file, res) {

        /*如果是0，则上传失败*/
        if (res.ResultNo == "0") {
            var result = res.Result;  // true 数据不一致
            if (typeof result === "boolean" && result == true) {
                layer.confirm('导入数据存在与栋座总楼层不一致,确定导入吗？', {
                    btn: ['确认', '取消'] //按钮
                }, function () {
                    importEstate(res.Message);
                }, function () {
                    layer.close();
                });
            } else if (typeof result === "object" && result.ErrorData && result.ErrorData.length > 0) {
                var data = result.ErrorData || [];
                var tempt = $("<temp>").html($("#ImportEstateTableTD").html());
                var tempItems = $("#ImportEstateItemTD");
                $(tempItems).tmpl(data).appendTo(tempt.find("tbody"));
                var errorIndex = layer.open({
                    title: "错误数据",
                    type: 1,
                    skin: 'layui-layer-demo', //样式类名
                    anim: 2,
                    btn: '关闭',
                    btnAlign: 'c',
                    scrollbar: true,
                    maxmin: true,
                    area: ['750px', '350px'],
                    content: ("<div class='importError_temp'>" + $(tempt).html() + "</div>")
                });

            } else {
                layer.msg("导入成功！", { icon: 1 });
            }
        }
        else {
            layer.msg(res.Message || "导入失败！", { icon: 2 });

        }
        CloseLoading();
    });

    /*失败回调*/
    uploader.on('uploadError', function (file) {
        //调用layer弹窗事件layer.alert("xxxx")
        layer.msg("上传失败！请检查网络！", { icon: 3 });
        CloseLoading();
    });

    uploader.on('error', function (str) {
        layer.msg(str);
    });
    
});