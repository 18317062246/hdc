
$(function () {
    $(".layui-field-box a").eq(3).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
     initUeditor();
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form();
        form.on('submit(go)', function (data) {
            var Model = data.field;
            AddUpdateSchoolCheck(Model, $("#reviewType").val() == "add");
        });
    });
});
/*新增学校*/
var AddUpdateSchoolCheck = function (SchoolModel, edit) {
    if (ue1.getContent() == undefined || ue1.getContent() == null || ue1.getContent() == "") {
        $(".checkcontenct").show();
        return false;
    }
    $(".checkcontenct").hide();
    var msg = edit ? "新增" : "修改";
    $.ajax({
        url: "/SchoolManage/dic-getschooladmissionsexists",
        type: "POST",
        data: SchoolModel,
        success: function (res) {
            if (parseInt(res) > 0 && parseInt(res) != parseInt(SchoolModel[2].value)) {
                layer.confirm('该学校已有此年招生简章,是否覆盖？', {
                    btn: ['覆盖', '取消']
                }, function () {
                    AddUpdateSchool(SchoolModel, true);/*调用修改*/
                }, function () {
                    layer.close();
                });
            } else {
                layer.confirm('确定要' + msg + '当前信息吗？', {
                    btn: ['确认', '取消']
                }, function () { 
                    AddUpdateSchool(SchoolModel, parseInt(res) == parseInt(SchoolModel[2].value));/*调用新增*/
                }, function () {
                    layer.close();
                });
            }
        },
        error: function () {
            layer.msg(msg + '学校招生简章出错', { icon: 3 });
        }
    });

}

var AddUpdateSchool = function (SchoolModel, edit) {
    var msg = edit ? "修改" : "新增";
    $.ajax({
        url: "/SchoolManage/dic-addorupdateschooladmissons",
        type: "POST",
        data: SchoolModel,
        success: function (res) {
            if (res == "0") {
                layer.msg(msg + '成功', { icon: 1 });
                window.setTimeout(function () {
                    window.location.href = "/SchoolManage/schooladmissions/" + $("#SchoolID").val();
                }, 1500)
            } else {
                layer.msg(res.Message, { icon: 2 });
            }
        },
        error: function () {
            layer.msg(msg + '学校招生简章出错', { icon: 3 });
        }
    });
}



var ue1 = undefined;
var initUeditor = function () {
    ue1 = UE.getEditor('Description', {
        autoFloatEnabled: false,//是否保持toolbar位置不懂
        elementPathEnabled: false,　　//是否启用元素路径，默认是true显示
        initialFrameWidth: 1000,
        maximumWords:4000,
        toolbars: [[
            'source', //源代码
            'undo', //撤销
            'redo', //重做
            'indent', //首行缩进
            'underline', //下划线
            'formatmatch', //格式刷
            'selectall', //全选
            'preview', //预览
            'horizontal', //分隔线
            'removeformat', //清除格式
            'fontsize', //字号
            'justifyleft', //居左对齐
            'justifyright', //居右对齐
            'justifycenter', //居中对齐
            'justifyjustify', //两端对齐
            'insertorderedlist', //有序列表
            'imageleft', //左浮动
            'imageright', //右浮动
            'imagecenter', //居中
            'lineheight', //行间距
            'inserttable', //插入表格
            'mergeright', //右合并单元格
            'mergedown', //下合并单元格
            'deleterow', //删除行
            'deletecol', //删除列
            'splittorows', //拆分成行
            'splittocols', //拆分成列
            'splittocells', //完全拆分单元格
            'deletecaption', //删除表格标题
            'inserttitle', //插入标题
            'mergecells', //合并多个单元格
            'deletetable', //删除表格
            'insertparagraphbeforetable', //"表格前插入行"
            'edittable', //表格属性
            'edittd', //单元格属性
            'link', //超链接
        ]]
    });
    ue1.ready(function () {
        //编辑器.禁用
        if ($("#reviewType").val() == "review") {
            reviewFun();
        } else if ($("#reviewType").val() == "edit") {
            ue1.setContent($("#divContent").html());
            $(".createBtn").show();
            $(".reviewBtn").hide();
        } else {
            $(".createBtn").show();
            $(".reviewBtn").hide();
        }
    });
}
var reviewFun = function () {
    ue1.setContent($("#divContent").html());
    ue1.setDisabled();
    $(".layui-edge").css("display", "none");
    $(".layui-anim-upbit").css("display", "none");
    $(".createBtn").hide();
    $(".reviewBtn").show();
    $(".reviewBtn").click(function () {
        showEditFun();
    });
}
var showEditFun = function () {
    ue1.setEnabled();
    $(".layui-edge").css("display", "block");
    $(".layui-anim-upbit").attr("style", "");
    $(".createBtn").show();
    $(".reviewBtn").hide();
    $(".reviewFont").text("编辑");
}

var checkContent = function () {
    if (ue1.getContent() == undefined || ue1.getContent() == null || ue1.getContent() == "") {
        $(".checkcontenct").show();
    }
}