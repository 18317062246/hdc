var houseTable = {
    estId: 0,
    estateImgs:[]
};

houseTable.GetRelated = function (success) {
    if (!(houseTable.estId > 0)) {
        layer.msg("当前栋座所属楼盘异常，请尝试刷新！");
        return;
    }
    OpenLoading();
    $.ajax({
        url: "/EstateManage/house-contract-img",
        type: "POST",
        data: { estId: houseTable.estId },
        success: function (res) {
            success(res);
            CloseLoading();
        },
        error: function (x, r, e) {
            layer.msg('未知错误', { icon: 3 });
            CloseLoading();
        }
    });
}
//关联户型图用
houseTable.Related = function (success) {
    if (!(houseTable.Related.imgs && houseTable.Related.imgs.length > 0))
    {
        layer.msg("图片数据异常,请尝试刷新重试！", { icon: 2 });
        return;
    }
    if (!(houseTable.Related.seltHouse && houseTable.Related.seltHouse.length > 0)) {
        layer.msg("数据异常，请尝试刷新重试！", { icon: 2 });
        return;
    }
    OpenLoading();
    var imgs = houseTable.Related.imgs;
    var data = [].concat(houseTable.Related.seltHouse)
                 .concat(imgs);
    $.ajax({
        url: "/EstateManage/house-table-related",
        type: "POST",
        data: data,
        success: function (res) {
            success(res);
            CloseLoading();
        },
        error: function (x, r, e) {
            layer.msg('未知错误', { icon: 3 });
            CloseLoading();
        }
    });

}

//批量编辑
houseTable.BatchEdit = function (success) {
    if (!(houseTable.BatchEdit.seltHouse && houseTable.BatchEdit.seltHouse.length > 0)) {
        layer.msg("数据异常，请尝试刷新重试！", { icon: 2 });
        return;
    }
    OpenLoading();
    var data = [].concat(houseTable.BatchEdit.seltHouse)
                 .concat(houseTable.BatchEdit.data);
    $.ajax({
        url: "/EstateManage/house-table-batchupdate",
        type: "POST",
        data: data,
        success: function (res) {
            success(res);
            CloseLoading();
        },
        error: function (x, r, e) {
            layer.msg('未知错误', { icon: 3 });
            CloseLoading();
        }
    });
}

//取消关联户型图
houseTable.UnRelated = function (success) {
    if (!(houseTable.UnRelated.data && houseTable.UnRelated.data.length > 0)) {
        layer.msg("数据异常，请尝试刷新重试！");
        return;
    }
    OpenLoading();
    var data = houseTable.UnRelated.data; 
    $.ajax({
        url: "/EstateManage/house-table-unrelated",
        type: "POST",
        data: data,
        success: function (res) {
            success(res);
            CloseLoading();
        },
        error: function (x,r,e) {
            layer.msg('未知错误', { icon: 3 });
            CloseLoading();
        }
    });
}

houseTable.GetHouseRelatedImg = function (success) {
    if (!(houseTable.GetHouseRelatedImg.houseId > 0)) {
        layer.msg("数据异常，请尝试刷新重试！");
        return;
    }
    OpenLoading();
    var houseId = houseTable.GetHouseRelatedImg.houseId;
    $.ajax({
        url: "/EstateManage/house-table-related-img",
        type: "POST",
        data: { houseId: houseId },
        success: function (res) {
            success(res);
            CloseLoading();
        },
        error: function (x, r, e) {
            layer.msg('未知错误', { icon: 3 });
            CloseLoading();
        }
    }); 
}

houseTable.chkLClickInit = function (t) {
    var boxElem = "#roomtable";
    var tObj = $(t);
    if (!(tObj && tObj.attr("col") > 0)) { return; }
    var val = tObj.attr("col"),
    colElem = ".room_col" + val || "",
    colObj = $(boxElem).find(colElem),
    coltObj = $(colObj).filter(".room_th").find('input[type="checkbox"]:eq(0)');
    colvObj = $(colObj).filter(".room_td_val").find('input[type="checkbox"]:checked');
    if (colvObj.length <= 0) {
        $(coltObj).attr("checked", false);
    }
    var rowObj = $(boxElem).find("th.room_th"),
        rowtObj = $(rowObj).filter(".room_all").find('input[type="checkbox"]:eq(0)'),
        rowvObj = $(rowObj).filter(".room_th_val").find('input[type="checkbox"]:checked');
    if (rowvObj.length <= 0) {
        $(rowtObj).attr("checked", false);
    }
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        form.render("checkbox");
    });
}

houseTable.chkLAllNoInit = function () {
    var boxElem = "#roomtable";
    var chkItems = $(boxElem).find('input[type="checkbox"]');
    chkItems.each(function (i, _item) {
        _item.checked = false
    });
}

$(function () {
    //控件初始化 表单、菜单、分页组件等
    layui.use('element', function () {
        var element = layui.element();
    });

    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        //全选 
        form.on('checkbox(allChoose)', function (data) {
            var child = $(data.elem).parents('#roomtable').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });

        //销控列表全选监听
        form.on('checkbox(allColChecked)', function (data) {
            var val = this.value, elem = ".room_col" + val || "";

            var child = $(data.elem).parents('#roomtable').find(elem).find('input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });

        form.on("checkbox(checkedItem)", function (data) {
            if (!data.elem.checked) {
                houseTable.chkLClickInit(data.elem);
            }
        });

        form.on('submit(RelatedSubmit)', function (data) {
            var elem = data.elem,
                formElem = $(elem).parents(".layui-form:eq(0)");
            var seltElem = $(formElem).find("input[name='HouseTypeImgID'][isselt='true']");
            if (!(seltElem.length > 0)) {
                layer.msg("请选择一张图片！");
                return;
            }
            var data = $.map($(seltElem), function (e) {
                if (e.value > 0)
                    return { "name": "imgs", "value": e.value };
            });
            houseTable.Related.imgs = data;
            houseTable.Related(function (res) {
                if (res.ResultNo == 0) {
                    layer.msg("关联户型图成功！", { icon: 1 });
                    $.each(houseTable.Related.seltEmel, function (i, e) {
                        e.checked = false;
                        $(e).parents(".room_td_val").find(".roomtypephotos-img")
                            .removeClass("look_gray")
                            .addClass("has-img")
                            .addClass("look_red");
                    });
                    $("#roomtable").find(".room_th").find('input[type="checkbox"]:eq(0)').attr("checked", false);
                    layer.close(houseTable.GetRelated.Index);
                    layui.use('form', function () {
                        var $ = layui.jquery,
                            form = layui.form();
                        form.render("checkbox");
                    });
                } else {
                    layer.msg("关联户型图失败：" + (res.Message || ""), { icon: 2 });
                }
            }); 
        });

        form.on('submit(RelatedSearch)', function (data) {
            var field = data.aFields;
            var roomType = field.roomType,
                roomCountS = field.roomCountS;
            var data = $.grep(houseTable.estateImgs, function (n, i) {
                var isHasObj = true;
                if (roomCountS > 0) {
                    isHasObj = (n.RoomNumber == roomCountS ? true : false);
                }
                if (isHasObj && $.trim(roomType).length > 0) {
                    isHasObj = ($.trim(roomType) == $.trim(n.HouseTypeName) ? true : false);
                }
                if (isHasObj)
                    return n;
            });
            $(".img_show_box").html("");
            $("#houseRelatedImgsTD").tmpl(data || []).appendTo(".img_show_box");
            var tobj = $("#tempImgBox .hx_items_img img");
            setRelatedBindSelt(tobj);
        });

        form.on('submit(batchedit)', function (data) {
            var field = data.field;
            houseTable.BatchEdit.data = field;
            var buildarea = $.grep(field, function (t, i) { return t.name == "BuildingArea"; });
            var actualarea = $.grep(field, function (t, i) { return t.name == "ActualArea"; });
            houseTable.BatchEdit(function (res) {
                if (res.ResultNo == 0) {
                    layer.msg(res.Message || "批量操作成功！", { icon: 1 });
                    $.each(houseTable.BatchEdit.seltEmel, function (i, e) {
                        e.checked = false;
                        var areaObj = $(e).parents(".room_td_val").find(".area-b"),
                            areaVal = areaObj.attr("house-build");
                        var temVal = "0";
                        if (buildarea[0] && buildarea[0].value > 0) {
                            temVal = buildarea[0].value;
                            areaObj.attr("house-build", temVal);
                        } else {
                            if (areaVal > 0) {
                                temVal = areaVal;
                            } else if (actualarea[0] && actualarea[0].value > 0) {
                                temVal = actualarea[0].value;
                            }
                        }
                        areaObj.text(temVal);
                    });
                    $("#roomtable").find(".room_th").find('input[type="checkbox"]:eq(0)').attr("checked", false);
                    layer.close(houseTable.BatchEdit.Index);
                    layui.use('form', function () {
                        var $ = layui.jquery,
                            form = layui.form();
                        form.render("checkbox");
                    });
                } else {
                    layer.msg("关联户型图失败：" + (res.Message || ""), { icon: 2 });
                }
            });
        });

        form.LoadInitDef("body", function (t, tbdy, velem) {
            var iputElem = "#tempBatchEditBox input";
            $(tbdy).off("blur", iputElem).on("blur", iputElem, function (e) {
                form.chkVerify($(this));
            });
        });

    });

    $(".btnBatchEdit").click(function () {
        var checkSelt = $(".roomtable .layui-form-checked")
                       .parents(".room_td_val")
                       .find('input[type="checkbox"]:checked');
        var length = checkSelt.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            houseTable.BatchEdit.seltEmel = checkSelt;
            houseTable.BatchEdit.seltHouse = $.map(checkSelt, function (e) {
                if (e.value > 0) {
                    return { "name": "houseIds", "value": e.value };
                }
            });
            houseTable.BatchEdit.Index = layer.open({
                title: "批量编辑",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['600px', ''],
                content: '<div id="tempBatchEditBox">' + $("#BatchEdit").html() + '</div>'
            });
            $("#tempBatchEditBox .btnClose").click(function () {
                layer.close(houseTable.BatchEdit.Index);
            });
            dicItems.seltEnumItemsInit('#tempBatchEditBox select[name="Direction"]', function (n, i) {
                return n.EnumName == "Direction" //物业用途
            });
            //layui.use('form', function () {
            //    var $ = layui.jquery,
            //        form = layui.form();
            //    form.render("select");
            //});
        }
    });
    //获取关联户型图 图片
    $(".btnRelated").click(function () {
        var checkSelt = $(".roomtable .layui-form-checked")
                        .parents(".room_td_val")
                        .find('input[type="checkbox"]:checked');
        var length = checkSelt.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            houseTable.Related.seltEmel = checkSelt;
            houseTable.Related.seltHouse = $.map(checkSelt, function (e) {
                if (e.value > 0) {
                    return { "name": "houseIds", "value": e.value };
                }
            });
            houseTable.GetRelated( function (res) {
                houseTable.GetRelated.Index = layer.open({
                    title: "户型图关联",
                    type: 1,
                    skin: 'layui-layer-demo', //样式类名
                    anim: 2,
                    scrollbar: false,
                    area: ['820px', '550px'],
                    content: '<div id="tempImgBox">' + res + '</div>'
                });
                $("#tempImgBox .btnClose").click(function () {
                    layer.close(houseTable.GetRelated.Index);
                });
                var tobj = $("#tempImgBox .hx_items_img img");
                setRelatedBindSelt(tobj);
            }); 
        }

    })
    
    var setRelatedBindSelt = function (obj) {
        $(obj).click(function () {
            var tagObj = $(this).parent().find(".ImgSeltTag");
            var iptObj = $(this).parent().find("input[name='HouseTypeImgID']");

            if ($(tagObj).attr("data-id") == 0) {
                $(".ImgSeltTag").attr("data-id", "0");//0未选中  1已选中
                $(".ImgSeltTag").removeClass("hasSelt");
                $(tagObj).attr("data-id", "1");
                $(tagObj).addClass("hasSelt");
                $("input[name='HouseTypeImgID']").attr("isSelt", "false");
                $(iptObj).attr("isSelt", "true");

            }
            else {
                $(tagObj).attr("data-id", "0");
                $(tagObj).removeClass("hasSelt");
                $(iptObj).attr("isSelt", "false");
            }
        });
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();
            form.render();
        });
    }

    //取消户型图
    $(".btnUnRelated").click(function () {
        var checkSelt = $(".roomtable .layui-form-checked")
                        .parents(".room_td_val")
                        .find('input[type="checkbox"]:checked');
        var length = checkSelt.length;
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            var data = $.map(checkSelt, function (e) {
                if (e.value > 0) {
                    return { "name": "houseIds", "value": e.value };
                }
            });
            houseTable.UnRelated.data = data;
            layer.confirm('确定要取消户型图吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                houseTable.UnRelated(function (res) {
                    if (res.ResultNo == 0) {
                        layer.msg("取消关联户型图成功！", { icon: 1 });
                        checkSelt.each(function (i, e) {
                            e.checked = false;
                            $(e).parents(".room_td_val").find(".roomtypephotos-img")
                                .removeClass("has-img").removeClass("look_red")
                                .addClass("look_gray");
                        });
                        $("#roomtable").find(".room_th").find('input[type="checkbox"]:eq(0)').attr("checked", false);
                        layui.use('form', function () {
                            var $ = layui.jquery,
                                form = layui.form();
                            form.render("checkbox");
                        });
                    } else {
                        layer.msg("取消关联户型图失败：" + (res.Message || ""), { icon: 2 });
                    }
                });
            }, function () {
                layer.close();
            });
        }
    })

    //查看户型图
    $(".c-table #roomtable").on("click", ".has-img.look_red", function () {
        var houseId = $(this).attr("h-keyid");
        houseTable.GetHouseRelatedImg.houseId = houseId;
        houseTable.GetHouseRelatedImg(function (res) {
            if (res.ResultNo == 0) {
                houseTable.GetHouseRelatedImg.showIndex = layer.open({
                    title: "查看户型图",
                    type: 1,
                    skin: 'layui-layer-demo', //样式类名
                    anim: 2,
                    scrollbar: false,
                    area: ['860px', '550px'],
                    content:"<div id='houseRelatedImg'>" + $(".hxHtml").html() + "</div>"
                });
                var tempImg = $("<div>");
                $.each(res.Result, function (i, e) {
                    var tempImgItem = '<span  class="dis_show_img"><div class="hxImg_item">\
                                       <img src="' + ((e.ImgPath || "").split("?")[0] + "?width=450&height=320&mode=stretch") + '"' + 
                                        'imgSrc="' + ((e.ImgPath || "").split("?")[0]) + '"' + 'class="img_hxitems">\
                                       </div></span> ';
                    tempImg.append(tempImgItem);
                }); 
                $("#houseRelatedImg").html(tempImg.html());

            } else {
                layer.msg("查看户型图失败：" + (res.Message || ""), { icon: 2 });
            }
        });
        
       
    }) 


    //查看大图
    $("body").on("click", ".dis_show_img", function () {
        parent.$("html").append('<div class="look_shadow" style=""><table style="margin: auto; position: relative; top: 50%;" class="tb_BigImg"><tr><td><img src="/Resource/img/logo.png" class="look_bigImg"></td><td style=" vertical-align: top;"><img class="CloseBigImg" src="/Resource/img/close.png" /></td></tr></table></div>');
        var imgSrc = $(this).parent().find("img:eq(0)").attr("imgSrc");
        window.top.$(".look_bigImg").attr("src", imgSrc);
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
    $("html").on("click", ".look_shadow", function () {
        $(".look_shadow").remove();
    })

    $("body").on(".btnClose","click",function () {
        layer.closeAll();
    })

});