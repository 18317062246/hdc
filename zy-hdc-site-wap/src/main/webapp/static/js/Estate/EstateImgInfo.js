
var estateImg = {
    imgValidXQDef: false
};
estateImg.OpenLoading = function () {
    if (parent && $.isFunction(parent.OpenLoading)) {
        parent.OpenLoading();
    } else {
        OpenLoading();
    }
}
estateImg.CloseLoading = function () {
    if (parent && $.isFunction(parent.CloseLoading)) {
        parent.CloseLoading();
    } else {
        CloseLoading();
    }
}

$(function () {

    layui.use('element', function () {
        var element = layui.element();
    });
    //初始化字典参数值
    dicInit();
    var layer = [];
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        layer = parent.layui.layer;

        var isValidXQImgDef = function () {
            var isValidHav = false;
            var xqBox = $(".up-1 .EstatePhoto:eq(0)");
            var field = $(xqBox).find('input[name="IsDefault"]');
            var isDef = false;
            var defV = $.grep(field, function (n, i) {
                return n.value == "true";
            });
            if (defV && typeof defV === "object" && defV.length > 0) {
                isDef = true;
            }
            if (!isDef) {
                layer.msg("小区图片请选择一张默认图!");
            } else {
                isValidHav = true;
            }
            return isValidHav;
        }

        //栋座图提交
        form.on("submit(BuildingPhotoSubmit)", function (data) {
            if (estateImg.imgValidXQDef == "true") {
                var isValidHav = isValidXQImgDef();
                if (!isValidHav) return;
            }
            estateImg.OpenLoading();
            $.ajax({
                url: "/EstateManage/estate-img-building",
                type: "POST",
                data: data.field,
                success: function (res) {
                    if (res.ResultNo == "0") {
                        layer.msg("保存成功！", { icon: 1 });
                        window.location.hash = $(data.elem).data('link');
                        location.reload();
                    } else if (res.ResultNo == "-2") {
                        layer.msg(res.Message || "操作失败！", { icon: 2 });
                    } else {
                        layer.msg("异常错误:" + res.Message || "", { icon: 2 });
                    }
                    estateImg.CloseLoading();
                },
                error: function () {
                    layer.msg('未知错误', { icon: 3 });
                    estateImg.CloseLoading();
                }
            });
        });
        //小区图提交
        form.on("submit(EstatePhotoSubmit)", function (data) {
            if (estateImg.imgValidXQDef == "true") {
                var isValidHav = isValidXQImgDef();
                if (!isValidHav) return;
            }
            estateImg.OpenLoading();
            $.ajax({
                url: "/EstateManage/estate-img",
                type: "POST",
                data: data.field,
                success: function (res) {
                    if (res.ResultNo == "0") {
                        layer.msg("保存成功！", { icon: 1 });
                        window.location.hash = $(data.elem).data('link');
                        location.reload();
                    } else if (res.ResultNo == "-2") {
                        layer.msg(res.Message || "操作失败！", { icon: 2 });
                    } else {
                        layer.msg("异常错误:" + res.Message || "", { icon: 2 });
                    }
                    estateImg.CloseLoading();
                },
                error: function () {
                    layer.msg('未知错误', { icon: 3 });
                    estateImg.CloseLoading();
                }
            });
        });
        //户型图提交
        form.on("submit(HouseTypePhotoSubmit)", function (data) {
            if (estateImg.imgValidXQDef == "true") {
                var isValidHav = isValidXQImgDef();
                if (!isValidHav) return;
            }
            estateImg.OpenLoading();
            $.ajax({
                url: "/EstateManage/estate-img-housetype",
                type: "POST",
                data: data.field,
                success: function (res) {
                    if (res.ResultNo == "0") {
                        layer.msg("保存成功！", { icon: 1 });
                        window.location.hash = $(data.elem).data('link');
                        location.reload();
                    } else if (res.ResultNo == "-2") {
                        layer.msg(res.Message || "操作失败！", { icon: 2 });
                    } else {
                        layer.msg("异常错误:" + res.Message || "", { icon: 2 });
                    }
                    estateImg.CloseLoading();

                },
                error: function () {
                    layer.msg('未知错误', { icon: 3 });
                    estateImg.CloseLoading();
                }
            });
        });

        form.LoadInitDef("body", function (t, tbdy, velem) {
            var iputElem_edit = ".BuildingPhoto" + " input" + velem;
            $(tbdy).on("blur", iputElem_edit, function (e) {
                form.chkVerify($(this));
            });
        });
    });

    /* 栋座图栋座选项绑定 */
    setAutoCompleteBuilding($(".BuildingPhoto input[name='tempBuildingIDName']"));

    /*------------------------图片上传部分JS---------------------------------*/
    //设置封面
    $(".contains").on("click", ".setCover", function () {
        var objForm = $(this).parents("form")[0];
        $(objForm).find(".up_cover").hide();
        $(objForm).find('input[name="IsDefault"]').attr("value", "");
        $(this).parent().find(".up_cover").show();
        $(this).parent().find('input[name="IsDefault"]').attr("value", true);
    })


    //鼠标移入显示删除按钮
    $(".contains").on("mouseover", ".up_item", function () {
        $(".clearUp").hide();
        $(this).find(".clearUp").show();
    })

    //鼠标移出隐藏删除按钮
    $(".contains").on("mouseout", ".up_item", function () {
        $(".clearUp").hide();
    })

    //删除上传
    $(".contains").on("click", ".clearUp", function () {
        $(this).parent().remove();
    })

    //三个选项卡对应的ID 分别是 up-1， up-2，up-3，取数据的时候遍历这三个div下面的东西。

    /*查看大图 .dis_show_img 编辑时图片展示图片*/
    $("body").on("click", ".img_hxitems,.dis_show_img", function () {
        parent.$("html").append('<div class="look_shadow" style=""><table style="margin: auto; position: relative; top: 50%;" class="tb_BigImg"><tr><td><img src="/Resource/img/logo.png" class="look_bigImg"></td><td style=" vertical-align: top;"><img class="CloseBigImg" src="/Resource/img/close.png" /></td></tr></table></div>');
        window.top.$(".look_bigImg").attr("src", $(this).attr("src"))
        OpenLoading();
        setTimeout(function () {
            CloseLoading();
            window.top.$(".look_shadow").show();
            var height = parent.$(".tb_BigImg").height() / 2;
            parent.$(".look_bigImg,").css({ "position": "relative", "bottom": height })
            parent.$(".CloseBigImg,").css({ "position": "relative", "bottom": height, "left": "-48px" })
        }, 800)

    })

    //关闭查看大图
    parent.$("html").on("click", ".look_shadow", function () {
        window.top.$(".look_shadow").remove();
    })
    ///*提供当前上传图片实例对象*/
    //var uploadSuccess = {
    //    thisObj: null,
    //    callback: function () { }
    //};


    var uploaderInit = function (pick, susCallback) {
        // 初始化Web Uploader
        var uploader = WebUploader.create({

            // 选完文件后，是否自动上传。
            auto: true,
            duplicate: true,
            fileSingleSizeLimit: 4 * 1024 * 1024,
            // swf文件路径
            swf: '/Resource/js/swfUpload/Uploader.swf',

            // 文件接收服务端.
            server: "/Common/upload-image",

            // 内部根据当前运行是创建，可能是input元素，也可能是flash.
            pick: pick,

            // 只允许选择图片文件。
            accept: {
                title: 'Images',
                extensions: 'gif,jpg,jpeg,bmp,png',
                mimeTypes: 'image/jpg,image/jpeg,image/png'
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
                //调用layer弹窗事件layer.alert("xxxx")
                var url = (res.Result || []).FileUrl;
                var img = new Image();
                img.src = url;
                img.onload = function () {
                    susCallback(url);
                };
                img.onerror = function () {
                    layer.msg(res.Message || "图片加载失败!", { icon: 2 });
                }

            }
            else {
                layer.msg(res.Message || "上传失败!", { icon: 2 });

            }
            CloseLoading();
        });

        /*失败回调*/
        uploader.on('uploadError', function (file) {
            //调用layer弹窗事件layer.alert("xxxx")
            layer.msg(res.Message || "上传失败！请检查网络！", { icon: 3 });
            CloseLoading();
        });
        /*错误提示*/
        uploader.on("error", function (type) {
            if (type == "Q_TYPE_DENIED") {
                layer.msg("请上传jpg,jpeg,png格式文件");
            } else if (type == "F_EXCEED_SIZE") {
                layer.msg("文件大小不能大于等于4M");
            } else {
                layer.msg("上传出错！请检查后重新上传！错误代码" + type);
            }
        });

        return uploader;
    }
    /*小区图上传初始化*/
    var uploader_xiaoqu = uploaderInit(".filePicker_xiaoqu", function (url) { houseUPLoad($(".btn_goup_xiaoqu"), url); });
    /*栋座图上传初始化*/
    var uploader_dongzuo = uploaderInit(".filePicker_dongzuo", function (url) { dongzuoUPLoad($(".btn_goup_dongzuo"), url); });
    /*户型图上传初始化*/
    var uploader_huxing = uploaderInit(".filePicker_huxing", function (url) { houseDesignUPLoad($(".btn_goup_huxing"), url); });



    ////上传栋座
    //$(".contains").on("click", ".btn_goup_dongzuo", function () {
    //    uploadSuccess.thisObj = $(this);
    //    uploadSuccess.callback = dongzuoUPLoad;
    //});
    /*此处ie8暂不支持此操作*/
    ////小区图片上传成功回调
    //$(".contains").on("click", ".btn_goup_xiaoqu", function () {
    //    uploadSuccess.thisObj = $(this);
    //    uploadSuccess.callback = houseUPLoad;
    //})
    //上传户型
    //$(".contains").on("click", ".btn_goup_huxing", function () {
    //    uploadSuccess.thisObj = $(this);
    //    uploadSuccess.callback = houseDesignUPLoad;
    //})

    //栋座回调
    dongzuoUPLoad = function (obj, url) {
        var buildingtemp = buildingPhotoTemp(url);
        var buildingSelt = $(buildingtemp).find("input[name='tempBuildingIDName']");
        setAutoCompleteBuilding(buildingSelt);
        var temp = $($(obj).parents(".layui-tab-item")[0]).find(".up_group").append($(buildingtemp)[0] || "");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
    }
    //小区图片上传成功回调
    var houseUPLoad = function (obj, url) {

        var housetemp = housePhotoTemp(url);
        var temp = $($(obj).parents(".layui-tab-item")[0]).find(".up_group").append($(housetemp)[0] || "");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
    }

    //户型图上传成功回调
    var houseDesignUPLoad = function (obj, url) {
        var housedesigntemp = houseDesignTemp(url);
        var temp = $($(obj).parents(".layui-tab-item")[0]).find(".up_group").append($(housedesigntemp)[0] || "");
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
        $(obj).val("");
    }
    //保存图片
    $(".btn_SaveImg").click(function () {
        parent.layer.closeAll();
        var link = $(this).attr("link");
        $(link).click();
    });

});

var setAutoCompleteBuilding = function (buildingObj) {
    $(buildingObj).autocomplete({
        minLength: 1,
        source: function (request, response) {
            $.ajax({
                type: "POST",
                url: "/EstateManage/est-building-list",
                data: { EstateID: estateImg.estId, BuildingName: request.term },
                success: function (res) {
                    if (res.ResultNo == 0) {
                        var data = res.Result || [];
                        var obj = data["Data"];
                        response($.map(obj, function (item) {
                            return { label: item.BuildingName, value: item.BuildingName, buidlignId: item.BuildingID }
                        }));
                    } else {
                        layer.msg("加载栋座信息失败:" + (res.Message || ""), { icon: 2 });
                    }
                }
            });
        },
        select: function (event, ui) {
            $(event.target).attr("isselect", "true");
            $(this).parent().find($(this).attr("link")).val(ui.item.buidlignId);
        }
    }).keyup(function (e) {
        $(this).parent().find($(this).attr("link")).val("");
    }).dblclick(function () {
        $(this).autocomplete("search");
    });
}

//添加户型图temp
var houseDesignTemp = function (url) {
    var temp = '<div class="up_item">\<div class="clearUp"><i class="layui-icon">&#x1006;</i></div>\
                    <div class="showImgBox"><div class="shadebox"><i class="p_bottom_right dis_show_img" style="width: 32px; height: 32px; background-image: url(/Resource/img/look.png); cursor:pointer" src="' + (url || "").split("?")[0] + '?width=920&height=690&mode=stretch" ></i></div>\
                   <input type = "hidden" name = "ImgPath" value = "' + (url || "").split(" ? ")[0] + '" />\
        <input type="hidden" name="HouseTypeImgID" value="0" />\
                    <img src="' + ((url || "").split("?")[0] + '?width=250&height=150&mode=stretch') + '" class="img_items">\
                    </div>\
                    <div class="xiaoqu_info"><div class="up_itemselect"><select name="HouseTypeS" class="HouseTypePhotoS" lay-verify="required_selt_pro"><option value="0">0室</option><option value="1">1室</option><option value="2">2室</option><option value="3">3室</option><option value="4">4室</option><option value="5">5室</option><option value="6">6室</option><option value="7">7室</option><option value="8">8室</option><option value="9">9室</option></select></div>\
                    <div class="up_itemselect"><select name="HouseTypeT" class="HouseTypePhotoT" lay-verify="required"><option value="0">0厅</option><option value="1">1厅</option><option value="2">2厅</option><option value="3">3厅</option><option value="4">4厅</option><option value="5">5厅</option><option value="6">6厅</option><option value="7">7厅</option><option value="8">8厅</option><option value="9">9厅</option></select></div>\
                    <div class="up_itemselect">	<select name="HouseTypeW" class="HouseTypePhotoW" lay-verify="required"><option value="0">0卫</option><option value="1">1卫</option><option value="2">2卫</option><option value="3">3卫</option><option value="4">4卫</option><option value="5">5卫</option><option value="6">6卫</option><option value="7">7卫</option><option value="8">8卫</option><option value="9">9卫</option></select></div>\
                    <div class="up_itemselect"><select name="HouseTypeY" class="HouseTypePhotoY" lay-verify="required"><option value="0">0阳台</option><option value="1">1阳台</option><option value="2">2阳台</option><option value="3">3阳台</option><option value="4">4阳台</option><option value="5">5阳台</option><option value="6">6阳台</option><option value="7">7阳台</option><option value="8">8阳台</option><option value="9">9阳台</option></select></div>\
     <div class="up_itemselect" style="line-height:30px">户型名：</div>\
    <div class="up_itemselect"><input type="text" name="HouseTypeName" class="layui-input" lay-verify="required" name="ImgTitle" style="" placeholder="请输入类别..."></div>\
    <div class="up_itemselect" style="line-height:30px">分摊面积：</div>\
    <div class="up_itemselect"><input type="text" name="ShareArea" class="layui-input" lay-verify="float_num" name="ImgTitle" style="" placeholder="请输入分摊面积..."></div>\
    <div class="up_itemselect" style="line-height:30px">建筑面积：</div>\
    <div class="up_itemselect"><input type="text" name="BuildingArea" class="layui-input" lay-verify="float_num" name="ImgTitle" style="" placeholder="请输入建筑面积..."></div>\
    <div class="up_itemselect" style="line-height:30px">实用面积：</div>\
    <div class="up_itemselect"><input type="text" name="ActualArea" class="layui-input" lay-verify="float_num"  name="ImgTitle" style="" placeholder="请输入实用面积..."></div>\
                    </div>';
    var tempObj = $(temp);
    return tempObj;
}

//添加栋座图temp
var buildingPhotoTemp = function (url) {
    var temp = '<div class="up_item"><div class="clearUp"><i class="layui-icon">&#x1006;</i></div>\
                    <div class="showImgBox"><div class="shadebox"><i class="p_bottom_right dis_show_img" style="width: 32px; height: 32px; background-image: url(/Resource/img/look.png); cursor:pointer" src="' + (url || "").split("?")[0] + '?width=920&height=690&mode=stretch" ></i></div>\
                     <input type="hidden" name="EstateImgID" value="0" />\
                     <input type="hidden" name="ImgPath" value="' + (url || "").split("?")[0] + '"/>\
                    <img src="' + ((url || "").split("?")[0] + '?width=250&height=150&mode=stretch') + '" class="img_items">\
                    </div>\
                    <div class="xiaoqu_info">\
                    <div class="up_itemselect">\
                    <select name="ImgSubType" class="BuildingPhotoType" lay-verify="required"><option value="no">-请选择-</option></select>\
                    </div>\
                    <div class="up_iteminput">\
                    <input type="hidden" name="BuildingID" />\
                    <input type="text" class="layui-input" name="tempBuildingIDName" value="" lay-verify="required|required_hid_id_byte_val" link="input[name=\'BuildingID\']" placeholder="请输入栋座" />\
                    </div>\
                    <textarea class="up_textarea" name="ImgDesc" placeholder="请输入图片描述，可为空...."></textarea>\
                    </div></div>';
    var tempObj = $(temp), selt = $(tempObj).find('select[name="ImgSubType"]');
    dicItems.seltInit($(selt), "EnumItemSelt_1", function (n, i) {
        return n.EnumName == "BuildingImgType" //栋座图(门牌、信箱)
    });
    return tempObj;
}

//添加小区图temp
var housePhotoTemp = function (url) {
    var temp = '<div class="up_item">\
                    <div class="clearUp"><i class="layui-icon">&#x1006;</i></div>\
                    <div class="showImgBox"><div class="up_shadow">\
                     <input type="hidden" name="EstateImgID" value="0" />\
                    <input type="hidden" value="" name="IsDefault" />\
                    <img src="../Resource/img/cover.png" class="up_cover" /><span class="btn_red setCover">设为封面</span>\
                    <i class="p_bottom_right dis_show_img" style="width: 32px; height: 32px; background-image: url(/Resource/img/look.png); cursor:pointer" src="' + (url || "").split("?")[0] + '?width=920&height=690&mode=stretch" ></i>\
                    </div>\
                    <input type="hidden" name="ImgPath" value="' + (url || "").split("?")[0] + '"/>\
                    <img src="' + ((url || "").split("?")[0] + '?width=250&height=150&mode=stretch') + '"class="img_items">\
                    </div>\
                    <div class="xiaoqu_info">\
                    <select name="ImgSubType" class="HousePhotoType" lay-verify="required"><option value="no">-请选择-</option></select>\
                    <textarea class="up_textarea" name="ImgDesc" placeholder="请输入图片描述，可为空...."></textarea>\
                    </div>\
                    </div>';
    var tempObj = $(temp), selt = $(tempObj).find('select[name="ImgSubType"]');
    dicItems.seltInit($(selt), "EnumItemSelt_1", function (n, i) {
        return n.EnumName == "EstateImgType" //小区图类型
    });
    return tempObj;
}

var dicInit = function () {
    try {
        dicItems.seltInit('select.BuildingPhotoType', "EnumItemSelt_1", function (n, i) {
            return n.EnumName == "BuildingImgType" //栋座图(门牌、信箱)
        });
        dicItems.seltInit('select.HousePhotoType', "EnumItemSelt_1", function (n, i) {
            return n.EnumName == "EstateImgType" //小区图类型
        });
        $.each($("select[bindsel]"), function (i, e) {
            var temp = $(e).attr("bindsel");
            $(e).val(temp);
        });
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render("select");
        });
    } catch (e) {
        //layer.msg("初始化参数错误"); 
    }
}

layui.use('form', function () {
    var $ = layui.jquery,
        form = layui.form();
});


////切换选项卡
//$(".up-1").show();
//$(".rdo_look").change(function () {
//    var itemID = $(this).attr("itemid");
//    $(".up-1,.up-2,.up-3").hide();
//    $("." + itemID).show();
//});

//切换选项卡
var rdoChksTab = $(".rdo_look");
$(".rdo_look").click(function (e) {
    var rdot = $(this);
    if (rdot.attr("show") == "true") {
        return;
    } else {
        rdoChksTab.attr("show", "");
        $(rdot).parents(".layui-tab").find(".layui-tab-item").hide();
        var targetObj = $(rdot.attr("link"));
        $(targetObj).attr("show", "true").show();
    }
});
var hash = window.location.hash;
if (hash) {
    var classEle = ".rdo_look[link='." + hash.slice(1) + "']";
    $(classEle)[0] && $(classEle)[0].click();
} else {
    var rdoDef = $(rdoChksTab[0]);
    $(rdoDef).click();
}

