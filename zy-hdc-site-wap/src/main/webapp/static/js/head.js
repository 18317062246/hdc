$(document).ready(function() {
    $.ajax({
        type: "Get",
        url: "/common/getHead",
        success: function (res) {
            if (res.ResultNo == 0) {
                 $(".menu_username").html(res.Result.loginUserName);
            }
        }
    });
});
