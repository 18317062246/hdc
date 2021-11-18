/// <reference path="../../lib/jquery.min.js" />
$(function () {
    var userLogin = function () {
        $(".ErrorText").text("正在登录...").show();
        var args={ staffNo: $(".UserName").val(), passWord: $(".PassWord").val() };
        $.ajax({
            type: "POST",
            url: "/User/Login",
            dataType: "json",
            contentType : "application/json;charset=utf-8",
            data:JSON.stringify(args),
            success: function (res) {
                if (res.ResultNo == 0) {            
                    location.href = "/EstateManage/estate";
                } else {
                    $(".ErrorText").text(res.Message).show();

                }
            },
            error: function () {
                $(".ErrorText").text("服务器异常").show();
            }
        });
    }
    $(".LoginBtn").click(function () {
        if ($(".UserName").val() == "") {
            $(".ErrorText").text("请输入用户名").show();
        } else if ($(".PassWord").val() == "") {
            $(".ErrorText").text("请输入密码").show();
        } else {
            userLogin();
        }
    });

    $(document).keydown(function (event) {
        if (event.keyCode == 13) {
            userLogin();
        }
    });
});