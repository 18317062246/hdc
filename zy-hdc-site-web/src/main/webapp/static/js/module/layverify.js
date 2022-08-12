var layverify={
    displaynone2:function (obj) {
        $(obj).css("display","none");
        $(obj).find('input').each(function (index,item) {
            console.log("bbb",$(item).attr("lay-verify"))
            if($(item).attr("lay-verify")!=null){
                $(item).attr("lay-verify",$(item).attr("lay-verify")+"close");
            }

        })
    },

    displayblock2:function (obj) {

        $(obj).find('input').each(function (index,item) {
            console.log("ccc",$(item).attr("lay-verify"))
            if($(item).attr("lay-verify")!=null){
                $(item).attr("lay-verify",$(item).attr("lay-verify").replace("close", ""));
            }

        })
        $(obj).css("display","block");
    },

    displaynone:function (obj) {
        $(obj).css("display","none");
        $(obj +" :input").attr("lay-verify","");
        $(obj).attr("lay-verify","");
    },

    displayblock:function (obj) {
        $(obj).css("display","block");
    },

    addVerifyNumber:function (obj) {
        $(obj).attr("lay-verify","number");
    },

    addVerifyRequired:function (obj) {
        $(obj).attr("lay-verify","required");
    }
}