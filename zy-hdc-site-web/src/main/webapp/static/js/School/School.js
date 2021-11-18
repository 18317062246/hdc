/// <reference path="../../lib/jquery.min.js" />

$(function () {
    var i = 0;
    var kid;
    var CheckDeleSch = "";
    var ckeckschid;
    var checkzjbj = 0;
    var schooltypelist = "";/*学校类型列表 用于点击学校类型做查询*/
    var sctype = 0;
    var index = 1;/*当前页码*/
    var SchoolName = "";/*学校Name*/
    var UpTime = ""; /*更新时间*/
    var CrTime = "";/*创建时间*/
    var closeIndex;/*用于关闭弹出层*/
    var listqx = "";
    var pagecount = "";
    var pagezt = 0;
    var SchName = "";
    var SchNameUpload = "";/*用于保存图片路径*/
    var SchoolGrade = "";
    var SchoolTypeview = "";
    var DistrictName = "";
    var SchoolProperty = "";
    var DataCount = 0;
    var imageCount = 0;
    var DeleteSta = function () {
        CheckDeleSch = "";
        listqx = "";
        ckeckschid = null;
        kid = null;
    };
    $(".layui-field-box a").eq(3).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    /*搜索/加载*/
    var ShcoolLoab = function () {
        OpenLoading();
        $(".allData").prop("checked", false);
        $.ajax({
            type: "POST",
            url: "/SchoolManage/dic-searchschool",
            data: { "SchoolType": sctype, "Index": index, "schoolName": SchoolName, "schooltypeList": schooltypelist, "districtName": DistrictName },
            success: function (res) {
                CloseLoading();
                if (res != null) {
                    if (res.Message != null) {
                        layui.use(['layer', 'form'], function () { layer.msg(res.Message, { icon: 2 }); });
                        CloseLoading();
                        return;
                    }
                    $(".loabinfo").empty();
                    if ($(res["Data"]).length > 0) {
                        $(res["Data"]).each(function (index, value) {
                            var time = res["Data"][index].UpdateTime;
                            var timestr = new Date(parseInt(time) * 1000);
                            var times = timestr.toLocaleString().replace(/年|月/g, "-").replace(/日/g, " ");
                            res["Data"][index].UpdateTime = times;


                            var schoolgradeid = res["Data"][index].SchoolGrade;
                            var schootypeid = res["Data"][index].SchoolType;

                            /*用于匹配学校等级*/
                            for (var i = 0; i < SchoolGrade.length; i++) {
                                if (schoolgradeid == 0) {
                                    res["Data"][index].SchoolGrade = "-";
                                } else {
                                    if (schoolgradeid == SchoolGrade[i].ItemID) {
                                        res["Data"][index].SchoolGrade = SchoolGrade[i].ItemName;
                                    }
                                }
                            }

                            /*用于匹配学校类型*/
                            for (var i = 0; i < SchoolTypeview.length; i++) {
                                if (schootypeid == SchoolTypeview[i].ItemID) {
                                    res["Data"][index].SchoolType = SchoolTypeview[i].ItemName;
                                }
                            }
                        });


                        $("#Info").tmpl(res["Data"]).appendTo(".loabinfo");

                        $(".LookDetails").bind("click", SchoolInfoxq);
                        layui.use('form', function () {
                            var form = layui.form();
                            form.render("checkbox");
                        });
                    } else {
                        var notHtml = "<tr><td colspan='13'>提示：没有查找到相关数据！</td></tr>";
                        $(notHtml).appendTo(".loabinfo");
                    }
                    pagecount = Math.ceil(res.TotalCount / 10);
                    DataCount = res.TotalCount;
                }

                if ($(".pageCount").text() != "") { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); };
                if (pagezt == 0) {
                    FyCSH();
                }
            }, error: function () {
                CloseLoading();
            }
        });
        layui.use('form', function () {
            var form = layui.form();
            form.render("checkbox");
        });
    }

    /*拿到学校等级的枚举项*/
    var schoolviewxs = function () {
        var resData = Array();
        $(sysParam.EnumItem).each(function (ind, val) { if (val.EnumDescription == "学校等级") { resData.push(val) } });
        SchoolGrade = resData;
    }
    /*拿到学校类型的枚举项*/
    var schooltypeview = function () {
        var resData = Array();
        $(sysParam.EnumItem).each(function (ind, val) { if (val.EnumDescription == "学校类型") { resData.push(val) } });
        SchoolTypeview = resData;
    }
    /*学校属性枚举项*/
    var SchoolPropertyItem = function () {
        var resData = Array();
        $(sysParam.EnumItem).each(function (ind, val) { if (val.EnumDescription == "公/私") { resData.push(val) } });
        SchoolProperty = resData;
    };

    schoolviewxs();
    schooltypeview();
    SchoolPropertyItem();
    ShcoolLoab();

    /*新增学校*/
    var AddSchool = function (SchoolModel) {
        $.ajax({
            url: "/SchoolManage/dic-addschool",
            type: "POST",
            data: SchoolModel,
            success: function (res) {
                if (res == "0") {
                    layer.msg('新增成功', { icon: 1 });
                    ShcoolLoab();
                    layer.close(closeIndex);
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('新增学校出错', { icon: 3 });
            }
        });
    }

    /*修改*/
    var UpdateSchool = function (Model) {
        $.ajax({
            type: "POST",
            url: "/SchoolManage/dic-updateschool",
            data: Model,
            success: function (res) {
                if (res == "0") {
                    layer.msg('修改成功', { icon: 1 });
                    layer.close(closeIndex);
                    ShcoolLoab();
                    DeleteSta();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('编辑学校出错', { icon: 3 });
            }
        });
    }



    /*根据学校ID查询出学校的信息*/
    var GetSchoolByID = function (id,edit) {
        OpenLoading();
        $.ajax({
            type: "POST",
            url: "/SchoolManage/dic-getschoolbyid",
            data: { "schoolId": id },
            success: function (res) {
                if (res.ResultNo < 0) {
                    layer.msg(res.Message, { icon: 3 });
                    CloseLoading();
                    return;
                }
                var obj = $.parseJSON(res);

                $(".SchoolName").val(obj.SchoolName);
                $(".SchoolType").val(obj.SchoolType);/*类型*/
                $(".Longitudes").val(obj.Longitudes);/*经度*/
                $(".Latitudes").val(obj.Latitudes); /*纬度*/
                $(".SchoolShortName").val(obj.SchoolShortName);/*简称*/
                $(".SchoolTEL").val(obj.SchoolTEL);/*电话*/
                $(".SchoolAddress").val(obj.SchoolAddress);/*地址*/
                $(".SchoolFeature").val(obj.SchoolFeature);/*特色*/
                $(".SchoolProperty").val(obj.SchoolProperty);/*属性*/
                $(".SchoolInfo").val(obj.SchoolInfo);/*简介 */
                $(".SchoolImg").attr("src", obj.SchoolImgPath);
                $(".Schoolimage").val(obj.SchoolImgPath);
                if (obj.SchoolPolicy != null) {
                    $(".SchoolPolicy").val(obj.SchoolPolicy);/*学校政策*/
                }
                if (obj.SpecialPolicy != null) {
                    $(".SpecialPolicy").val(obj.SpecialPolicy);/*特殊政策*/
                }


                $(".SchoolID").val(obj.SchoolID);
                $(".CreateTime").val(obj.CreateTime);
                $(".UpdateTime").val(obj.UpdateTime);

                $(".DistrictID").find("input").val(obj.DistrictName);
                $(".shcooDir").val(obj.DistrictID)

                if (obj.SchoolAddress != null) {
                    $(".num_dz").eq(1).text((50 - obj.SchoolAddress.length));
                }
                if (obj.SchoolInfo != null) {
                    $(".num_jj").eq(1).text((1500 - obj.SchoolInfo.length));
                }
                if (obj.SchoolFeature != null) {
                    $(".num_ts").eq(1).text((200 - obj.SchoolFeature.length));
                }
                if (obj.SchoolPolicy != null) {
                    $(".num_zc").eq(1).text((1500 - obj.SchoolPolicy.length));
                }
                if (obj.SpecialPolicy != null) {
                    $(".num_tszc").eq(1).text((200 - obj.SpecialPolicy.length));
                }

                /*学校类型*/
                for (var i = 0; i < SchoolTypeview.length; i++) {
                    if (obj.SchoolType == SchoolTypeview[i].ItemID) {
                        $(".scohtype").find("input").val(SchoolTypeview[i].ItemName);
                        $(".SchoolTypeXq").text(SchoolTypeview[i].ItemName);
                    }
                }

                /*学校等级*/
                $(".schgrade").text("");
                for (var i = 0; i < SchoolGrade.length; i++) {
                    if (obj.SchoolGrade == SchoolGrade[i].ItemID) {
                        $(".grade").find("input").val(SchoolGrade[i].ItemName);
                        $(".schgrade").text(SchoolGrade[i].ItemName);
                    }
                }

                $(".GradSele").val(obj.SchoolGrade);
                /*公立/私立*/
                for (var i = 0; i < SchoolProperty.length; i++) {
                    if (obj.SchoolProperty == SchoolProperty[i].ItemID) {
                        $(".SchoolProperty").find("input").val(SchoolProperty[i].ItemName);
                        $(".Schtype").text(SchoolProperty[i].ItemName);
                    }
                }

                $(".SchoolPropertySele").val(obj.SchoolProperty);

                schoolimg = obj.SchoolImgPath;
                /*SchName = obj.SchoolName;*/
                SchNameUpload = obj.SchoolName;


                /*学校详情*/
                $(".SchName").text(obj.SchoolName);

                $(".plate").text(obj.GscopeName);
                $(".longitude").text(obj.Longitudes);
                $(".latitude").text(obj.Latitudes);
                (obj.SchoolShortName == null) ? $(".simple").text("暂无简称") : $(".simple").text(obj.SchoolShortName);
                (obj.SchoolTEL == null) ? $(".phone").text("暂无电话") : $(".phone").text(obj.SchoolTEL);
                (obj.SchoolAddress == null) ? $(".address").text("暂无地址") : $(".address").text(obj.SchoolAddress);


                $(".features").attr("title", obj.SchoolFeature);
                (obj.SchoolFeature != null && obj.SchoolFeature.length > 85) ? $(".features").text(obj.SchoolFeature.substring(0, 85) + "......") : $(".features").text(obj.SchoolFeature);
                if ($(".features").text() == "nullnull") { $(".features").text("暂无特色") };

                $(".Introduction").attr("title", obj.SchoolInfo);
                (obj.SchoolInfo != null && obj.SchoolInfo.length > 85) ? $(".Introduction").text(obj.SchoolInfo.substring(0, 85) + "......") : $(".Introduction").text(obj.SchoolInfo);
                if ($(".Introduction").text() == "nullnull") { $(".Introduction").text("暂无简介") };

                (obj.SchoolPolicy != null && obj.SchoolPolicy.length > 85) ? $(".SchoolPolicyText").text(obj.SchoolPolicy.substring(0, 85) + "......") : $(".SchoolPolicyText").text(obj.SchoolPolicy);
                if (obj.SchoolPolicy == null) { $(".SchoolPolicyText").text("暂无政策") };

                (obj.SpecialPolicy != null && obj.SpecialPolicy.length > 85) ? $(".SpecialPolicyText").text(obj.SpecialPolicy.substring(0, 85) + "......") : $(".SpecialPolicyText").text(obj.SpecialPolicy);
                if (obj.SpecialPolicy == null) { $(".SpecialPolicyText").text("暂无特殊政策") };

                $(".DistrictInfo").text(obj.DistrictName);
                UpTime = obj.UpdateTime;
                CrTime = obj.CreateTime;
                if ($(".up_item") != undefined) {
                    $(".up_item").remove();
                }
                if (obj.SchoolImgs != undefined) {
                    for (var i = 0; i < obj.SchoolImgs.length; i++) {
                        var url920 = obj.SchoolImgs[i].ImagePath920;
                        var url120 = obj.SchoolImgs[i].ImagePath120;
                        var url = obj.SchoolImgs[i].ImagePath;
                        var defaultImg = "up_cover defaultImg";
                        if (obj.SchoolImgs[i].IsDefault) {
                            defaultImg = "up_cover defaultSetImg";
                        }

                        var $li = $('<div class="up_item">' +
                            '<div class="clearUp" data-url="' + url120 + '"><i class="layui-icon">&#x1006;</i></div>' +
                            '<div class="showImgBox">' +
                            '<img data-id="' + obj.SchoolImgs[i].ImageID + '" src="' + url + '" class="img_items SchoolImg">' +
                            '<div class="up_shadowscl">' +
                            ' <img src="/Resource/img/cover.png" data-url="' + url + '" class="' + defaultImg + '" />' +
                            ' <span class="btn_red setCover" >设为封面</span>' +
                            ' <i class="p_bottom_right dis_show_img" style="width: 32px; height: 32px; background-image: url(/Resource/img/look.png); cursor:pointer" src=' + url920 + '></i>' +
                            '</div>' +
                            ' </div>' +
                            ' </div>'
                        );
                        $(".schoolImgBox").append($li);
                    }
                    setSchoolimage();
                    if (edit == false) {
                        $(".schoolImgBox .up_item").unbind("mouseover");
                        $(".schoolImgBox .up_item").unbind("mouseout");
                        $(".up_shadowscl").unbind("mouseover");
                        $(".up_shadowscl").unbind("mouseout");
                    }
                }
                /*
                //img.onload = function () {
                //    uploadSuccess.callback(uploadSuccess.thisObj, url);
                //};*/

                var formL = $(".schbankuai").parents("form")[0] || $();
                var sectionItem = $(formL).find("select[name='GscopeID']")[0];
                /*$(sectionItem).append("<option value='" + (obj.GscopeID || "") + "'>" + (obj.GscopeName || "") + "</option>");*/
                var Gscopefo = sysParam.Gscope;
                $(Gscopefo).each(function (e, i) { if (obj.DistrictID == i.DistrictID) { $(sectionItem).append("<option value='" + (i.GscopeID || "") + "'>" + (i.GscopeName || "") + "</option>"); } });
                $(".gsco").find("input").val(obj.GscopeName);
                $(".schbankuai").val(obj.GscopeID);/*板块ID*/
                layui.use('form', function () {
                    var form = layui.form();
                    form.render("select");
                })

                if ($(".Schtype").text() == "") { $(".Schtype").text("暂无学校属性") }
                if ($(".schgrade").text() == "") { $(".schgrade").text("暂无学校等级") }
                if ($(".SchoolTypeXq").text() == "") { $(".SchoolTypeXq").text("暂无学校类型") }

                CloseLoading();
            },
            error: function () {
                layer.msg('学校数据加载失败', { icon: 3 });
            }
        });
    };


    /*批量删除*/
    var DeleSchoolInfoPl = function (lis) {
        $.ajax({
            type: "POST",
            url: "/SchoolManage/dic-deleteschool",
            data: { "idList": lis },
            success: function (res) {
                if (res > "0") {
                    layer.msg('删除成功', { icon: 1 });
                    DeleteSta();
                    ShcoolLoab();
                } else {
                    layer.msg(res.Message, { icon: 2 });
                }
            },
            error: function () {
                layer.msg('删除学校出错', { icon: 3 });
            }
        });
    }
    /*检查学校名是否存在*/
    var checkschoolName = function (schname, DirID, Schoolid) {
        $.ajax({
            type: "POST",
            url: "/SchoolManage/dic-checkschool",
            data: { "schoolName": schname, "districtId": DirID, "schoolId": Schoolid },
            success: function (res) {
                if (res.Result) {
                    layer.msg("该行政区下已经存在该学校名称", { icon: 2 });
                }
            },
            error: function () {
                layer.msg('发生未知错误', { icon: 3 });
            }
        });
    }
    /*设置板块*/
    var GscopeSelect = function (sectionItem, id) {
        $(sectionItem).empty();
        var Gscope = sysParam.Gscope;
        $(sectionItem).append("<option value='all'>请选择板块</option>");
        $(Gscope).each(function (index, value) {
            if (Gscope[index].DistrictID == id) {
                $(sectionItem).append("<option value='" + (Gscope[index].GscopeID || "") + "'>" + (Gscope[index].GscopeName || "") + "</option>");
            }
        });
        layui.use('form', function () {
            var form = layui.form();
            form.render("select");
        })
    }


    /*控件初始化 表单、菜单、分页组件等*/
    layui.use('element', function () {
        var element = layui.element();
    });


    var SchoolSeletype = "1";

    /*分页初始化*/
    var FyCSH = function () {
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
                    var curr = obj.curr;
                    if (curr == index) { $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据"); return; } /*阻止二次查询*/
                    index = curr;
                    ShcoolLoab();
                    $(".pageCount").text("共" + pagecount + "页，" + DataCount + "条数据");
                }
            });
        });
    }


    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();

        /*全选*/
        form.on('checkbox(allChoose)', function (data) {
            DeleteSta();
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
                listqx += item.value + ",";
            });
            var asdasd = listqx;
            form.render('checkbox');
        });

        /*下拉监听*/
        form.on('select(SelectSchool)', function (data) {
            SchoolSeletype = data.elem.value;
            if (SchoolSeletype == "2") {
                $(".suosoutext").attr("placeholder", "请输入行政区");
            } else {
                $(".suosoutext").attr("placeholder", "请输入学校");
            }
        });


        /*检索*/
        $(".btn-SearchShcool").click(function () {
            pagezt = 0;
            index = 1
            if (SchoolSeletype == "1") {
                /*根据学校搜索*/
                DistrictName = "";
                SchoolName = $(".suosoutext").val();
                ShcoolLoab()
            } else if (SchoolSeletype == "2") {
                /*根据行政区搜索*/
                SchoolName = "";
                DistrictName = $(".suosoutext").val();
                ShcoolLoab()
            };
        });


        /*学校类型复选监听*/
        form.on('checkbox(schooltype)', function (data) {
            pagezt = 0;
            index = 1
            schooltypelist = "";
            var child = $(".schooltypecheck").parent().find('input[type="checkbox"]');
            child.each(function (index, item) {
                if (item.checked) {
                    schooltypelist += item.value + ",";
                }
            });
            ShcoolLoab();

        });

        form.on('checkbox(schcheckche)', function (data) {
            DeleteSta();
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                if (item.checked) {
                    CheckDeleSch += item.value + ",";
                    ckeckschid = item.value;
                }
            });
            var len = $(".c-table .layui-form-checked").length;
            if (len <= 1) {
                $(".allData").prop("checked", false);
                layui.use('form', function () {
                    var form = layui.form();
                    form.render("checkbox");
                });
            }
        });



        /*新增获取值*/
        form.on('submit(go)', function (data) {
            var Model = data.field;

            var imgPath = "";
            var imgDefaultPath = "";
            if ($(".SchoolImg") != undefined) {
                $(".SchoolImg").each(function () {
                    if ($(this).attr("data-id") !== undefined) {
                        imgPath += $(this).attr("src") + "|" + $(this).attr("data-id") + ";";
                    }
                });
            }
            if ($(".defaultSetImg") != undefined) {
                imgDefaultPath = $(".defaultSetImg").attr("data-url");
            }

            data.field[20].value = imgDefaultPath;
            data.field[21].value = imgPath;
            if (checkzjbj == 1) {
                layer.confirm('确定要新增当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    AddSchool(Model);/*调用新增*/
                }, function () {
                    layer.close();
                });

            } else if (checkzjbj == 2) {
                layer.confirm('确定要修改当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () {
                    UpdateSchool(Model);/*调用编辑*/
                }, function () {
                    layer.close();
                });

            }

        });

        /*行政区下拉*/
        form.on('select(SchoolDirSelect)', function (data) {
            var formL = $(this).parents("form")[0] || $();
            var sectionItem = $(formL).find("select[name='GscopeID']")[0];
            GscopeSelect(sectionItem, data.value);
            if (checkzjbj == 1) {
                if (data.value == "all") {
                    checkschoolName($(".SchoolName").eq(1).val(), -1, 0);
                } else {
                    checkschoolName($(".SchoolName").eq(1).val(), data.value, 0);
                }

            }
            else if (checkzjbj == 2) {
                if (ckeckschid != null) {
                    if (data.value == "all") {
                        checkschoolName($(".SchoolName").eq(1).val(), -1, ckeckschid);
                    } else {
                        checkschoolName($(".SchoolName").eq(1).val(), data.value, ckeckschid);
                    }

                } else {
                    if (data.value == "all") {
                        checkschoolName($(".SchoolName").eq(1).val(), -1, kid);
                    } else {
                        checkschoolName($(".SchoolName").eq(1).val(), data.value, kid);
                    }
                }
            }
        });
    });

    /*楼盘字典--新增学校*/
    $(".AddSchool").click(function () {
        $(".AddDataHtml .layui-form-item").find("input[type='text']").val("");
        checkzjbj = 1;
        if ($(".up_item") != undefined) {
            $(".up_item").remove();
        }
        $(".scFilePicker").text("选择图片");
        var index = layer.open({
            title: "新增学校",
            type: 1,
            skin: 'layui-layer-demo',
            anim: 2,
            scrollbar: true,
            area: ['915px', '575px'],
            content: $(".AddDataHtml").html(),
            moveEnd: function () { MoveEnd() }
        });
        /*ie8下打开新增弹窗时候，需要手动把select还原下*/
        $(".SchoolInfo").eq(1).val("");
        $(".SchoolFeature").eq(1).val("");
        /*
        $(".layui-layer-page .DistrictID").find("input").attr("value", "请选择行政区");
        $(".layui-layer-page .scohtype").find("input").attr("value", "请选择学校类型");
        $(".layui-layer-page .gsco").find("input").attr("value", "请选择板块");
        $(".layui-layer-page .SchoolProperty").find("input").attr("value", "请选择公立/私立");
        $(".layui-layer-page .grade").find("input").attr("value", "请选择学校等级");
        */
        $(".layui-layer-page .shcooDir,.layui-layer-page .SchoolType,.layui-layer-page .schbankuai,.layui-layer-page .SchoolPropertySele").val("all");
        $(".layui-layer-page .GradSele").val("0");
 
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form();

            form.render(); /*更新全部*/
            form.render('select'); /*刷新select选择框渲染*/
        });



        /*取消添加楼盘数据*/
        $(".cancelAdd").click(function () { 
            layer.close(index);
        })
        closeIndex = index;


        $(".SchoolName").eq(1).blur(function () {
            SchName = $(".SchoolName").eq(1).val();
        });

        /*初始化Web Uploader*/
        var uploader = WebUploader.create({
            /*选完文件后，是否自动上传。*/
            auto: true,
            fileSingleSizeLimit: 4 * 1024 * 1024,
            /* swf文件路径*/
            swf: '/Resource/js/swfUpload/Uploader.swf',
            /* 文件接收服务端.*/
            server: '/Common/upload-image',
            /* 内部根据当前运行是创建，可能是input元素，也可能是flash.*/
            pick: '.scFilePicker',
            duplicate: true,
            /* 只允许选择图片文件。*/
            accept: {
                title: 'Images',
                extensions: 'gif,jpg,jpeg,bmp,png',
                mimeTypes: 'image/jpg,image/jpeg,image/png'
            }
        });

        $(".scFilePicker").click(function () {
            imageCount = 0;
        });
        uploader.on('beforeFileQueued', function (file, data) {
            imageCount += 1;

            if (($("#fileList").find(".up_item").length + imageCount) > 20) {
                layer.msg("最多只能上传20张图片!", { icon: 2 });
                return false;
            }
            return true;
        });
        /*上传前之前*/
        uploader.on('uploadBeforeSend', function (file, data) {
            OpenUpLoadImgLoading();
        });

        /*图片上传成功回调时间，会返回文件对象，以及自定义的json*/
        uploader.on('uploadSuccess', function (file, res) {
            /*如果是0，则上传失败*/
            if (res.ResultNo == "0") {
                var url = (res.Result || []).FileUrl;
                var img = new Image();
                img.src = url; 
                var defaultImg = "up_cover defaultSetImg";
                if ($(".defaultSetImg") != undefined && $(".defaultSetImg").length > 0) {
                    defaultImg = "up_cover defaultImg";
                }

                var $li = $('<div class="up_item">' +
                    '<div class="clearUp" data-url="' + url + '"><i class="layui-icon">&#x1006;</i></div>' +
                    '<div class="showImgBox">' +
                    '<img data-id="0" src="' + url + '" class="img_items SchoolImg">' +
                    '<div class="up_shadowscl">' +
                    ' <img src="/Resource/img/cover.png" data-url="' + url + '" class="' + defaultImg + '" />' +
                    ' <span class="btn_red setCover" >设为封面</span>' +
                    ' <i class="p_bottom_right dis_show_img" style="width: 32px; height: 32px; background-image: url(/Resource/img/look.png); cursor:pointer" src=' + url + '></i>' +
                    '</div>' +
                    ' </div>' +
                    ' </div>'
                );

                $(".schoolImgBox").append($li);
                /*
                //img.onload = function () {
                //    uploadSuccess.callback(uploadSuccess.thisObj, url);
                //};*/
                setSchoolimage();
                img.onerror = function () {
                    layer.msg(res.Message || "图片加载失败!", { icon: 2 });
                }
            }
            else {
                layer.msg(res.Message || "上传失败!", { icon: 2 });

            }
            CloseUpLoadImgLoading();
        });
        /*失败回调*/
        uploader.on('uploadError', function (file) {
            /*调用layer弹窗事件layer.alert("xxxx")*/
            layer.msg(res.Message || "上传失败！请检查网络！", { icon: 3 });
            CloseUpLoadImgLoading();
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
        /*
        //删除图片上传
        $("body").on("click", ".clearImg", function () {
            $(".addImage img").attr("src", "/Resource/img/addImg.png");
            $(".clearImg").hide();
            $(".Schoolimage").val("");
        })
        */
        /*删除图片上传*/ 
        setSchoolimage(); 

        textareaStatistics(".SchoolFeature", 200);
        textareaStatistics(".SchoolInfo", 1500);
        textareaStatistics(".SchoolAddress", 50);
        textareaStatistics(".SchoolPolicy", 1500);
        textareaStatistics(".SpecialPolicy", 200);
    })
    /*编辑学校信息*/
    $(".EditSchool").click(function () {
        checkzjbj = 2;
        var length = 0;
        $(".clearImg").show();
        $(".scFilePicker").text("选择图片");
        var child = $(".loabinfo").parents('table').find('tbody div[lay-skin="primary"]');
        child.each(function (Upindex, item) {
            if ($(child[Upindex]).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                kid = $(child[Upindex]).attr("SchoolInfoID");
            }
        });

        /*var length = $(".c-table .layui-form-checked:not(:first)").length;*/
        var box = $(".c-table .layui-form-checkbox:not(:first)");
        $(box).each(function (ind, val) {
            if ($(val).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                length++;
            }
        });
        if (length <= 0) {
            layer.msg("请勾选一条数据！");
            return;
        } else if (length > 1) {
            layer.msg("每次只能编辑一条数据！")
            return;
        } else {
            i = 1;
            var index = layer.open({
                title: "编辑学校",
                type: 1,
                skin: 'layui-layer-demo',
                anim: 2,
                scrollbar: true,
                area: ['915px', '575px'],
                content: $(".AddDataHtml").html(),
                moveEnd: function () { MoveEnd() },
                end: function () { $(".Schtype").text("") }
            });
            textareaStatistics(".SchoolFeature", 200);
            textareaStatistics(".SchoolInfo", 1500);
            textareaStatistics(".SchoolAddress", 50);
            textareaStatistics(".SchoolPolicy", 1500);
            textareaStatistics(".SpecialPolicy", 200);
            if (ckeckschid != null) {
                GetSchoolByID(ckeckschid,true);/*根据ID查询出学校信息*/
            } else {
                GetSchoolByID(kid, true);/*根据ID查询出学校信息*/
            }
            /*动态加载后 重新渲染from控件*/
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
                form.render('select'); /*刷新select选择框渲染*/
            });
            /*取消编辑楼盘数据*/
            $(".cancelAdd").click(function () {
                layer.close(index);
            })
        }
        closeIndex = index;

        /*初始化Web Uploader*/
        var uploader = WebUploader.create({
            /*选完文件后，是否自动上传。*/
            auto: true,
            fileSingleSizeLimit: 4 * 1024 * 1024,
            /* swf文件路径*/
            swf: '/Resource/js/swfUpload/Uploader.swf',
            /* 文件接收服务端.*/
            server: '/Common/upload-image',
            /* 内部根据当前运行是创建，可能是input元素，也可能是flash.*/
            pick: '.scFilePicker',
            duplicate: true,
            /* 只允许选择图片文件。*/
            accept: {
                title: 'Images',
                extensions: 'gif,jpg,jpeg,bmp,png',
                mimeTypes: 'image/jpg,image/jpeg,image/png'
            }
        });
        $(".scFilePicker").click(function () {
            imageCount = 0;
        });
        uploader.on('beforeFileQueued', function (file, data) {
            imageCount += 1;

            if (($("#fileList").find(".up_item").length + imageCount) > 20) {
                layer.msg("最多只能上传20张图片!", { icon: 2 });
                return false;
            }
            return true;
        });
        /*上传前之前*/
        uploader.on('uploadBeforeSend', function (file, data) {
         
            OpenUpLoadImgLoading();
        });

        /*图片上传成功回调时间，会返回文件对象，以及自定义的json*/
        uploader.on('uploadSuccess', function (file, res) {
            /*如果是0，则上传失败*/
            if (res.ResultNo == "0") {
                var url = (res.Result || []).FileUrl;
                var img = new Image();
                img.src = url;
                var defaultImg = "up_cover defaultSetImg";
                if ($(".defaultSetImg") != undefined && $(".defaultSetImg").length > 0) {
                    defaultImg = "up_cover defaultImg";
                }

                var $li = $('<div class="up_item">' +
                    '<div class="clearUp" data-url="' + url + '"><i class="layui-icon">&#x1006;</i></div>' +
                    '<div class="showImgBox">' +
                    '<img data-id="0" src="' + url + '" class="img_items SchoolImg">' +
                    '<div class="up_shadowscl">' +
                    ' <img src="/Resource/img/cover.png" data-url="' + url + '" class="' + defaultImg + '" />' +
                    ' <span class="btn_red setCover" >设为封面</span>' +
                    ' <i class="p_bottom_right dis_show_img" style="width: 32px; height: 32px; background-image: url(/Resource/img/look.png); cursor:pointer" src=' + url + '></i>' +
                    '</div>' +
                    ' </div>' +
                    ' </div>'
                );

                $(".schoolImgBox").append($li);
                setSchoolimage();
                img.onerror = function () {
                    layer.msg(res.Message || "图片加载失败!", { icon: 2 });
                }
            }
            else {
                layer.msg(res.Message || "上传失败!", { icon: 2 });

            }
            CloseUpLoadImgLoading();
        });
        /*失败回调*/
        uploader.on('uploadError', function (file) {
            /*调用layer弹窗事件layer.alert("xxxx")*/
            layer.msg(res.Message || "上传失败！请检查网络！", { icon: 3 });
            CloseUpLoadImgLoading();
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
        /*删除图片上传*/
        $(".clearImg").click(function () {
            $(this).parent().remove();
            setSchoolimage();
        });
    })

    /*删除学校信息*/
    $(".DelSchool").click(function () {
        var length = 0;
        var box = $(".c-table .layui-form-checkbox:not(:first)");
        $(box).each(function (ind, val) {
            if ($(val).hasClass("layui-unselect layui-form-checkbox layui-form-checked")) {
                length++;
            }
        });
        if (length <= 0) {
            layer.msg("请选择数据！")
            return;
        } else {
            layer.confirm('确定要删除勾选的数据吗？', {
                btn: ['确认', '取消']
            }, function () {
                /*执行删除逻辑*/
                if (CheckDeleSch != "") {
                    DeleSchoolInfoPl(CheckDeleSch);
                } else {
                    if (listqx != "") {
                        DeleSchoolInfoPl(listqx);
                    }
                }

            }, function () {
                layer.close();
            });
        }
    })

    var setSchoolimage = function () {
        $(".schoolImgBox").unbind("click");
        //鼠标移入显示删除按钮
        $(".up_item").unbind("mouseover");
        $(".up_item").unbind("mouseout");
        $(".up_shadowscl").unbind("mouseover");
        $(".up_shadowscl").unbind("mouseout");
        $(".up_item").on("mouseover", function () {
            $(".clearUp").hide();
            $(this).find(".clearUp").show();
        })
        $(".up_shadowscl").on("mouseover",  function () {
            $(this).css("background-color","rgba(0, 0, 0, 0.3)");
        })
        $(".up_shadowscl").on("mouseover", function () {
            $(this).find(".setCover").css("display","inline-block");
            $(this).find(".setCover").css("z-index","10000");
        })
        $(".up_shadowscl").on("mouseout", function () {
            $(this).css("background-color", "rgba(0, 0, 0, 0)");
            $(this).find(".setCover").css("display", "none");
            $(this).find(".setCover").css("z-index", "0");
        })
        //鼠标移出隐藏删除按钮
        $(".schoolImgBox").on("mouseout", ".up_item", function () {
            $(".clearUp").hide();
        })

        $(".dis_show_img").unbind("click");
        /*查看大图 .dis_show_img 编辑时图片展示图片*/
        $(".dis_show_img").on("click",function () {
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

        var urls = "";
        $(".SchoolImg").each(function () {
            if (urls.indexOf($(this).attr("src")) == -1) {
                urls += $(this).attr("src") + ";";
            }
        });
        //删除上传
        $(".schoolImgBox").on("click", ".clearUp", function () {
            var dataUrl = $(this).attr("data-url");
            $(".schoolImgBox .clearUp").each(function () {
                if ($(this).attr("data-url") == dataUrl) {
                    $(this).parent().remove();
                }
            });
            /*删除默认图片设置第一个图片为默认图片*/
            if ($(".defaultSetImg") == undefined || $(".defaultSetImg").length <= 0) {
                if ($(".defaultImg") != undefined && $(".defaultImg").length > 0) {
                    var defaultUrl = $($(".defaultImg")[0]).attr("data-url");
                    $(".defaultImg").each(function () {
                        if ($(this).attr("data-url") == defaultUrl) {
                            $(this).attr("class", "up_cover defaultSetImg");
                        }
                    });
                }
            }
        })
        /*删除图片上传*/
        $(".clearImg").unbind();
        /*设置默认图片上传*/
        $(".setCover").unbind();
        $(".setCover").click(function () {
            $(".setCover").each(function () {
                $(this).parent().find("img").attr("class", "up_cover defaultImg");
            });
            $(this).parent().find("img").attr("class","up_cover defaultSetImg");
        });
    }
    /*查看学校详情*/
    var SchoolInfoxq = function () {
        var schoolid = $(this).attr("keyID");
        var index = layer.open({
            title: "查看学校详情",
            type: 1,
            skin: 'layui-layer-demo', /*样式类名*/
            anim: 2,
            scrollbar: true,
            area: ['950px', '560px'],
            content: $(".LookDetailHtml").html(),
            end: function () { $(".Schtype").text("") }
        });
        GetSchoolByID(schoolid, false);
        /*关闭弹窗*/
        $(".closeLayer").click(function () {
            layer.close(index);
        })


        /*查看对口楼盘*/
        $(".schooldk").click(function () {
            $.ajax({
                type: "POST",
                url: "/SchoolManage/dic-schoolestate",
                data: { "schoolId": schoolid },
                success: function (res) {
                    var data = res;
                    $(".schooldk").eq(1).empty();
                    if (data.length > 0) {
                        if (data != null) {
                            for (var i = 0; i < data.length; i++) {
                                $(".schooldk").eq(1).append('<a href="/EstateManage/estate-details/' + data[i].EstateID + '">' + data[i].EstateName + '<a/>&nbsp;');
                            }
                        }
                    } else {
                        $(".schooldk").eq(1).append('<a>暂无对应楼盘！<a/>&nbsp;&nbsp;&nbsp;');
                    }
                },
                error: function () {
                    layer.msg('数据异常', { icon: 3 });
                }
            });
        });
    }
     
});