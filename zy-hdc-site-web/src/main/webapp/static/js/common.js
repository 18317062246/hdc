$(document).ready(function() {
    //窗口被放大和缩小时自动适配
    ChangeWindow();
    var timer;
    function ChangeWindow() {
        clearTimeout(timer);
        //var width = document.body.clientWidth;
        //var height = document.body.clientHeight;
        //var menuwidth = $(".c-left").width();
        //$(".c-left,.c-center").height(height - 40);
        //$(".c-right").width(width - menuwidth ).height(height - 40);
        timer = setTimeout(function() {
            if ($(".layui-layer-tips").length > 0) {
                layui.use(['layer'], function () { layer.closeAll("tips"); });                
                var verifyElem = $(".layui-layer-page").find("input[filters!=''],select[filters!=''],textarea[filters!='']");
                verifyElem.each(function() {
                    var index = Filters($(this));
                })
            }
        }, 30);

    }

    window.onresize = function() {
        ChangeWindow();
    }

    $(window).scroll(function() {
        ChangeWindow();
    });

    //刷新字典参数
    $(".RefreshMenu").click(function() {
        OpenSysParamLoading();
        $(".RefreshMenu").css("color", "#C9C9C9");
        layui.use(['layer'], function () {
            $.ajax({
                url: "/DictionaryList/SetSysParam",
                type: "post",
                success: function () {
                    layer.alert("任务已提交,系统后台正在处理！", { icon: 1 });
                    $(".RefreshMenu").css("color", "#C21A1A");
                    CloseSysParamLoading();
                },
                error: function () {
                    layer.alert("任务提交失败！", { icon: 2 });
                    CloseSysParamLoading();
                }
            })
        });
    })




    //输入后失去焦点时 单独验证输入框
    $("body").on("blur", ".layui-layer-page input[filters!=''],.layui-layer-page select[filters!=''],.layui-layer-page textarea[filters!='']", function() {
        var obj = $, tipsId;
        if ($(this).hasClass("layui-unselect")) {
            var selInpt = $(this).parents(".layui-form-select");
            var item = selInpt.prev("select");
            tipsId = $(item).attr("tipsId");
            obj = item;
        } else {
            tipsId = $(this).attr("tipsId");
            obj = $(this);
        }
        layui.use(['layer'], function () {
            layer.close(tipsId);
        });
        setTimeout(function() {
            if ($(".layui-layer-page").length > 0) {
                Filters(obj);
            }

        }, 300)
    })

    $(".LoginOut").click(function () {
        layui.use(['layer'], function () {
            layer.confirm('确定要退出吗？', {
                btn: ['确认', '取消'] //按钮
            }, function () {
                $.ajax({
                    type: "POST",
                    url: "/User/loginout",
                    success: function (res) {
                        if (res.ResultNo == 0) {
                            location.href = res.Result;
                        } else {
                            layer.msg(res.Message, { icon: 2 });
                        }
                    }
                });
            }, function () {
                layer.close();
            });
        });
    });

})




//弹出层字数统计
function CountWord(that, allCount) {
    $("." + $(that).attr("tj")).html('还能输入<span style="color:#D50000">' + (allCount - $(that).val().length) + '</span>个字');
}

//$("body").on("blur", "textarea" ,function() {
//layer.close($(this).attr("tipsId"))
//})
//
//$("body").on("focus", "textarea" ,function() {
//	if($(this).attr("maxlength")!=undefined){
//		 CountWord(this, $(this).attr("maxlength")) 
//	}
//
//})

///*tips验证信息显示*/
//function Validate(text,element){
//	var index=	layer.tips(text, element, {
//		tips: [1, '#C21A1A'],
//		time: 0,
//		anim: -1,
//		isOutAnim: true,
//		});
//		$(element).attr("tipsId",index)
//	
//}
//
///*关闭tips提示信息*/
//function PassValidate(element){
//		var index=$(element).attr("tipsId")
//		layer.close(index)
//}

//弹出验证框
function BatchVd(txt, element) {
    var index, obj = $;
    var tN = $(element)[0].tagName;
    if (tN == "INPUT" || tN == "TEXTAREA") {
        obj = $(element);
    } else if (tN == "SELECT") {
        obj = $(element).next(".layui-form-select")[0];
    }
    index = layer.tips(txt, obj, {
        tips: [1, '#C21A1A'],
        time: 0,
        anim: -1,
        isOutAnim: false,
        tipsMore: true,
        fixed: false
    });
    element.attr("tipsId", index);
    return index;
}

//输入后失去焦点时 单独验证输入框
$("body").on("blur", "input[filters!='']", function() {
    var obj = $, tipsId;
    if ($(this).hasClass("layui-unselect")) {
        var selInpt = $(this).parents(".layui-form-select");
        var item = selInpt.prev("select");
        tipsId = $(item).attr("tipsId");
        obj = item;
    } else {
        tipsId = $(this).attr("tipsId");
        obj = $(this);
    }
    layer.close(tipsId);
    setTimeout(function() {
        Filters(obj);
    }, 300)
})




var timers;
$("body").on("scroll", ".layui-layer-content", function() {
    clearTimeout(timers);
    timers = setTimeout(function() {
        if ($(".layui-layer-tips").length > 0) {
            $(".layui-layer-page").find("button[type=button]").click()
        }
    }, 300);

})



//带过滤的input内容改变时，是否下拉选择状态改为否
$("body").on("keyup", "input[isselect='true']", function() {
    $(this).attr("isselect", "false")
})

//过滤规则，需要扩展直接在case添加规则
function Filters(element) {

    var reg;
    var Text = element.val();
    var IsRequired = element.attr("IsRequired");
    var fItem = element.attr("filters");
    var errorTipsN;
    var requiredTxt = /[\S]+/;
    if (element[0].tagName == "SELECT" && Text == "-1" && element.attr("filters") == "SelectRequired") {
        BatchVd("请选择数据！", element.next().find("input[type='text']"));
    }
    if (IsRequired != undefined && (Text == "" || !requiredTxt.test(Text) || Text == "all")) {
        errorTipsN = BatchVd("此项不能为空！", element);
        return errorTipsN;
    }
    switch (fItem) {
        case "required":
            reg = /[\S]+/;
            if (!reg.test(Text))
                errorTipsN = BatchVd("此项不能为空！", element);
            break;
        case "url":
            reg = /(^#)|(^http(s*):\/\/[^\s]+\.[^\s]+)|(^(\s+)$)/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("链接格式不正确！", element);
            break;
        case "mobile":
            reg = /(^1\d{10}$)|(^(\s+)$)/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("请输入正确的手机号！", element);
            break;
        case "money":
            reg = /^[0-9]+(.[0-9]{1,2})?$/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("请输入正确的金额！", element);
            break;
        case "tel":
            reg = /^((0\d{2,3}-\d{7,8})|(0\d{2,3}\d{7,8})|(1[3587]\d{9})|(\d{7,8}))$/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("请输入正确的电话号码！", element);
            break;
        case "email":
            reg = /(^([a-zA-Z0-9_\.\-])+\@(([a-zA-Z0-9\-])+\.)+([a-zA-Z0-9]{2,4})+$)|(^(\s+)$)/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("邮箱格式不正确！", element);
            break;
        case "date":
            reg = /(^(\d{4})[-\/](\d{1}|0\d{1}|1[0-2])([-\/](\d{1}|0\d{1}|[1-2][0-9]|3[0-1]))*$)|(^(\s+)$)/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("日期格式不正确！", element);
            break;
        case "identity":
            reg = /(^\d{15}$)|(^\d{17}(x|X|\d)$)|(^(\s+)$)/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("请输入正确的身份证号！", element);
            break;
        case "lat":
            reg = /^[0-9]+(.[0-9]{1,10})?$/;
            if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != ""))
                errorTipsN = BatchVd("请输入正确的经纬度！", element);
            break;
        case "fromDrop":
            if (IsRequired != undefined || (element.attr("isselect") != "true" && Text != ""))
                errorTipsN = BatchVd("必须从下拉框中选择数据！", element);
            break;

        case "number_range":
            regNum = /^\d+$/;
            regNul = /^(\s+)$/;
            var range = element.attr("filters-range");
            if ((!regNul.test(Text)) && Text != "") {
                if (!regNum.test(Text))
                    errorTipsN = BatchVd("此项必须输入正数字！", element);
                else {
                    errorTipsN = filterRange(element, Text, range);
                }
            }
            break;
        case "float_range":
            regNum = /^(-?[1-9]\d*\.\d*|-?0\.\d*|[1-9]\d*|-\d?\d*|0)/;
            regNul = /^\d+(\.\d+)?$/;
            var range = element.attr("filters-range");
            if ($.trim(Text) != "") {
                if ((!regNum.test(Text)) || (!regNul.test(Text))) {
                    errorTipsN = BatchVd("此项必须输入数字或者正数！", element);
                } else {
                    errorTipsN = filterRange(element, Text, range);
                }
            }
            break;
        case "number":
            reg = /(^\d+$)|(^(\s+)$)/;
            if (!reg.test(Text))
                errorTipsN = BatchVd("此项必须输入数字！", element);
            break;
        case "max_number":
            reg = /(^\d+$)|(^(-?)\d+$)|(^(\s+)$)/;
            if (!reg.test(Text)) {
                errorTipsN = BatchVd("此项必须输入数字！", element);
                break;
            }
            var min_number = element.attr("min_number");
            var minVal = "";
            if (min_number > 0) {
                minVal = min_number;
            } else {
                var tempObj = $(element).parents(".layui-form:eq(0)").find(min_number);
                var minObj = $($(tempObj)[0]);
                minVal = $(minObj).val();
                if (Text < (minVal - 0) && (minVal - 0) > 0) {
                    var tempVal = element.val();
                    $(element).val(minObj.val());
                    $(minObj).val(tempVal);
                    break;
                }
            }
            if (Text <= (minVal - 0) && (minVal - 0) > 0) {
                errorTipsN = BatchVd("此项值必须小于" + minVal + "的值！", element);
            }

            break;
        case "min_number":
            reg = /(^\d+$)|(^(-?)\d+$)|(^(\s+)$)/;
            if (!reg.test(Text)) {
                errorTipsN = BatchVd("此项必须输入数字！", element);
                break;
            }
            var max_number = element.attr("max_number");
            var maxVal = "";
            if ((max_number - 0).toString() != "NaN") {
                maxVal = max_number;
            } else {
                var tempObj = $(element).parents(".layui-form:eq(0)").find(max_number);
                var maxObj = $($(tempObj)[0]);
                maxVal = maxObj.val();
                if (Text > (maxVal - 0)) {
                    var tempVal = element.val();
                    $(element).val(maxObj.val());
                    $(maxObj).val(tempVal);
                    break;
                }
            }
            if (Text >= (maxVal - 0)) {
                errorTipsN = BatchVd("此项值必须大于" + maxVal + "的值！", element);
            }
            break;
        case "":  //房号
            break;
        //case "number":
        //    reg = /(^\d+$)|(^(\s+)$)/;
        //    if ((!reg.test(Text) && IsRequired != undefined) || (!reg.test(Text) && Text != "")) {
        //        BatchVd("此项必须输入数字！", element);
        //    } else {
        //        var max, min;
        //        var range = element.attr("filters-range");
        //        if (range != undefined && range != "") {
        //            var strs = range.split("-");
        //            min = strs[0] - 0;
        //            max = strs[1] - 0;
        //            var txt = Text - 0;
        //            if (!isNaN(min) && !isNaN(txt)) {
        //                if ((min > txt && IsRequired != undefined) || (min > txt && txt != "")) {
        //                    BatchVd("输入的值不允许小于" + min, element);
        //                }
        //            }
        //            if (!isNaN(max) && !isNaN(txt)) {
        //                if ((max < txt && IsRequired != undefined) || (max < txt && txt != "")) {
        //                    BatchVd("输入的值不允许大于" + max, element);
        //                }

        //            }

        //        }
        //    }
        //    break;
        case "estate_subway":  //楼盘地铁验证专用


            break;
        default:
            break;
    }
    return errorTipsN;
}
//此方法暂提供数值范围使用，禁止外部直接调用
filterRange = function(ele, val, range) {   // 例：0-9  分隔符前为最小值,分隔符后边为最大值  如果只需最大或最小  需保留分隔符不写最大最小值 
    var rangeV = (range || "").split("-");
    var min = (parseFloat(rangeV[0]) || NaN),
        max = (parseFloat(rangeV[1]) || NaN),
        errorTipsN;
    if (min > 0 && val < min) {
        errorTipsN = BatchVd("输入的值不允许小于" + min, ele);
    }
    if (max > 0 && val > max) {
        errorTipsN = BatchVd("输入的值不允许大于" + max, ele);
    }
    return errorTipsN;

}

//将所有A-Z 或a-z转换为小写匹配
filterA_B = function() {

}

//数据加载中动画
function OpenLoading() {
    $("body").append('<div class="ShadowBg"></div>')
    $("body").append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping"> 加载数据中..</span></div>');
}

//展开大图动画
function OpenLoading() {
    parent.$("body").append('<div class="ShadowBg"></div>')
    parent.$("body").append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping"> 正在请求数据..</span></div>');
}


//图片上传中动画
function OpenUpLoadImgLoading() {
    $("body").append('<div class="ShadowBg"></div>')
    $("body").append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping"> 图片上传中..</span></div>');
}

//导入数据动画
function OpenUpLoadFileLoading() {
    $("body").append('<div class="ShadowBg"></div>')
    $("body").append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping"> 数据导入中..</span></div>');
}

//导出数据
function OpenExportFileLoading() {
    $("body").append('<div class="ShadowBg"></div>')
    $("body").append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping"> 数据导出中..</span></div>');
}

//刷新参数数据
function OpenSysParamLoading() {
    $("body").append('<div class="ShadowBg"></div>')
    $("body").append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping"> 正在提交至后台处理..</span></div>');
}

/* start temp 临时 */

//加载动画加载
function loadingshade(setings) {
    var option = {
        body: "body",
        txt: "加载数据中…"
    };
    $.extend(option, setings);
    var $temp = $('<div id="shade_single">');
    $($temp).append('<div class="ShadowBg"></div>');
    $($temp).append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping">' + (option.txt || "数据加载中…") + '</span></div>');
    //$(option.body).append('<div class="ShadowBg"></div>')
    //$("body").append('<div class="spinner"><div class="bounce1"></div> <div class="bounce2"></div><div class="bounce3"></div><span class="uping"> 图片上传中..</span></div>');
    $(option.body).append($temp);
}
//移除加载层
function closeshade() {
    $("#shade_single").remove();
}
/* end temp 临时 */

//关闭加载动画
function CloseLoading() {
    $(".spinner").remove();
    $(".ShadowBg").remove();
    parent.$(".spinner").remove();
    parent.$(".ShadowBg").remove();
}

//关闭图片上传加载动画
function CloseUpLoadImgLoading() {
    $(".spinner").remove();
    $(".ShadowBg").remove();
}
//关闭文件上传加载动画
function CloseUpLoadFileLoading() {
    $(".spinner").remove();
    $(".ShadowBg").remove();
}
//关闭数据导出加载动画
function CloseExportFileLoading() {
    $(".spinner").remove();
    $(".ShadowBg").remove();
}
//关闭刷新参数加载动画
function CloseSysParamLoading() {
    $(".spinner").remove();
    $(".ShadowBg").remove();
}
//显示排序
var Sorting = function(Attribute) {
    for (var i = 1; i <= 50; i++) {
        $(Attribute).append("<option value=" + i + ">" + i + "</option>")
    }
}
//图片信息
var defImgConfig = {
    imageMaxSize: "6MB",//图片最大限制
    imageMinWidth: "600",//图片最小宽度
    imageMinHeight: "400"//图片最小高度
};


function MoveEnd() {
    if ($(".layui-layer-tips").length > 0) {
        layer.closeAll("tips")
        var verifyElem = $(".layui-layer-page").find("input[filters!=''],select[filters!=''],textarea[filters!='']");
        verifyElem.each(function() {
            var index = Filters($(this));
        })
    }
}
/*学校、门店文本ie8下输入限制*/
function textareaStatistics(object, max) {
    $(object).bind("keyup mousedown", function() {
        var temthis = $(this);
        var n = temthis.val().length;
        if (n >= max) {
            temthis.val(temthis.val().substring(0, max));
        }
        temthis.next().html("还能输入<span style='color:#D50000'>" + (max - temthis.val().length) + "</span>个字");
        $(this).blur(function() {
            if (temthis.val().length >= max) {
                temthis.val(temthis.val().substring(0, max));
            }
        });
    });
}
//获取当前日期，格式YYYY-MM-DD
function getNowFormatDay(nowDate) {
    var char = "-";
    if(nowDate == null){
        nowDate = new Date();
    }
    var day = nowDate.getDate();
    var month = nowDate.getMonth() + 1;//注意月份需要+1
    var year = nowDate.getFullYear();
    //补全0，并拼接
    return year + char + completeDate(month) + char +completeDate(day);
}

//获取当前时间，格式YYYY-MM-DD HH:mm:ss
function getNowFormatTime() {
    var nowDate = new Date();
    var colon = ":";
    var h = nowDate.getHours();
    var m = nowDate.getMinutes();
    var s = nowDate.getSeconds();
    //补全0，并拼接
    return getNowFormatDay(nowDate) + " " + completeDate(h) + colon + completeDate(m) + colon + completeDate(s);
}

//补全0
function completeDate(value) {
    return value < 10 ? "0"+value:value;
}
