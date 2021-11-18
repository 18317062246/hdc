
$(function () {
    /*删除学校招生简章*/

    $(".layui-field-box a").eq(3).attr("class", "layui-btn layui-btn-primary  layui-btnCheck");
    layui.use(['layer'], function () { });

    $(".deleteDetails").click(function () {
        var deid = parseInt($(this).attr("keyID"));
        layer.confirm('确定删除该条数据？', {
            btn: ['确定', '取消']
        }, function () {
            DeleteSchool(deid);
        }, function () {
            layer.close();
        });
    });
});
/*删除*/
var DeleteSchool = function (id) {
    $.ajax({
        type: "POST",
        url: "/SchoolManage/dic-deleteschooladmissons",
        data: { "admissosId": id },
        success: function (res) {
            if (res == "0") {
                layer.msg('删除成功', { icon: 1 });
                window.setTimeout(function () {
                    window.location.reload();
                }, 1500)
            } else {
                layer.msg(res.Message, { icon: 2 });
            }
        },
        error: function () {
            layer.msg('删除出错', { icon: 3 });
        }
    });
}