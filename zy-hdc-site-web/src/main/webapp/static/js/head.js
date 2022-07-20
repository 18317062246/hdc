$(document).ready(function() {
    $.ajax({
        type: "Get",
        url: "/common/getHead",
        success: function (res) {
            if (res.resultNo == 0) {
                 $(".menu_username").html(res.result.userName);
            }
        }
    });
});
