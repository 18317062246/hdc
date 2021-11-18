/**

 @Name：layui.form 表单组件
 @Author：贤心
 @License：MIT
    
 */

layui.define('layer', function (exports) {
    "use strict";

    var $ = layui.jquery
        , layer = layui.layer
        , hint = layui.hint()
        , device = layui.device()

        , MOD_NAME = 'form', ELEM = '.layui-form', THIS = 'layui-this', SHOW = 'layui-show', HIDE = 'layui-hide', DISABLED = 'layui-disabled'
        , DANGER = 'layui-form-danger', Form = function () {
            var tempF = this;
            this.etipsIndex = 0,
                this.etipClass = 'layui-layer-etips',
                this.etipElem = "." + this.etipClass;
            this.config = {
                scrollBox: null,
                verify: {
                    required:
                        [
                            /[\S]+/
                            , '必填项不能为空'
                        ]
                    //      ,phone: [
                    //        /^1\d{10}$/
                    //        ,'请输入正确的手机号'
                    //      ]
                    //      ,email: [
                    //        /^([a-zA-Z0-9_\.\-])+\@(([a-zA-Z0-9\-])+\.)+([a-zA-Z0-9]{2,4})+$/
                    //        ,'邮箱格式不正确'
                    //      ]
                    //      ,url: [
                    //        /(^#)|(^http(s*):\/\/[^\s]+\.[^\s]+)/
                    //        ,'链接格式不正确'
                    //      ]
                    , number: function (value, item) {
                        if ($.trim(value).length == 0) return;
                        var regExp = /(^\d+$)|(^(\s+)$)/;

                        if (!regExp.test(value)) {
                            return "此处必须为正整数！";
                        }
                    },
                    integer_num: function (value, item) {
                        var regExp = /(^\d+$)|(^(-?)\d+$)/;
                        if (!(/[\S]+/.test(value))) return;
                        if (!regExp.test(value)) {
                            return "此项必须为整数值！";
                        }
                    },
                    rangeInteger_num: function (value, item) {
                        var ert = this.integer_num(value, item);
                        if (ert && ert.length > 0) {
                            return ert;
                        }
                        return this.rangeFloat(value, item);
                    },
                    rangeFloat: function (value, item) {
                        var max = $(item).attr("max");
                        var min = $(item).attr("min");
                        if (!($.trim(value).length > 0)) { return; }
                        if ((value - 0).toString() != "NaN") {
                            if ((max - 0).toString() !== "NaN" && $.trim(max) != "" && (value - 0) > max) {
                                return "值不能大于" + max;
                            }
                            if ((min - 0).toString() != "NaN" && $.trim(min) != "" && (value - 0) < min) {
                                return "值不能小于" + min;
                            }
                        } else {
                            return "请填写完整的数值!";
                        }
                    },
                    float_num: function (value, item) {
                        if ($.trim(value).length == 0) return;
                        if ((value - 0).toString() == "NaN") {
                            return "此项值只能为大于0数值！";
                        }
                        if (!((value - 0) >= 0)) {
                            return "值不能小于0";
                        }
                    },
                    floatNum: function (value, item) {
                        if ($.trim(value).length == 0) return;
                        if ((value - 0).toString() == "NaN") {
                            return "此项值只能为大于0数值！";
                        }
                        if (!((value - 0) > 0)) {
                            return "值必须大于0";
                        }
                    }
                    , phone_mobile: function (value, item) {
                        if ($.trim(value) == 0) return;
                        var regExp = /^1\d{10}$/;
                        if (!regExp.test(value)) {
                            return "请输入正确的手机号(11位)！";
                        }
                    }, phone_num: function (value, item) {
                        if ($.trim(value) == 0) return;
                        var regExp = /^((0\d{2,3}-\d{7,8})|(0\d{2,3}\d{7,8})|(1[3587]\d{9})|(\d{7,8}))$/;;
                        if (!regExp.test(value)) {
                            return "请输入正确的电话号码！";
                        }
                    },
                    required_hid_id_byte_val: function (value, item) { //通版针对正整数的隐藏验证
                        var hidObj = $(item).attr("link"),
                            hidVal = $(item).parent().find(hidObj).val(),
                            tVal = $(item).val();
                        if ($.trim(tVal).length > 0) {
                            if (!(hidVal > 0)) {
                                return "请从下拉选择中选择完整项！";
                            }
                        }
                    },
                    required_selt_pro: function (value, item) {  //此验证做指向性属性验证 -- 针对select  （可扩充类似属性验证）
                        if (value == "0") {
                            return "此项不能为0,请选择一项！";
                        }
                    },
                    keyword: function (value, item) {
                        if ($.trim(value).length == 0) return;
                        var arr = ['中国第一', '全网第一', '销量第一', '排名第一', '第一品牌', 'NO.1', 'TOP1', '独一无二', '全国第一', '遗留', '一天', '仅此一次', '仅此一款', '最后一', '第一', '唯一', '最佳', '最具', '最爱', '最赚', '最优', '最优秀', '最好', '最大', '最大程度', '最高', '最高级', '最高端', '最奢侈', '最低', '最低级', '最低价', '最底', '最便宜', '史上最低价', '最流行', '最受欢迎', '最时尚', '最聚拢', '最符合', '最舒适', '最先', '最先进', '最先进科学', '最后', '最新', '最新技术', '最新科学', '最', '国家级', '国际级', '世界级', '千万级', '百万级', '星级', '5A', '甲级', '超甲级', '终极', '极致', '致极', '极具', '完美', '绝佳', '极佳', '至', '至尊', '至臻', '臻品', '臻致', '臻席', '压轴', '问鼎', '空前', '绝后', '绝版', '无双', '非此莫属', '巅峰', '前所未有', '无人能及', '顶级', '鼎级', '鼎冠', '定鼎', '完美', '翘楚之作', '不可再生', '不可复制', '绝无仅有', '寸土寸金', '淋漓尽致', '无与伦比', '唯一', '卓越', '卓著', '前无古人后无来者', '绝版', '珍稀', '臻稀', '稀少', '绝无仅有', '绝不在有', '稀世珍宝', '千金难求', '世所罕见', '不可多得', '空前绝后', '寥寥无几', '屈指可数', '独家', '独创', '独据', '开发者', '缔造者', '创始者', '发明者', '首个', '首选', '独家', '首发', '首席', '首府', '首选', '首屈一指', '全国首家', '国家领导人', '国门', '国宅', '首次', '填补国内空白', '国际品质', '黄金旺铺', '黄金价值', '黄金地段', '金钱', '金融汇币图片', '外国货币', '大牌', '金牌', '名牌', '王牌', '领先上市', '巨星', '著名', '掌门人', '至尊', '冠军', '王', '之王', '王者楼王', '墅王', '皇家', '世界领先', '领先', '领导者', '领袖', '引领', '创领', '领航', '耀领', '前无古人', '永久', '万能', '百分之百', '特供', '专供', '专家推荐', '点击领奖', '恭喜获奖', '全民免单', '点击有惊喜', '点击获取', '点击转身', '领取奖品', '抽奖', '售罄', '售空', '史上最低价', '疯抢', '抢购', '免首付', '零距离', '肖像', '卡通', '名人', '形象', '学区', '九年制', '12年', '教育无忧', '全程户口', '移民', '风水', '聚财', '宝地', '圣地', '府邸', '龙脉', '神话', '天人', '帝都', '皇城', '皇室', '皇家', '皇族', '王府', '行政', '使馆', '境线', '贵族', '高贵', '上流', '富人', '名门', '阶层', '阶级', '冬奥会', '奥运会', '残奥会', '运动会', '双十一', '升值', '价值', '千亿', '众筹', '抄涨', '潜力', '赚到', '得房率', '亩', '公里', '平方米', '热销', '绿化率', '容积率', '热销', '直达', '地铁上盖', '公园', '商场', '万达', '机场', 'CBD', '核心', '中枢', '重点', '腹地', '地标', '城市中央', '凌驾于世界之上', '几天几夜', '倒计时', '趁现在', '就', '仅限', '周末', '周年庆', '特惠趴', '购物大趴', '闪购', '随时结束', '随时涨价', '马上降价', '投资回报', '距离', '车程', '分钟', '精装房', '豪华装修', '精装修', '领先', '领导', '牌', '星', '掌', '冠', '王', '皇', '黄金', '铺', '首', '国家', '领导人', '首次', '空白', '品质', '开发', '发明', '缔造', '创始', '绝', '罕见', '屈指', '第一', '国家', '国际', '世界', '升值潜力无限', '商住两用', '买一层送一层', '全款收房', '龙头企业', '行业领导者', '行业领军者', '行业龙头', '商住一体', '商住两用', '商住', '升值', '潜力无限', '未来无限可能', '价格可谈', '价格可大谈'];
                        var reg = new RegExp(arr.join('|'));
                        var matchs = value.match(reg);
                        if (matchs) {
                            return "请不要输入关键字[" + matchs + "]";
                        }
                    }
                    //      ,date: [
                    //        /^(\d{4})[-\/](\d{1}|0\d{1}|1[0-2])([-\/](\d{1}|0\d{1}|[1-2][0-9]|3[0-1]))*$/
                    //        ,'日期格式不正确'
                    //      ]
                    //      ,identity: [
                    //        /(^\d{15}$)|(^\d{17}(x|X|\d)$)/
                    //        ,'请输入正确的身份证号'
                    //      ]
                }
            };
        };

    Form.prototype.tempEtipsTlmp = function (msg) {
        var tlmpC = $('<div class="layui-layer-etips-content" type="" style="background-color: rgb(194, 26, 26);white-space: nowrap;">----</div>');
        var point = $('<i class="etips-direction layui-layer-TipsG layui-layer-TipsT" style="border-right-color: rgb(194, 26, 26);"></i>');
        var tlmpBox = $('<div class="layui-layer layui-layer-tips"></div>');
        tlmpBox.addClass(this.etipClass);
        tlmpBox.css({
            "position": "absolute",
            "z-index": "99999"
        });
        tlmpBox.attr("type", "etips");
        tlmpC.text(msg);
        return tlmpBox.append(tlmpC).append(point);
    }

    Form.prototype.LoadInit = function (elm, callback) {
        var ELEM = '.layui-form';
        var tform = $(ELEM);
        if (elm) {
            tform = tform.filter(elm);
        }
        if (typeof callback === "function") {
            var vElem = ':*[lay-verify]', verifyItems = tform.find(vElem) //获取需要校验的元素
                , fieldElem = tform.find('input,select,textarea'); //获取所有表单域
            callback(this, vElem, verifyItems, fieldElem, elm); //this:当前执行form对象 vElem:验证属性元素 verifyItems:校验元素 fieldElem:表单元素 elm: 当前元素
        }

    }

    Form.prototype.LoadInitDef = function (bdy, callback) {
        var txbody = $.trim(bdy).length > 0 ? bdy : "body", vElem = ':*[lay-verify]';
        callback(this, txbody, vElem);
    }

    Form.prototype.tempTipsChk = function (msgOpt, obj) {
        var mOpt = {
            vtype: "",
            msg: ""
        };
        if (typeof msgOpt === "object") {
            $.extend(mOpt, msgOpt);
        } else if (typeof msgOpt === "string") {
            $.extend(mOpt, { msg: msgOpt });
        }
        if (!$(obj)[0]) { return; }
        var tp = $(obj).parent();
        var etipsL = tp.find(this.etipElem);
        if (etipsL.length > 0) {
            if ($.trim(mOpt.msg).length == 0) {
                var tvtype = mOpt.vtype + "-" + $(obj).attr("name");
                etipsL.filter('[type="' + tvtype + '"]').remove();
            } else {
                var etipsI = $(etipsL[0]);
                etipsI.attr("type", mOpt.vtype);
                $(etipsI).find(".layui-layer-content").text(mOpt.msg);
            }
            return;
        }
        this.tempEtips(mOpt, obj);
    }


    Form.prototype.tempEtips = function (msgOpt, obj) {

        var screen_box = $(obj).parents("[screen-scroll-box]:eq(0)");
        $(obj).addClass(DANGER);
        var mOpt = {
            vtype: "",
            msg: "",
            labt: null  //true 此表示为临时展示，第一次验证不通过替换显示、通过自动销毁 false or null 默认验证
        };
        if (typeof msgOpt === "object") {
            $.extend(mOpt, msgOpt);
        } else if (typeof msgOpt === "string") {
            $.extend(mOpt, { msg: msgOpt });
        }
        if ($.trim(mOpt.msg).length == 0) { return; }
        if (!$(obj)[0]) { return; }

        var tp = $(obj).parent();
        var etipsL = tp.find(this.etipElem);
        var tvtype = mOpt.vtype + "-" + $(obj).attr("name");

        var item = $(obj)[0];
        if (item.tagName == "SELECT" && $(item).is(":hidden")) {
            obj = $(obj).next();
        }

        if (etipsL.length > 0) {
            var etipsI = $(etipsL[0]);
            etipsI.attr("type", tvtype);
            $(etipsI).find(".layui-layer-etips-content").text(mOpt.msg);
            Form.setPositionFix(screen_box, obj, etipsI);
            return;
        }
        //var sbfObj = $(screen_box);
        //var sbfPosition = {   //当前验证容器区域定位
        //    isHav:false,
        //    ftop: 0,
        //    fleft: 0,
        //    width: 0,
        //    height:  0
        //};

        //if (sbfObj) {
        //    sbfPosition.width = $(sbfObj).width() || 0;
        //    sbfPosition.height = $(sbfObj).height() || 0;
        //    var sbfTemp = sbfObj.offset();
        //    if (sbfTemp) {
        //        sbfPosition.isHav = true;
        //        sbfPosition.ftop = sbfTemp.top || 0;
        //        sbfPosition.fleft = sbfTemp.left || 0;
        //    }
        //}

        //var tfObj = $(obj);
        //var tfPostion = {  //当前定位坐标
        //    top: 0,
        //    left: 0,
        //    ftop: 0,
        //    fleft: 0,
        //    width: 0,
        //    height: 0  //no margin
        //};
        //if (tfObj) {
        //    tfPostion.width = $(tfObj).outerWidth() || 0;
        //    tfPostion.height = $(tfObj).outerHeight() || 0;
        //    var tfTempP = $(tfObj).position();
        //    if (tfTempP){
        //        tfPostion.top = tfTempP.top;
        //        tfPostion.left = tfTempP.left;
        //    }
        //    var tfTempF = $(tfObj).offset();
        //    if (tfTempF) {
        //        tfPostion.ftop = tfTempF.top;
        //        tfPostion.fleft = tfTempF.left;
        //    }
        //}


        //var fixPosition = {
        //    top: 0,
        //    left:0
        //};

        var tempEtipsT = this.tempEtipsTlmp(mOpt.msg);
        tempEtipsT.attr("type", tvtype);
        tempEtipsT.attr("labt", mOpt.labt);
        tp.append(tempEtipsT);
        Form.setPositionFix(screen_box, $(obj), tempEtipsT);
        //var msgObj = {
        //    width: $(tempEtipsT).width(),
        //    height: $(tempEtipsT).height()
        //};

        //var msgfObj = $(tempEtipsT);

        //var msgfPosition = {
        //    top: $(tempEtipsT).position().top || 0,
        //    left: $(tempEtipsT).position().left || 0,
        //    width: 0,
        //    height:0
        //};

        //if (msgfObj) {
        //    msgfPosition.width = $(msgfObj).width() || 0;
        //    msgfPosition.height = $(msgfObj).height() || 0;
        //    var msgfTempP = $(msgfObj).position();
        //    if (msgfTempP) {
        //        msgfPosition.top = msgfTempP.top || 0 ;
        //        msgfPosition.left = msgfTempP.left || 0 ;
        //    }
        //}

        //    var orien = 0;  // 用于定位表示 1:top 3:left 2:bottom 4:right
        //    if ((tfPostion.ftop - (msgfPosition.height + 8)) > sbfPosition.ftop) { // top   
        //        orien = 1;  //top
        //    } else if (tfPostion.ftop + (msgfPosition.height + 8) + tfPostion.height < (sbfPosition.height + sbfPosition.ftop)) {
        //        orien = 2; // bottom
        //    } else {
        //        orien = 1;
        //    }
        //    var asset = 0;  // 用与横向宽度计算 1:


        //    /* start msg 位置定位 */
        //    if (orien == 2) {
        //        // msgObj.heigth + 8 [显示信息占位显示高度]
        //        fixPosition.top = (tfPostion.top + (tfPostion.height + 8));
        //        $(tempEtipsT).find("i.etips-direction").removeClass("layui-layer-TipsB").addClass("layui-layer-TipsB");
        //    } else {
        //        // msgObj.heigth + 8 [显示信息占位显示高度]
        //        fixPosition.top = (tfPostion.top - (msgfPosition.height + 8));
        //        $(tempEtipsT).find("etips-direction").removeClass("layui-layer-TipsT").addClass("layui-layer-TipsT");
        //    }

        //    if (sbfPosition.isHav) {

        //        /* fixPosition 横向显示 先二分显示 左右移动 【此处左右显示暂时够展示区域 （暂无考虑限宽）】*/
        //        var tpfW = (tfPostion.fleft + msgfPosition.width + tfPostion.width / 2) - (sbfPosition.fleft + sbfPosition.width);  // 2分显示
        //        //var tpW = tfPostion.width - msgfPosition.width;
        //        if (tpfW > 0) {  //此处已超出二分显示 left move
        //            var tpW = tpfW - (tfPostion.width / 2);
        //            if (tpW > 0) {
        //                fixPosition.left = (tfPostion.left - tpW);
        //            } else {
        //                fixPosition.left = (tfPostion.left - tpW);
        //            }

        //        } else {
        //            fixPosition.left = (tfPostion.left + tfPostion.width / 2);
        //        }

        //        /* end */
        //    } else {
        //        fixPosition.left = (tfPostion.left + tfPostion.width / 2);
        //    }

        //tempEtipsT.css({
        //    top: fixPosition.top + "px",
        //    left: fixPosition.left + "px"
        //});
    }

    //当前etips 定位
    Form.setPositionFix = function (screen_box, thisObj, etipsObj) {

        var tempEtipsT = $(etipsObj);
        var obj = $(thisObj);
        var sbfObj = $(screen_box);
        var sbfPosition = {   //当前验证容器区域定位
            isHav: false,
            ftop: 0,
            fleft: 0,
            width: 0,
            height: 0
        };

        if (sbfObj) {
            sbfPosition.width = $(sbfObj).width() || 0;
            sbfPosition.height = $(sbfObj).height() || 0;
            var sbfTemp = sbfObj.offset();
            if (sbfTemp) {
                sbfPosition.isHav = true;
                sbfPosition.ftop = sbfTemp.top || 0;
                sbfPosition.fleft = sbfTemp.left || 0;
            }
        }

        var tfObj = $(obj);
        var tfPostion = {  //当前定位坐标
            top: 0,
            left: 0,
            ftop: 0,
            fleft: 0,
            width: 0,
            height: 0  //no margin
        };
        if (tfObj) {
            tfPostion.width = $(tfObj).outerWidth() || 0;
            tfPostion.height = $(tfObj).outerHeight() || 0;
            var tfTempP = $(tfObj).position();
            if (tfTempP) {
                tfPostion.top = tfTempP.top;
                tfPostion.left = tfTempP.left;
            }
            var tfTempF = $(tfObj).offset();
            if (tfTempF) {
                tfPostion.ftop = tfTempF.top;
                tfPostion.fleft = tfTempF.left;
            }
        }


        var fixPosition = {
            top: 0,
            left: 0
        };

        var msgfObj = $(tempEtipsT);

        var msgfPosition = {
            top: $(tempEtipsT).position().top || 0,
            left: $(tempEtipsT).position().left || 0,
            width: 0,
            height: 0
        };

        if (msgfObj) {
            msgfPosition.width = $(msgfObj).width() || 0;
            msgfPosition.height = $(msgfObj).height() || 0;
            var msgfTempP = $(msgfObj).position();
            if (msgfTempP) {
                msgfPosition.top = msgfTempP.top || 0;
                msgfPosition.left = msgfTempP.left || 0;
            }
        }

        var orien = 0;  // 用于定位表示 1:top 3:left 2:bottom 4:right
        if ((tfPostion.ftop - (msgfPosition.height + 8)) > sbfPosition.ftop) { // top   
            orien = 1;  //top
        } else if (tfPostion.ftop + (msgfPosition.height + 8) + tfPostion.height < (sbfPosition.height + sbfPosition.ftop)) {
            orien = 2; // bottom
        } else {
            orien = 1;
        }
        var asset = 0;  // 用与横向宽度计算 1:


        /* start msg 位置定位 */
        if (orien == 2) {
            // msgObj.heigth + 8 [显示信息占位显示高度]
            fixPosition.top = (tfPostion.top + (tfPostion.height + 8));
            $(tempEtipsT).find("i.etips-direction").removeClass("layui-layer-TipsB").addClass("layui-layer-TipsB");
        } else {
            // msgObj.heigth + 8 [显示信息占位显示高度]
            fixPosition.top = (tfPostion.top - (msgfPosition.height + 8));
            $(tempEtipsT).find("etips-direction").removeClass("layui-layer-TipsT").addClass("layui-layer-TipsT");
        }

        if (sbfPosition.isHav) {

            /* fixPosition 横向显示 先二分显示 左右移动 【此处左右显示暂时够展示区域 （暂无考虑限宽）】*/
            var tpfW = (tfPostion.fleft + msgfPosition.width + tfPostion.width / 2) - (sbfPosition.fleft + sbfPosition.width);  // 2分显示
            //var tpW = tfPostion.width - msgfPosition.width;
            if (tpfW > 0) {  //此处已超出二分显示 left move
                var tpW = tpfW - (tfPostion.width / 2);
                fixPosition.left = (tfPostion.left - tpW);

            } else {
                fixPosition.left = (tfPostion.left + tfPostion.width / 2);
            }

            /* end */
        } else {
            fixPosition.left = (tfPostion.left + tfPostion.width / 2);
        }

        tempEtipsT.css({
            top: fixPosition.top + "px",
            left: fixPosition.left + "px"
        });
    }

    Form.prototype.eTipsClose = function (obj, vtype) {
        $(obj).removeClass(DANGER);
        var tp = $(obj).parent();
        var etipsL = tp.find(this.etipElem);
        if ($.trim(vtype).length > 0) {
            var tvtype = vtype + "-" + $(obj).attr("name");
            var etipsI = etipsL.filter('[type="' + tvtype + '"]');
            if (etipsI && etipsI.length > 0) {
                etipsI.remove();
            } else if (etipsL.filter('[labt="true"]').length > 0) {
                etipsL.remove();
            }
        } else if (etipsL.length > 0) {
            $(etipsL).remove();
        }
    }

    //全局设置
    Form.prototype.set = function (options) {
        var that = this;
        $.extend(true, that.config, options);
        return that;
    };

    //验证规则设定
    Form.prototype.verify = function (settings) {
        var that = this;
        $.extend(true, that.config.verify, settings);
        return that;
    };

    //表单事件监听
    Form.prototype.on = function (events, callback) {
        return layui.onevent(MOD_NAME, events, callback);
    };

    //表单控件渲染
    Form.prototype.render = function (type) {
        var that = this, items = {

            //下拉选择框
            select: function () {
                var TIPS = '请选择', CLASS = 'layui-form-select', TITLE = 'layui-select-title'
                    , NONE = 'layui-select-none', initValue = '', thatInput

                    , selects = $(ELEM).find('select'), hide = function (e, clear) {
                        if (!$(e.target).parent().hasClass(TITLE) || clear) {
                            $('.' + CLASS).removeClass(CLASS + 'ed');
                            thatInput && initValue && thatInput.val(initValue);
                        }
                        thatInput = null;
                    }

                    , events = function (reElem, disabled, isSearch) {
                        var select = $(this)
                            , title = reElem.find('.' + TITLE)
                            , input = title.find('input')
                            , dl = reElem.find('dl')
                            , dds = dl.children('dd')


                        if (disabled) return;

                        //展开下拉
                        var showDown = function () {
                            reElem.addClass(CLASS + 'ed');
                            dds.removeClass(HIDE);
                        }, hideDown = function () {
                            reElem.removeClass(CLASS + 'ed');
                            input.blur();

                            notOption(input.val(), function (none) {
                                if (none) {
                                    initValue = dl.find('.' + THIS).html();
                                    input && input.val(initValue);
                                }
                            });
                        };

                        //点击标题区域
                        title.on('click', function (e) {
                            reElem.hasClass(CLASS + 'ed') ? (
                                hideDown()
                            ) : (
                                    hide(e, true),
                                    showDown()
                                );
                            dl.find('.' + NONE).remove();
                        });

                        //点击箭头获取焦点
                        title.find('.layui-edge').on('click', function () {
                            input.focus();
                        });

                        //键盘事件
                        input.on('keyup', function (e) {
                            var keyCode = e.keyCode;
                            //Tab键
                            if (keyCode === 9) {
                                showDown();
                            }
                        }).on('keydown', function (e) {
                            var keyCode = e.keyCode;
                            //Tab键
                            if (keyCode === 9) {
                                hideDown();
                            } else if (keyCode === 13) { //回车键
                                e.preventDefault();
                            }
                        });

                        //检测值是否不属于select项
                        var notOption = function (value, callback, origin) {
                            var num = 0;
                            layui.each(dds, function () {
                                var othis = $(this)
                                    , text = othis.text()
                                    , not = text.indexOf(value) === -1;
                                if (value === '' || (origin === 'blur') ? value !== text : not) num++;
                                origin === 'keyup' && othis[not ? 'addClass' : 'removeClass'](HIDE);
                            });
                            var none = num === dds.length;
                            return callback(none), none;
                        };

                        //搜索匹配
                        var search = function (e) {
                            var value = this.value, keyCode = e.keyCode;

                            if (keyCode === 9 || keyCode === 13
                                || keyCode === 37 || keyCode === 38
                                || keyCode === 39 || keyCode === 40
                            ) {
                                return false;
                            }

                            notOption(value, function (none) {
                                if (none) {
                                    dl.find('.' + NONE)[0] || dl.append('<p class="' + NONE + '">无匹配项</p>');
                                } else {
                                    dl.find('.' + NONE).remove();
                                }
                            }, 'keyup');

                            if (value === '') {
                                dl.find('.' + NONE).remove();
                            }
                        };
                        if (isSearch) {
                            input.on('keyup', search).on('blur', function (e) {
                                thatInput = input;
                                initValue = dl.find('.' + THIS).html();
                                setTimeout(function () {
                                    notOption(input.val(), function (none) {
                                        if (none && !initValue) {
                                            input.val('');
                                        }
                                    }, 'blur');
                                }, 200);
                            });
                        }

                        //选择
                        dds.on('click', function () {
                            var othis = $(this), value = othis.attr('lay-value');
                            var filter = select.attr('lay-filter'); //获取过滤器
                            if (othis.hasClass(DISABLED)) return false;

                            /* start bing select even temp 2017年6月13日13:41:26*/
                            var tempV = select.val();
                            /* end bing select even temp */
                            select.val(value).removeClass('layui-form-danger'), input.val(othis.text());
                            /* start bing select even 2017年6月13日13:41:26*/
                            if (tempV != value) {
                                select.change();
                            }
                            /* end bind select even */
                            othis.addClass(THIS).siblings().removeClass(THIS);
                            layui.event.call(this, MOD_NAME, 'select(' + filter + ')', {
                                elem: select[0]
                                , value: value
                                , othis: reElem
                            });

                            hideDown();

                            return false;
                        });

                        reElem.find('dl>dt').on('click', function (e) {
                            return false;
                        });

                        //关闭下拉
                        $(document).off('click', hide).on('click', hide);
                    }

                selects.each(function (index, select) {
                    var othis = $(this), hasRender = othis.next('.' + CLASS), disabled = this.disabled;
                    var value = select.value, selected = $(select.options[select.selectedIndex]); //获取当前选中项

                    if (typeof othis.attr('lay-ignore') === 'string') return othis.show();

                    var isSearch = typeof othis.attr('lay-search') === 'string';

                    //替代元素
                    var reElem = $(['<div class="layui-unselect ' + CLASS + (disabled ? ' layui-select-disabled' : '') + '">'
                        , '<div class="' + TITLE + '"><input type="text" placeholder="' + (select.options[0].innerHTML ? select.options[0].innerHTML : TIPS) + '" value="' + (value ? selected.html() : '') + '" ' + (isSearch ? '' : 'readonly') + ' class="layui-input layui-unselect' + (disabled ? (' ' + DISABLED) : '') + '">'
                        , '<i class="layui-edge"></i></div>'
                        , '<dl class="layui-anim layui-anim-upbit' + (othis.find('optgroup')[0] ? ' layui-select-group' : '') + '">' + function (options) {
                            var arr = [];
                            layui.each(options, function (index, item) {
                                if (index === 0 && !item.value) return;
                                if (item.tagName.toLowerCase() === 'optgroup') {
                                    arr.push('<dt>' + item.label + '</dt>');
                                } else {
                                    arr.push('<dd  title="' + item.innerHTML + '"  lay-value="' + item.value + '" class="' + (value === item.value ? THIS : '') + (item.disabled ? (' ' + DISABLED) : '') + '">' + item.innerHTML + '</dd>');
                                }
                            });
                            return arr.join('');
                        }(othis.find('*')) + '</dl>'
                        , '</div>'].join(''));

                    hasRender[0] && hasRender.remove(); //如果已经渲染，则Rerender
                    othis.after(reElem);
                    events.call(this, reElem, disabled, isSearch);
                });
            }
            //复选框/开关
            , checkbox: function () {
                var CLASS = {
                    checkbox: ['layui-form-checkbox', 'layui-form-checked', 'checkbox']
                    , _switch: ['layui-form-switch', 'layui-form-onswitch', 'switch']
                }
                    , checks = $(ELEM).find('input[type=checkbox]')

                    , events = function (reElem, RE_CLASS) {
                        var check = $(this);

                        //勾选
                        reElem.on('click', function () {
                            var filter = check.attr('lay-filter') //获取过滤器
                                , text = (check.attr('lay-text') || '').split('|');

                            if (check[0].disabled) return;

                            check[0].checked ? (
                                check[0].checked = false
                                , reElem.removeClass(RE_CLASS[1]).find('em').text(text[1])
                            ) : (
                                    check[0].checked = true
                                    , reElem.addClass(RE_CLASS[1]).find('em').text(text[0])
                                );

                            layui.event.call(check[0], MOD_NAME, RE_CLASS[2] + '(' + filter + ')', {
                                elem: check[0]
                                , value: check[0].value
                                , othis: reElem
                            });
                        });
                    }

                checks.each(function (index, check) {
                    var othis = $(this), skin = othis.attr('lay-skin')
                        , text = (othis.attr('lay-text') || '').split('|'), disabled = this.disabled;
                    if (skin === 'switch') skin = '_' + skin;
                    var RE_CLASS = CLASS[skin] || CLASS.checkbox;

                    if (typeof othis.attr('lay-ignore') === 'string') return othis.show();

                    //替代元素
                    var hasRender = othis.next('.' + RE_CLASS[0]);
                    var reElem = $(['<div class="layui-unselect ' + RE_CLASS[0] + (
                        check.checked ? (' ' + RE_CLASS[1]) : '') + (disabled ? ' layui-checkbox-disbaled ' + DISABLED : '') + '" lay-skin="' + (skin || '') + '">'
                        , {
                            _switch: '<em>' + ((check.checked ? text[0] : text[1]) || '') + '</em><i></i>'
                        }[skin] || ((check.title.replace(/\s/g, '') ? ('<span>' + check.title + '</span>') : '') + '<i class="layui-icon">' + (skin ? '&#xe605;' : '&#xe618;') + '</i>')
                        , '</div>'].join(''));

                    hasRender[0] && hasRender.remove(); //如果已经渲染，则Rerender
                    othis.after(reElem);
                    events.call(this, reElem, RE_CLASS);
                });
            }
            //单选框
            , radio: function () {
                var CLASS = 'layui-form-radio', ICON = ['&#xe643;', '&#xe63f;']
                    , radios = $(ELEM).find('input[type=radio]')

                    , events = function (reElem) {
                        var radio = $(this), ANIM = 'layui-anim-scaleSpring';

                        reElem.on('click', function () {
                            radio.click();
                            var name = radio[0].name, forms = radio.parents(ELEM + ":eq(0)");
                            var filter = radio.attr('lay-filter'); //获取过滤器
                            var sameRadio = forms.find('input[name=' + name.replace(/(\.|#|\[|\])/g, '\\$1') + ']'); //找到相同name的兄弟

                            if (radio[0].disabled) return;

                            layui.each(sameRadio, function () {
                                var next = $(this).next('.' + CLASS);
                                this.checked = false;
                                next.removeClass(CLASS + 'ed');
                                next.find('.layui-icon').removeClass(ANIM).html(ICON[1]);
                            });

                            radio[0].checked = true;
                            reElem.addClass(CLASS + 'ed');
                            reElem.find('.layui-icon').addClass(ANIM).html(ICON[0]);

                            layui.event.call(radio[0], MOD_NAME, 'radio(' + filter + ')', {
                                elem: radio[0]
                                , value: radio[0].value
                                , othis: reElem
                            });
                        });
                    };

                radios.each(function (index, radio) {
                    var othis = $(this), hasRender = othis.next('.' + CLASS), disabled = this.disabled;

                    if (typeof othis.attr('lay-ignore') === 'string') return othis.show();

                    //替代元素
                    var reElem = $(['<div class="layui-unselect ' + CLASS + (radio.checked ? (' ' + CLASS + 'ed') : '') + (disabled ? ' layui-radio-disbaled ' + DISABLED : '') + '">'
                        , '<i class="layui-anim layui-icon">' + ICON[radio.checked ? 0 : 1] + '</i>'
                        , '<span>' + (radio.title || '未命名') + '</span>'
                        , '</div>'].join(''));

                    hasRender[0] && hasRender.remove(); //如果已经渲染，则Rerender
                    othis.after(reElem);
                    events.call(this, reElem);
                });
            }
        };
        type ? (
            items[type] ? items[type]() : hint.error('不支持的' + type + '表单渲染')
        ) : layui.each(items, function (index, item) {
            item();
        });
        return that;
    };

    //表单提交校验
    var submit = function () {
        var button = $(this), DANGER = 'layui-form-danger', field = [], aFields = {}, elem = button.parents(ELEM)[0]
            , verifyElem = verifyElem //获取需要校验的元素
            , formElem = button.parents('form')[0] //获取当前所在的form元素，如果存在的话
            , fieldElem = $(elem).find('input,select,textarea') //获取所有表单域
            , filter = button.attr('lay-filter'); //获取过滤器
        layer.closeAll("tips")
        var verifyElem = [], isfocus = false;
        //if ($("body .layui-layer-page").length > 0) {
        //verifyElem = $(".layui-layer-page input[filters!=''],.layui-layer-page select[filters!=''],.layui-layer-page textarea[filters!='']");
        verifyElem = $(elem).find("input[filters!=''],select[filters!=''],textarea[filters!='']");
        verifyElem.each(function () {
            var index = Filters($(this));
            if (index > 0 && !isfocus) { isfocus = true; $(this).focus(); }
        })
        //} else {
        //    //verifyElem = $("input[filters!=''],select[filters!=''],textarea[filters!='']");
        //    verifyElem = $(elem).find("input[filters!=''],select[filters!=''],textarea[filters!='']");
        //    verifyElem.each(function () {
        //        var index = Filters($(this));
        //        if (index > 0 && !isfocus) { isfocus = true; $(this).focus(); }
        //    })
        //}

        if ($(".layui-layer-tips").length > 0) {
            return false;
        }

        //  var button = $(this), verify = form.config.verify, stop = null
        //  ,DANGER = 'layui-form-danger', field = {} ,elem = button.parents(ELEM)
        //  
        //  ,verifyElem = elem.find('*[lay-verify]') //获取需要校验的元素
        //  ,formElem = button.parents('form')[0] //获取当前所在的form元素，如果存在的话
        //  ,fieldElem = elem.find('input,select,textarea') //获取所有表单域
        //  ,filter = button.attr('lay-filter'); //获取过滤器
        // 

        //  //开始校验
        //  layui.each(verifyElem, function(_, item){
        //       var othis = $(this), ver = othis.attr('lay-verify').split('|');
        //       var tips = '', value = othis.val();
        //       othis.removeClass(DANGER);
        //       layui.each(ver, function(_, thisVer){
        //         var isFn = typeof verify[thisVer] === 'function';
        //         if(verify[thisVer] && (isFn ? tips = verify[thisVer](value, item) : !verify[thisVer][0].test(value)) ){
        //           layer.msg(tips || verify[thisVer][1], {
        //             icon: 5
        //             ,shift: 6
        //           });
        //           //非移动设备自动定位焦点
        //           if(!device.android && !device.ios){
        //             item.focus();
        //           }
        //           othis.addClass(DANGER);
        //           return stop = true;
        //         }
        //       });
        //       if(stop) return stop; 
        //  });
        //  
        //  if(stop) return false;
        //  
        layui.each(fieldElem, function (_, item) {
            if (!item.name) return;
            if (/^checkbox|radio$/.test(item.type) && !item.checked) return;
            //field[item.name] = item.value;
            field[field.length] = { "name": item.name, "value": item.value };
            aFields[item.name] = item.value;
        });

        //form提交事件
        return layui.event.call(this, MOD_NAME, 'submit(' + filter + ')', {
            elem: this
            , form: formElem
            , field: field
            , aFields: aFields
        });
    };

    Form.prototype.chkVerity1 = function (verifyElemObj) {
        var verify = form.config.verify,
            DANGER = "layui-form-danger",
            focusIndex = 0;
        layui.each(verifyElemObj, function (idx, item) {
            var othis = $(this),
                ver = (othis.attr("lay-verify") || "").split("|"), tips = "",
                value = othis.val();
            for (var i = 0; i < ver; i++) {
                var verifyItem = verify[ver[i]];
                if (!verifyItem) continue;
                othis.removeClass(DANGER);
                var isFn = typeof verifyItem === 'function';
                if (verifyItem && (isFn ? tips = verifyItem(value, item) : !verifyItem[0].test(value))) {
                    ++focusIndex;
                    form.config.etips(tips || verifyItem, othis, tipsElem, ver);

                    //非移动设备自动定位焦点
                    if (!device.android && !device.ios && focusIndex == 1) {
                        item.focus();
                    }
                    othis.addClass(DANGER);
                } else {

                    form.config.close(othis.attr("etips"), othis.attr("etips-type"));
                    othis.removeClass(DANGER);
                }
            }

        });
    }

    Form.prototype.chkVerify = function (obj, labt) {
        var verify = form.config.verify,
            chkVerify = true;  //验证是否通过
        var othis = $(obj), ver = othis.attr('lay-verify').split('|');
        var tips = '', value = othis.val();
        othis.removeClass(DANGER);
        $.each(ver, function (_, thisVer) {
            var isFn = typeof verify[thisVer] === 'function';
            if (verify[thisVer] && (isFn ? tips = verify[thisVer](value, othis) : (!verify[thisVer][0].test(value) || value == "all" || value == "no"))) {
                chkVerify = false;
                form.tempEtips({ vtype: thisVer, msg: tips || verify[thisVer][1], labt: labt }, othis);

                //非移动设备自动定位焦点
                //if (!device.android && !device.ios && focusIndex <= 1 && isf) {
                //    othis.focus();
                //}暂无考虑移动设备

                //if (focusIndex <= 1 && isf) {
                //    othis.focus();
                //}
                //othis.addClass(DANGER);
                return false;
            } else {
                chkVerify = true;
                form.eTipsClose(othis, thisVer);
                //othis.removeClass(DANGER);
            }
        });
        return chkVerify;
    }

    //表单提交校验
    var _submit = function () {
        var button = $(this), verify = form.config.verify, aFields = {}, field = [], elem = button.parents(ELEM + ":eq(0)")

            , verifyElem = elem.find('*[lay-verify]') //获取需要校验的元素
            , formElem = button.parents('form')[0] //获取当前所在的form元素，如果存在的话
            , fieldElem = elem.find('input,select,textarea') //获取所有表单域
            , filter = button.attr('lay-filter'); //获取过滤器
        var focusChk = false;

        //开始校验
        layui.each(verifyElem, function (_, item) {
            var temChk = form.chkVerify(this);
            if (!focusChk && !temChk) {
                focusChk = !temChk;
                $(this).focus();
            }
        });

        var isVerifyC = $(elem).find(form.etipElem);
        if (isVerifyC.length > 0) {
            return;
        }

        layui.each(fieldElem, function (_, item) {
            if (!item.name) return;
            if (/^checkbox|radio$/.test(item.type) && !item.checked) return;
            field[field.length] = { "name": item.name, "value": item.value };
            aFields[item.name] = item.value;
        });

        //获取字段
        return layui.event.call(this, MOD_NAME, 'submit(' + filter + ')', {
            elem: this
            , form: formElem
            , field: field
            , aFields: aFields
        });
    };


    //自动完成渲染
    var form = new Form(), dom = $(document);
    form.render();

    //表单reset重置渲染
    dom.on('reset', ELEM, function () {
        setTimeout(function () {
            form.render();
        }, 50);
    });

    //表单提交事件
    dom.on('submit', ELEM, submit)     //针对input type="submit"事件侦听
        .on('click', '*[lay-submit]', submit)
        .on('click', "*[lay-submit_ext]", _submit);   //此处针对非input:submit(或[lay-submit]属性)提交侦听事件

    exports(MOD_NAME, function (options) {
        return form.set(options);
    });
});


