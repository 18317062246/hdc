/// <reference path="../../lib/jquery.min.js" />
$(function () {
    var ItemId;
    var UpEnumID;
    var zjscType = 0;
    var ItemIDlist = [];
    var closeindex;
    var EnumID = "";
    var Itemindex = 1;
    var HousTypeindex = 0;
    var InfoType = 0;
    var Common = function () {
        Itemindex = 1;
        ItemIDlist = [];
        HousTypeindex = 0;
        layersta = 0;
    };
    var layersta = 0;
    $(".layui-field-box a").eq(7).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    /*枚举*/
    var EnumGet = function () {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "enum/searchEnum",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify(
                {
                    "IsShow": true
                }
            ),
            success: function (res) {
                if (res.message != null) {
                    layui.use(['layer', 'form'], function () { layer.msg(res.message, { icon: 2 }); });
                    CloseLoading();
                    return;
                }
                $(".c-baseinfo").empty();
                $("#BaseInfo").tmpl(res.result).appendTo(".c-baseinfo");

                /*拿到全部枚举项*/
                $.ajax({
                    type: "POST",
                    url: "enum/searchEnumItem",
                    dataType: "json",
                    contentType: "application/json;charset=utf-8",
                    async: false,
                    data: JSON.stringify(
                        {
                            "isShow": true
                        }
                    ),
                    success: function (resItem) {
                        let ItemList = resItem.result;
                        /*枚举ID*/
                        $(ItemList).each(function (index, value) {
                            let enumID = value.enumID;
                            let enumName = value.enumName
                            ItemInfo(ItemList, enumID, enumName);
                        });
                    },
                    error: function () {
                        layer.msg('数据加载异常', { icon: 1 });
                    }
                });
                $(".btnOpBaseInfo").bind("click", BtnBaseinfo);
            },
            error: function () {
                layer.msg('数据加载异常', { icon: 1 });
            }
        });
    }
    //读取是否现在房型配置
    let IsShowRoomField = "true";
    EnumGet();
    function ItemInfo(data, id, EnumName) {
        /*枚举ID*/
        $(data).each(function (index, value) {
            if (data[index].enumID == id) {
                $("#BaseItem").tmpl(value).appendTo("#" + id + " .EnumItem");
            }

        });
        if (EnumName == "RoomNumber") {
            if (IsShowRoomField == "true") {
                $(".RoomNumber .EnumItem .xzzd").append('<span class=" editfx">选择字段</span>');
            }
            $(".acGroup span[EnumNameEn='RoomNumber']").attr("class", "layui-btn layui-btn-primary btnOpHouseType");
            $(".editfx").bind("click", editfx);
            $(".btnOpHouseType").bind("click", Housetype);
        }
        CloseLoading();
    }

    /*添加*/
    function AddBaseItem (modelList) {
        $.ajax({
            type: "POST",
            url: "enum/batchAddEnumItem",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify(
                {
                    "list": modelList
                }
            ),
            success: function (res) {
                if (res.result) {
                    layer.msg('新增成功', { icon: 1 });
                    $("#" + ItemId + " .EnumItem").empty();
                    EnumGet();
                    layer.close(closeindex);
                    Common();
                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('未知错误', { icon: 3 });
            }
        });
    }
    /*批量更新/删除*/
    var UpdateBaseItem = function (Modellistitem) {
        $.ajax({
            type: "POST",
            url: "enum/batchDeleteAndUpdateEnumItem",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: { "enumItemList": JSON.stringify(Modellistitem), "enumID": UpEnumID, "itemIdList": ItemIDlist },
            success: function (res) {
                if (res.result) {
                    layer.msg('提交成功', { icon: 1 });
                    $("#" + ItemId + " .EnumItem").empty();
                    Common();
                    EnumGet();
                    /*BaseInfoItem(ItemId);*/
                    layer.close(closeindex);

                } else {
                    layer.msg(res.message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('未知错误', { icon: 3 });
            }
        });
    }
    /*根据ID查询出数据*/
    var UpCount = 1;
    var BaseInfoItemByID = function (ItemIinfoID) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-enumitemgetbyid",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: { "enumIds": ItemIinfoID },
            success: function (res) {
                if (res.ResultNo < 0) {
                    layer.msg(res.message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                var obj = $.parseJSON(res);
                $(obj.Data).each(function (index, value) {
                    HousTypeindex += 1;
                    var Sequence = value.Sequence;
                    var ItemName = value.ItemName;
                    Itemindex += 1;
                    UpCount += 1;
                    var i = 1;
                    var housTypelist = $(".layui-layer-content").parent().parent().find(".HousTypeClass").prop("outerHTML");
                    var list = $(".layui-layer-content").parent().parent().find(".layitem-group-item").prop("outerHTML");

                    $(".layui-layer-content").parent().parent().find(".Sequence").last().attr("class", "layui-input Sequence " + value.ItemID + "");
                    $(".layui-layer-content").parent().parent().find(".ItemName").last().attr("class", "layui-input ItemName " + value.ItemID + "s");
                    $(".layui-layer-content").parent().parent().find(".EnumID").last().attr("class", "layui-input EnumID " + value.EnumID + "ID");
                    $(".layui-layer-content").parent().parent().find(".ItemID").last().attr("class", "layui-input ItemID " + value.EnumID + "ItemID");
                    $(".layui-layer-content").parent().parent().find(".UpTime").last().attr("class", "layui-input UpTime " + value.UpdateTime + "UpTime");

                    $(".layui-layer-content").parent().parent().find(".EnumID").last().attr("value", "" + value.EnumID + "");
                    $(".layui-layer-content").parent().parent().find(".ItemID").last().attr("value", "" + value.ItemID + "");
                    $(".layui-layer-content").parent().parent().find(".UpTime").last().attr("value", "" + value.UpdateTime + "");

                    $(".layui-layer-content .item-operate").last().html("<i class='layui-icon'>&#x1006;</i>").attr("isAdd", "flase");
                    $(".item-operate").last().attr("KeyItemId", value.ItemID);

                    /*房型*/
                    if (InfoType > 0) {
                        let Itvalue = "";
                        if (InfoType > 0) {
                            if (value.ItemValue != null && value.ItemValue.length >= 3) {
                                Itvalue = value.ItemValue.substring(0, value.ItemValue.length - 2);
                            } else if (value.ItemValue != null && value.ItemValue.length >= 2) {
                                Itvalue = value.ItemValue.substring(0, value.ItemValue.length - 1);
                            }
                            if (value.ItemValue == null) {
                                Itvalue = "1室";
                            }
                            /*
                            = >  < 
                            select赋值*/
                            $(".layui-layer-content").find(".ItemValue").eq(index).val(Itvalue);
                            $(".layui-layer-content").find(".ItemValueInput").last().val(value.ItemValue);
                            $(".layui-layer-content").find(".ItValue").find("input").last().val(Itvalue);

                            /*室*/
                            if (value.ItemValue != null) {
                                $(".layui-layer-content .HousValue").eq(index).val(value.ItemValue.substring(1));
                                $(".layui-layer-content .HousTypeClass").find(".HoValue").find("input").last().val(value.ItemValue.substring(1));
                            }

                        }

                        $(".layui-layer-page  .item-operate").parent().parent().append(housTypelist);

                    } else {
                        $(".layui-layer-page  .item-operate").parent().parent().append(list);
                    }
                    $(" ." + value.ItemID + "").val(Sequence);
                    $(" ." + value.ItemID + "s").val(ItemName);
                    $(" ." + value.EnumID + "ID").val(value.EnumID);
                    $(" ." + value.ItemID + "ID").val(value.ItemID);
                });
                $(".layui-layer-content").parent().parent().find(".layitem-group-item").last().remove();

                /*ID列表*/
                $(".item-operate").click(function () {
                    ItemIDlist.push($(this).attr("KeyItemId"))
                });
                layui.use('form', function () {
                    let form = layui.form();
                    form.render("select");
                });
                CloseLoading();
            },
            error: function () {
                Common();
            }
        });
    }
    /*检查枚举项是否存在*/
    function checkBaseName (EnumID, ItemName) {
        $.ajax({
            type: "POST",
            url: "enum/checkEnumItemName",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: JSON.stringify(
                {
                    "enumId": EnumID,
                    "enumItemId": 0,
                    "enumItemName": ItemName
                }
            ),
            success: function (res) {
                if (res.result) {
                    layer.msg("该枚举项名已存在", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
                Common();
            }
        });
    }

    var Itnamelist = "";

    var list = "";
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        /*新增更新提交*/
        form.on('submit(go)', function (data) {
            if (zjscType == 1) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    /*更新*/
                    let j = 1;
                    let array = new Array();
                    for (let i = 0; i < Itemindex; i++) {
                        array.push({
                            sequence: $(".layui-layer-page .Sequence").eq(i).val(),
                            itemName: $(".layui-layer-page .ItemName").eq(i).val(),
                            EnumID: $(".layui-layer-page .EnumID").eq(i).val(),
                            ItemID: $(".layui-layer-page .ItemID").eq(i).val(),
                            UpdateTime: $(".layui-layer-page .UpTime").eq(i).val()
                        });
                        j++
                        if (j == Itemindex) {
                            break;
                        }
                    }
                    UpdateBaseItem(array);
                }, function () {
                    layer.close();
                });

            } else if (zjscType == 2) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    /*新增*/
                    let array = new Array();
                    for (let i = 0; i < Itemindex; i++) {
                        array.push({
                            sequence: $(".layui-layer-page .Sequence").eq(i).val(),
                            itemName: $(".layui-layer-page .ItemName").eq(i).val()
                        });
                    }
                    AddBaseItem(array);
                }, function () {
                    layer.close();
                })
            }
        });

        /*房型新增更新提交*/
        form.on('submit(HuosTypego)', function (data) {
            if (InfoType > 0) {

                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    /*编辑*/
                    var arrayHousType = new Array();
                    for (var i = 0; i < HousTypeindex; i++) {
                        arrayHousType.push({
                            sequence: $(".layui-layer-page .Sequence").eq(i).val(),
                            itemName: $(".layui-layer-page .ItemName").eq(i).val(),
                            enumID: $(".layui-layer-page .EnumID").eq(i).val(),
                            itemID: $(".layui-layer-page .ItemID").eq(i).val(),
                            updateTime: $(".layui-layer-page .UpTime").eq(i).val(),
                            itemValue: $(".layui-layer-page .ItemValueInput").eq(i).val()
                        });
                    }
                    UpdateBaseItem(arrayHousType);
                }, function () {
                    layer.close();
                });
            } else {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    /*新增*/
                    let arrayHousType = new Array();
                    for (let i = 0; i <= HousTypeindex; i++) {
                        arrayHousType.push({
                            sequence: $(".layui-layer-page .Sequence").eq(i).val(),
                            itemName: $(".layui-layer-page .ItemName").eq(i).val(),
                            itemValue: $(".layui-layer-page .ItemValueInput").eq(i).val()
                        });
                    }
                    AddBaseItem(arrayHousType);
                }, function () {
                    layer.close();
                });
            }
        });

        /*>  <  = 下拉*/
        form.on('select(ItemValueSelect)', function (data) {
            let ItValue = $(this).parent().parent().parent().parent().next().find("input").val();
            let ItValueNum = ItValue.replace(/[^0-9]/ig, "");
            let value = data.value + ItValueNum;
            $(this).parent().parent().parent().next().attr("value", value);

        });
        /*房间类型下拉*/
        form.on('select(HouSelect)', function (data) {
            let ItValue = $(this).parent().parent().parent().prev().find("input").val();
            let ItValueNum = data.value.replace(/[^0-9]/ig, "");
            let value = ItValue + ItValueNum;
            $(this).parent().parent().parent().prev().find("input[type='hidden']").attr("value", value);

        });
    });

    /*控件初始化 表单、菜单、分页组件等*/
    layui.use('element', function () {
        let element = layui.element();
    });

    /*分页初始化*/
    layui.use(['layer'], function () {
        let layer = layui.layer;
    });


    /*新增编辑弹出层*/
    function BtnBaseinfo (e) {
        InfoType = 0;
        Itemindex = 1;
        /*因为弹出层是公用的，所以展示数据的时候，记得根据$(this).attr("types")来区分界面展示的数据类型*/
        if (e.currentTarget.childNodes[0].data == "编辑") {

            let title = "编辑" + $(this).attr("enumtype");
            $(".html_baseInfo  .item-operate").html("<i class='layui-icon'>&#x1006;</i>").attr("isAdd", "false")
            zjscType = 1;
            UpEnumID = $(this).attr("keyid");
            ItemId = $(this).attr("keyid");

            BaseInfoItemByID(UpEnumID);
        }

        if (e.currentTarget.childNodes[0].data == "新增") {
            $(".Sequence").attr("class", "layui-input Sequence");
            $(".ItemName").attr("class", "layui-input ItemName");
            title = "新增" + $(this).attr("enumtype");
            zjscType = 2;
            ItemId = $(this).attr("keyid");
            EnumID = $(this).attr("keyid");
            $(".layui-form-item .EnumID").remove();

            $(".html_baseInfo  .item-operate").html("<i class='layui-icon'>&#xe654;</i>").attr("isAdd", "true");
        }

        var index = layer.open({
            title: title,
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['600px', '445px'],
            content: $(".html_baseInfo").html(),
            cancel: function (index, layero) {
                Common();
            },
            moveEnd: function () { MoveEnd() }
        });



        /*取消添加楼盘数据*/
        $(".cancelAdd").click(function () {
            Common();
            layer.close(index);
        })
        /*关闭弹出层*/
        closeindex = index;


        /*弹出层自动缩放，超过600px的高度就显示滚动条*/
        $(".layui-layer-content").css("max-height", "400px").css("overflow", "auto")


        /*新增、编辑时，新增一行 和删除一行逻辑*/
        $(".layui-layer-content").on("click", ".item-operate", function () {
            if ($(this).attr("isAdd") == "true") {
                if (zjscType == 2) {
                    Itemindex += 1;
                }
                var list = $(this).parent().parent().find(".layitem-group-item").prop("outerHTML");
                $(this).parent().parent().append(list);
                $(".layui-layer-content .item-operate").last().html("<i class='layui-icon'>&#x1006;</i>").attr("isAdd", "flase");
                /*
                $(".ItemName").blur(function () {
                    checkBaseName(EnumID, $(this).val());
                });*/
            }
            else {
                if (zjscType == 2) {
                    Itemindex -= 1;
                }
                if (zjscType == 1) {
                    Itemindex -= 1;
                }
                var list = $(this).parent().remove();
            }
        });
        if (zjscType == 2 && layersta == 0) {
            /*
            $(".ItemName").blur(function () {
                checkBaseName(EnumID, $(this).val());
            });*/
            layersta = 1;
        }
    }

    /*根据ID加载出房型信息*/
    function SearchEnumItemByCriteria (Id) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/DictionaryList/dic-itemassociated",
            dataType: "json",
            contentType: "application/json;charset=utf-8",
            data: { "itemId": Id },
            success: function (res) {
                for (var i = 0; i < res["Data"].length; i++) {
                    $(".layui-layer-page ." + res["Data"][i].RelationItemID).next().attr("class", "layui-unselect layui-form-checkbox layui-form-checked")
                    $(".layui-layer-page ." + res["Data"][i].RelationItemID).prop("checked", "true");
                }
                CloseLoading();
            },
            error: function () {

            }
        });
    }
    var ItemIDList = "";

    /*编辑字段*/
    var editfx = function () {
        let keyidFx = $(this).parent().prev().attr("keyitemid");
        var index = layer.open({
            title: "编辑字段",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: false,
            area: ['600px', ''],
            content: $(".html_SelectField").html(),
            cancel: function (index, layero) {
                Common();
            },
            moveEnd: function () { MoveEnd() },
        });



        $(".fxList").empty();
        var fxList = sysParam["EnumItem"];
        $(fxList).each(function (index, value) {
            if (sysParam["EnumItem"][index]["EnumName"] == "HouseType") {
                $("#fxMb").tmpl(value).appendTo(".fxList");
            }
        });

        SearchEnumItemByCriteria(keyidFx);

        closeindex = index;
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
            //字段选择监听
            /*
            form.on('checkbox(filterFxZd)', function (data) {
                ItemIDList = "";
                var child = $(".fxList").parent().find('input[type="checkbox"]');
                child.each(function (index, item) {
                    if (item.checked) {
                        ItemIDList += item.value + ",";
                    }
                });
            });
            */

            /*枚举项关联关系修改(勾选)*/
            form.on('submit(editfxzd)', function (data) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    var model = data.field;
                    var child = $('.layui-layer-page div[class="layui-unselect layui-form-checkbox layui-form-checked"]');
                    $(child).each(function (index, value) {
                        ItemIDList += $(this).prev().attr("class") + ",";
                    });
                    $.ajax({
                        type: "POST",
                        url: "/DictionaryList/dic-updateenumitemrelationt",
                        dataType: "json",
                        contentType: "application/json;charset=utf-8",
                        data: { "id": keyidFx, "itemIdList": ItemIDList },
                        success: function (res) {
                            if (res == "0") {
                                layer.msg('保存成功', { icon: 1 });
                                layer.close(closeindex);
                                ItemIDList = "";
                            } else {
                                layer.msg(res.message, { icon: 2 });
                            }
                        },
                        error: function () {

                        }
                    });
                }, function () {
                    layer.close();
                });
            });
        });
        /*取消添加字段*/
        $(".cancelAdd").click(function () {
            Common();
            layer.close(index);
        })
    }

    /*房型操作弹窗*/
    var Housetype = function (e) {
        var title = "编辑" + $(this).attr("enumtype");
        var keyidtype = $(this).attr("keyid");
        ItemId = $(this).attr("keyid");
        EnumID = $(this).attr("keyid");
        $(".html_HouseType  .item-operate").html("<i class='layui-icon'>&#x1006;</i>").attr("isAdd", "false")
        if (e.currentTarget.childNodes[0].data == "新增") {
            InfoType = 0;
            title = "新增房型";
            $(".html_HouseType  .item-operate").html("<i class='layui-icon'>&#xe654;</i>").attr("isAdd", "true");
            var index = layer.open({
                title: title,
                type: 1,
                skin: 'layui-layer-demo',
                anim: 2,
                scrollbar: false,
                area: ['886px', ''],
                content: $(".html_HouseType ").html(),
                cancel: function (index, layero) {
                    Common();
                }
            });
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render();
            });
            if (layersta == 0) {
                /*
                $(".ItemName").blur(function () {
                    checkBaseName(EnumID, $(this).val());
                });
                */
                layersta = 1;
            }
        }
        if (e.currentTarget.childNodes[0].data == "编辑") {
            UpEnumID = $(this).attr("keyid");
            ItemId = $(this).attr("keyid");
            InfoType = 1;

            var index = layer.open({
                title: title,
                type: 1,
                skin: 'layui-layer-demo',
                anim: 2,
                scrollbar: false,
                area: ['896px', '500px'],
                content: $(".html_HouseType ").html(),
                cancel: function (index, layero) {
                    Common();
                }
            });
            BaseInfoItemByID(keyidtype);
        }

        /*取消添加楼盘数据*/
        $(".cancelAdd").click(function () {
            Common();
            layer.close(index);
        })
        closeindex = index;
        /*弹出层自动缩放，超过600px的高度就显示滚动条*/
        $(".layui-layer-content").css("max-height", "600px").css("overflow", "auto")

        /*新增、编辑时，新增一行 和删除一行逻辑*/
        $(".layui-layer-content").on("click", ".item-operate", function () {
            if ($(this).attr("isAdd") == "true") {
                HousTypeindex += 1;
                var list = $(this).parent().parent().find(".layitem-group-item").prop("outerHTML");
                $(this).parent().parent().append(list);
                $(".layui-layer-content .item-operate").last().html("<i class='layui-icon'>&#x1006;</i>").attr("isAdd", "flase");

                layui.use('form', function () {
                    var form = layui.form();
                    form.render("select");
                });
                /*
                $(".ItemName").blur(function () {
                    checkBaseName(EnumID, $(this).val());
                });*/
            }
            else {
                HousTypeindex -= 1;
                var list = $(this).parent().remove();
            }
        });
    };
});