/// <reference path="../../lib/jquery.min.js" />
$(function () {

    var pagecount = "";
    var index = 1;/*初始化页码*/
    var pagezt = 0;
    var Editstate = 0;
    var StoreKeyID;
    var closeindex;
    var Sto_EstateIndex = 1;
    var StotextSt = 0;
    var SchoolSeletype = "md";
    var DistrictSearchName = "";
    var GscopeSearchName = "";
    var StoreSrarchName = "";
    var DataCount = 0;

    $(".layui-field-box a").eq(6).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    function StoreInfoLoab () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "store/searchStore",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify(
                {
                    "districtNameMatch": DistrictSearchName,
                    "gscopeNameMatch": GscopeSearchName,
                    "pageIndex": index,
                    "pageSize": 10,
                    "storeNameMatch": StoreSrarchName
                }
            ),
            success: function (res) {
                if (res != null) {
                    if (res.message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $(".StoreInfo").empty();
                    let data = res.result.list;
                    if (data.length > 0) {
                        $("#StoreLoadtmp").tmpl(data).appendTo(".StoreInfo");
                        $(".op-del").bind("click", StoreDele);
                        $(".op-edit").bind("click", StoreEdit);
                        $(".LookDetails").bind("click", LookDetails)

                    } else {
                        let notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo(".StoreInfo");
                    }
                    pagecount = Math.ceil(res.result.total / 10);
                    DataCount = res.result.total;
                    if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); };
                    if (pagezt == 0) {
                        FyCSH();
                    }
                    CloseLoading();
                }
            },
            error: function () {
                layer.msg('加载失败', { icon: 2 });
            }
        });
    }
    StoreInfoLoab();

    /*搜索门店*/
    $(".btn-SearchShcool").click(function () {
        pagezt = 0;
        index = 1
        if (SchoolSeletype == "md") {
            DistrictSearchName = "";
            GscopeSearchName = "";
            StoreSrarchName = $(".storename").val();
            StoreInfoLoab();
        }
        if (SchoolSeletype == "bk") {
            DistrictSearchName = "";
            StoreSrarchName = "";
            GscopeSearchName = $(".storename").val();
            StoreInfoLoab();
        }
        if (SchoolSeletype == "xzq") {
            StoreSrarchName = "";
            GscopeSearchName = "";
            DistrictSearchName = $(".storename").val();
            StoreInfoLoab();
        }

    });

    /*门店新增*/
    function StoreAdd (StoreModelJson) {
        $.ajax({
            type: "POST",
            url: "store/addStation",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: StoreModelJson,
            success: function (res) {
                if (res.resultNo == 0) {
                    layer.msg('新增门店成功', { icon: 1 });
                    Sto_EstateIndex = 1;
                    layer.close(closeindex);
                    StoreInfoLoab();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg("新增门店出错", { icon: 3 });
            }
        });
    }

    /*门店删除*/
    function DeleteStore(StoreID) {
        $.ajax({
            type: "POST",
            url: "store/deleteStore",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "storeId": StoreID }),
            success: function (res) {
                if (res.result > 0) {
                    layer.msg('删除成功', { icon: 1 });
                    StoreInfoLoab();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg("删除门店出错", { icon: 3 });
            }
        });
    }

    /*设置板块*/
    function GscopeSelect (sectionItem, id) {
        $(sectionItem).empty();
        $.ajax({
            type: "POST",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            url: "block/getGScopeByDistrictId",
            data: JSON.stringify(
                {
                    "districtID": id
                }
            ),
            success: function (res) {
                if (res != null) {
                    let data = res.result;
                    if (data.length > 0) {
                        $(sectionItem).append("<option value='all'>请选择板块</option>");
                        $(data).each(function (index, value) {
                            if (data[index].districtID == id) {
                                $(sectionItem).append("<option value='" + (data[index].gscopeID || "") + "'>" + (data[index].gscopeName || "") + "</option>");
                            }
                        });
                        layui.use('form', function () {
                            let form = layui.form();
                            form.render("select");
                        })
                    }
                }
            },
            error: function () {
                layer.msg('加载失败', { icon: 2 });
            }
        });
    }

    /*根据门店ID查询出门店信息*/
    function GetStoreInfoByID(StoreID) {
        OpenLoading();
        Sto_EstateIndex = 1;
        $.ajax({
            type: "POST",
            url: "store/getStoreById",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "storeId": StoreID }),
            success: function (res) {
                if (res != null) {
                    if (res.resultNo != 0) {
                        layer.msg(res.message, { icon: 3 });
                        CloseLoading();
                        return;
                    }
                    let obj = res.result;
                    $(".StoreName").val(obj.storeName);
                    $(".StoreTEL").val(obj.storeTEL);
                    $(".Longitudes").val(obj.longitudes);
                    $(".Latitudes").val(obj.latitudes);
                    $(".StoreAddress").val(obj.storeAddress);
                    $(".StorInfo").val(obj.storeInfo);
                    $(".StoreHonor").val(obj.storeHonor);
                    $('.Status').val(obj.status);
                    $('.CentaBoxSwitch').val(obj.centaBoxSwitch == 1 ? "true" : "false");
                    $(".DIsName").find("input").val(obj.districtName);
                    $(".Disnames").val(obj.districtID);
                    $(".StoreID").val(StoreID);
                    $(".CreateTime").val(obj.createTime);
                    $(".UpdateTime").val(obj.updateTime);
                    $(".StoName").text(obj.storeName);
                    $(".StorePhone").text(obj.storeTEL);
                    $(".District").text(obj.districtName);
                    $(".Gscope").text(obj.gscopeName);
                    $(".StoreLongitudes").text(obj.longitudes);
                    $(".StoreLatitudes").text(obj.latitudes);
                    $(".StoAddress").text(obj.storeAddress);
                    $('.StoStatus').text(obj.status == "0" ? "营运" : obj.status == "1" ? "休眠" : obj.status == "1" ? "撤铺" : "");
                    $('.StoCentaBoxSwitch').text(obj.centaBoxSwitch == 1 ? "开启" :"关闭");
                    (obj.storeInfo != null ? $(".StoreIntroduce").text(obj.storeInfo) : $(".StoreIntroduce").text("暂无简介"));
                    (obj.StoreHonor != null ? $(".Stohonor").text(obj.storeHonor) : $(".Stohonor").text("暂无荣誉"));

                    if (obj.houseList.length > 0) {
                        var EsName = obj.houseList[0].estateName + "　";
                    } else {
                        $(".Estate").text("暂无主营小区");
                    }
                    if (obj.storeInfo != null) {
                        $(".num_jj").eq(1).text((500 - obj.storeInfo.length));
                    }
                    if (obj.storeHonor != null) {
                        $(".num_ry").eq(1).text((500 - obj.storeHonor.length));
                    }

                    if (obj.houseList.length > 0) {
                        $(".item-group .EsName").eq(1).attr("isselect", "true");
                        $(".item-group .EsName").eq(1).val(obj.houseList[0].estateName);
                        $(".item-group .EsName").next().val(obj.houseList[0].estateID)
                        for (var i = 1; i < obj.houseList.length; i++) {
                            Sto_EstateIndex += 1;
                            $(".layui-layer-page .StoreText").parent().parent().append('<div>' +
                                '<input isselect="true" type="text" filters="fromDrop" placeholder="请输入小区名称.." value="' + obj.HouseList[i].EstateName + '" autocomplete="off" class="layui-input StoreText">' +
                                '<input type="hidden" name="HouseIdList" value="' + obj.HouseList[i].EstateID + '" autocomplete="off" class="layui-input StoreIDList">' +
                                '<span class="layui-btn item-operate   item-del"><i class="layui-icon">&#x1006;</i></span></div>');
                            EsName += obj.houseList[i].estateName + "　";
                        }
                        $(".Estate").text(EsName);

                        $(".StoreText").keyup(function () {
                            if ($(this).val() == "") {
                                $(this).next().val("0")
                            }
                        });
                    }

                    // var formL = $(".GsID").parents("form")[0] || $();
                    // var sectionItem = $(formL).find("select[name='GscopeID']")[0];
                    // var Gscopefo = sysParam.Gscope;
                    // $(Gscopefo).each(function (e, i) { if (obj.DistrictID == i.DistrictID) { $(sectionItem).append("<option value='" + (i.GscopeID || "") + "'>" + (i.GscopeName || "") + "</option>"); } });

                    $(".GsName").find("input").val(obj.gscopeName);
                    $(".GsID").val(obj.gscopeID);
                    layui.use('form', function () {
                        var form = layui.form();
                        form.render("select");
                    })
                    CloseLoading();
                } else {
                    layer.msg("门店数据加载失败", { icon: 2 });
                }
            },
            error: function () {

            }
        });
    }
    /*修改门店信息*/
    function StoreInfoEdit (UpdateStoreModel) {
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-updatestore",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: UpdateStoreModel,
            success: function (res) {
                if (res.resultNo == "0") {
                    layer.msg("修改成功", { icon: 1 });
                    layer.close(closeindex);
                    Sto_EstateIndex = 1;
                    StoreInfoLoab();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            }
        });
    }
    /*检查门店是否存在*/
    function checkStoreName(storeName, storeId) {
        $.ajax({
            type: "POST",
            url: "store/checkStoreName",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify({ "storeName": storeName, "storeId": storeId }),
            success: function (res) {
                if (res.result) {
                    layer.msg("该门店已经存在", { icon: 2 });
                }
            },
            error: function () {
                layer.msg("门店异常", { icon: 3 });
            }
        });
    }


    /*分页初始化*/
    function FyCSH() {
        pagezt = 1;
        layui.use(['laypage', 'layer'], function () {
            var laypage = layui.laypage,
                layer = layui.layer;
            laypage({
                cont: 'page',
                pages: pagecount,
                skin: '#BC0000',
                jump: function (obj, first) {
                    /*得到了当前页，用于向服务端请求对应数据*/
                    let curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    StoreInfoLoab();
                    $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据");
                }
            });
        });
    }

    var esname;
    /*修改弹窗*/
    function StoreEdit() {
        Editstate = 1;
        StoreKeyID = $(this).attr("keyid");
        var index = layer.open({
            title: "编辑门店",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['1000px', '570px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() }
        });
        textareaStatistics(".StorInfo", 500);
        textareaStatistics(".StoreHonor", 500);
        GetStoreInfoByID(StoreKeyID);

        $(".StoreText").autocomplete({
            source: function (request, response) {
                request["SearchTypeText"] = $(this).attr("term");
                request["PageSize"] = 101;
                $.ajax({
                    type: "POST",
                    url: "/EstateManage/estate-list",
                    dataType: "json",
                    contentType: "application/json;charset=utf-8",
                    data: request,
                    success: function (res) {
                        response($.map(res["Data"], function (item) {
                            return { label: item.EstateName + "-" + item.DistrictName, value: item.EstateName, EstID: item.EstateID }
                        }));
                    }
                });
            },
            select: function (event, ui) {
                $(event.target).attr("isselect", "true");
                $(this).next().val(ui.item.EstID);
                Sto_EstateIndex += 1;
            }
        });

        $(".item-addVillage").click(function () {
            Sto_EstateIndex += 1;
            $(this).parent().parent().append('<div><input type="text"   placeholder="请输入小区名称.." filters="fromDrop" autocomplete="off" class="layui-input StoreText"> <input type="hidden" value="0" name="HouseList" autocomplete="off" class="layui-input StoreIDList"> <span class="layui-btn item-operate   item-del"><i class="layui-icon">&#x1006;</i></span></div>');

            $(".StoreText").autocomplete({
                source: function (request, response) {
                    request["SearchTypeText"] = $(this).attr("term");
                    request["PageSize"] = 101;
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/estate-list",
                        dataType: "json",
                        contentType: "application/json;charset=utf-8",
                        data: request,
                        success: function (res) {
                            response($.map(res["Data"], function (item) {
                                return { label: item.EstateName + "-" + item.DistrictName, value: item.EstateName, EstID: item.EstateID }
                            }));
                        }
                    });
                },
                select: function (event, ui) {
                    $(event.target).attr("isselect", "true")
                    $(this).next().val(ui.item.EstID);
                    esname = ui.item.EstID;
                },
                close: function (event, ui) {
                    var seleThis = $(this);
                    var sObj = $(this).parent().siblings();
                    sObj.each(function (i, exv) {
                        var cObj = $(exv).find("input[type='hidden']").val();
                        if (cObj == esname) {
                            layer.msg("已经存相同小区楼盘", { icon: 2 });
                            $(seleThis).val("")
                            /*$(this).find('input[type="hidden"]').val("");*/
                        }
                    });
                }
            });
            $(".StoreText").keyup(function () {
                if ($(this).val() == "") {
                    $(this).next().val("0")
                }
            });
        })
        if (StotextSt == 0) {
            $(".StoreText").keyup(function () {
                if ($(this).val() == "") {
                    $(this).next().val("0")
                }
                StotextSt = 1;
            });
        }

        $(".layui-layer-content").on("click", ".item-del", function () {
            Sto_EstateIndex -= 1;
            layer.close($(this).prev().prev().attr("tipsid"))
            $(this).parent().remove();
        })

        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render('select'); /*刷新select选择框渲染*/
        });
        closeindex = index;
        /*取消添加门店*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        });
    }

    /*门店--新增弹窗*/
    $(".AddData").click(function (e) {
        $(".AddDataHtml .layui-form-item").find("input[type='text']").val("");
        Editstate = 2;
        Sto_EstateIndex = 1;
        var index = layer.open({
            title: "新增门店",
            type: 1,
            skin: 'layui-layer-demo', /*样式类名*/
            anim: 2,
            scrollbar: false,
            area: ['1000px', '570px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() }
        });
        $(".StorInfo").eq(1).val("");
        $(".StoreHonor").eq(1).val("");

        $(".StoreText").autocomplete({
            source: function (request, response) {
                request["SearchTypeText"] = $(this).attr("term");
                request["PageSize"] = 101;
                $.ajax({
                    type: "POST",
                    url: "/EstateManage/estate-list",
                    dataType: "json",
                    contentType: "application/json;charset=utf-8",
                    data: request,
                    success: function (res) {
                        var obj = res["Data"];
                        response($.map(res["Data"], function (item) {
                            return { label: item.EstateName + "-" + item.DistrictName, value: item.EstateName, EstID: item.EstateID }
                        }));
                    }
                });
            },
            select: function (event, ui) {
                $(event.target).attr("isselect", "true")
                $(this).next().val(ui.item.EstID);
                Sto_EstateIndex += 1;
            }
        });

        $(".item-addVillage").click(function () {
            Sto_EstateIndex += 1;
            $(this).parent().parent().append('<div><input type="text"  filters="fromDrop"  placeholder="请输入小区名称.."  autocomplete="off" class="layui-input StoreText"> <input type="hidden" value="0"  name="HouseList" autocomplete="off" class="layui-input StoreIDList"><span class="layui-btn item-operate   item-del"><i class="layui-icon">&#x1006;</i></span></div>');
            $(".StoreText").autocomplete({
                source: function (request, response) {
                    request["SearchTypeText"] = $(this).attr("term");
                    request["PageSize"] = 101;
                    $.ajax({
                        type: "POST",
                        url: "/EstateManage/estate-list",
                        dataType: "json",
                        contentType: "application/json;charset=utf-8",
                        data: request,
                        success: function (res) {
                            var obj = res["Data"];
                            response($.map(res["Data"], function (item) {
                                return { label: item.EstateName + "-" + item.DistrictName, value: item.EstateName, EstID: item.EstateID }
                            }));
                        }
                    });
                },
                select: function (event, ui) {
                    $(event.target).attr("isselect", "true")
                    $(this).next().val(ui.item.EstID);
                    esname = ui.item.EstID;
                },
                close: function (event, ui) {
                    var seleThis = $(this);
                    var sObj = $(this).parent().siblings();
                    sObj.each(function (i, exv) {
                        var cObj = $(exv).find("input[type='hidden']").val();
                        if (cObj == esname) {
                            layer.msg("已经存相同小区楼盘", { icon: 2 });
                            $(seleThis).val("")
                            /*$(this).find('input[type="hidden"]').val("");*/
                        }
                    });
                }
            });

            $(".StoreText").keyup(function () {
                if ($(this).val() == "") {
                    $(this).next().val("0")
                }
            });
        });

        if (StotextSt == 0) {
            $(".StoreText").keyup(function () {
                if ($(this).val() == "") {
                    $(this).next().val("0")
                }
                StotextSt = 1;
            });
        }

        $(".layui-layer-content").on("click", ".item-del", function () {
            Sto_EstateIndex -= 1;
            layer.close($(this).prev().prev().attr("tipsid"))
            $(this).parent().remove();
        })
        //ie8下打开新增弹窗时候，需要手动把select还原下
        $(".layui-layer-page .Disnames,.layui-layer-page .GsID").val("all");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render('select');
        });


        closeindex = index;
        /*检查门店是否存在*/
        $(".StoreName").eq(1).blur(function () {
            checkStoreName($(".StoreName").eq(1).val(), 0);
        });

        /*取消添加门店*/
        $(".cancelAdd").click(function () {
            layer.close(index);
        });
        textareaStatistics(".StorInfo", 500);
        textareaStatistics(".StoreHonor", 500);
    });

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        form.render('select');


        /*新增-修改获取值*/
        form.on('submit(go)', function (data) {
            var Model = data.field;
            let fields = data.aFields;
            if (Editstate == 1) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    /*修改*/
                    var EstateModel = new Array();
                    for (var i = 1; i <= Sto_EstateIndex; i++) {
                        EstateModel.push({
                            EstateID: $(".addText").find('input[type="hidden"]').eq(i).val(),
                            EstateName: $(".addText").find('input[type="text"]').eq(i).val()
                        });
                    };
                    Model.push({
                        name: "estate_StoreModel",
                        value: JSON.stringify(EstateModel)
                    })
                    StoreInfoEdit(Model);
                }, function () {
                    layer.close();
                });

            } else if (Editstate == 2) {
                /*门店新增*/
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    var EstateModel = new Array();
                    for (var i = 1; i <= Sto_EstateIndex; i++) {
                        EstateModel.push({
                            EstateID: $(".addText").find('input[type="hidden"]').eq(i).val(),
                            EstateName: $(".addText").find('input[type="text"]').eq(i).val()
                        });
                    };
                    Model.push({
                        name: "estate_StoreModel",
                        value: JSON.stringify(EstateModel)
                    })
                    StoreAdd(Model);
                }, function () {
                    layer.close();
                });

            }
        });

        /*行政区下拉事件*/
        form.on('select(DiName)', function (data) {
            var formL = $(this).parents("form")[0] || $();
            var sectionItem = $(formL).find("select[name='GscopeID']")[0];
            GscopeSelect(sectionItem, data.value);
        });
    });

    /*门店 删除数据*/
    var StoreDele = function () {
        StoreKeyID = $(this).attr("keyid");
        layer.confirm('确定要删除此条数据吗？', {
            btn: ['确认', '取消']
        }, function () {
            /*执行删除逻辑*/
            DeleteStore(StoreKeyID);
        }, function () {
            layer.close();
        });
    }

    /*查看门店详情*/
    var LookDetails = function () {
        StoreKeyID = $(this).attr("keyid");
        var index = layer.open({
            title: "查看门店详情",
            type: 1,
            skin: 'layui-layer-demo', /*样式类名*/
            anim: 2,
            scrollbar: false,
            area: ['760px', '460px'],
            content: $(".LookDetailHtml").html()
        });
        GetStoreInfoByID(StoreKeyID);

        /*关闭弹窗*/
        $(".closeLayer").click(function () {
            layer.close(index);
        })
    }
    /* //门店下拉搜索自动填充
     $(".storename").autocomplete({
         source: function (request, response) {
             request["storeName"] = $(this).attr("term");
             request["index"] = 1;
             request["pageSize"] = 9999;
             $.ajax({
                 type: "POST",
                 url: "/DictionaryList/dic-storeinfoload",
                 data: request,
                 success: function (res) {
                     var obj = res["Data"];
                     response($.map(res["Data"], function (item) {
                         return { label: item.StoreName, value: item.EstateName }
                     }));
                 }
             });
         },
         select: function (event, ui) {
             $(event.target).attr("isselect", "true");
         }
     });*/

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        form.render('select');

        /*门店搜索条件下拉*/
        form.on('select(SelectMd)', function (data) {
            SchoolSeletype = data.value;
            if (SchoolSeletype == "xzq") {
                $(".storename").attr("placeholder", "请输入行政区");
            } else if (SchoolSeletype == "bk") {
                $(".storename").attr("placeholder", "请输入板块");
            } else {
                $(".storename").attr("placeholder", "请输入门店");
            }
        });
    });
});