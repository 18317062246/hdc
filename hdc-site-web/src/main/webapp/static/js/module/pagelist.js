function pagelist(obj) {
    this.tdHtmlName = obj.tdHtmlName
    this.tdTmplName = obj.tdTmplName
    this.url=obj.url;
    this.udata=obj.data
    this.deleteflag=false;
    this.pageIndex = 1;
    this.pageSize  =!!obj.data.pageSize?obj.data.pageSize:20;
    this.tempTotalCount=-1;
    this.async=true;
    this.verifyCallback=obj.verifyCallback;

    this.queryWrap2=function (obj) {
        if(obj==null){
            obj={}
        }
        if (obj.deleteflag != null) {
            this.deleteflag = obj.deleteflag
        }
        if (obj.async != null) {
            this.async = obj.async;
        }
        if(obj.pageIndex!=null){
            this.pageIndex = obj.pageIndex;
        }
        if(obj.pageSize!=null){
            this.pageSize = obj.pageSize;
        }
        query(null, null, obj.callback)
    }

    this.queryWrap=function (deleteflag, async) {
        if (deleteflag != null) {
            this.deleteflag = deleteflag
        }
        if (async != null) {
            this.async = async;
        }
        query(null, null, null)
    }

    var query=function(data, first, callback){
        console.log(444,this)
        if(callback==null){
            callback=this.render
        }
        if (first === true) {
            console.log(4441,this)
            callback(data,this.jump);
        } else {
            console.log("first " + first);
            var $ = layui.jquery;
            console.log(190,this.udata)
            this.udata.pageIndex=this.pageIndex;
            this.udata.pageSize=this.pageSize;
            console.log(1111,this.async)
            ajaxPagingResult($, this.url, this.udata, function (data) {
                console.log(555,this)
                callback(data,this.jump)
            }.bind(this),this.async)
            this.async=true;
        }
    }.bind(this)

    this.jump = function (obj, first, data) {
        console.log(111,this)
        this.pageIndex = obj.curr;
        this.pageSize = obj.limit
        query(data, first, function (data,jumpCallback) {
            $(this.tdHtmlName).empty();
            if (data.data.length > 0) {
                $(this.tdTmplName).tmpl(data.data).appendTo(this.tdHtmlName);
            } else {
                var notHtml = "<tr><td align='center' colspan=" + ($(this.tdTmplName).attr("length")) + ">暂无数据</td></tr>";
                $(notHtml).appendTo(this.tdHtmlName);
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("checkbox");
            });
            console.log(222,this)
            if(this.verifyCallback!=null){
                this.verifyCallback();
            }
            this.check(first, data, query, this.render);
        }.bind(this));
    }.bind(this)

    this.check = function (first, data, querycallback, rendercallback) {
        console.log("数量对比 " + (this.tempTotalCount - data.totalCount));
        if ((this.tempTotalCount - data.totalCount) === 0) {
            console.log("数量无变化 " + this.tempTotalCount + " " + data.totalCount);
        } else {
            var pageCount=Math.ceil(this.tempTotalCount/this.pageSize) - Math.ceil(data.totalCount/this.pageSize);
            console.log("页数量差值",pageCount);
            if(pageCount!==0) {
                if (first !== true) {//删除数量变化，可能导致页数有问题
                    console.log("数量有变化 " + this.tempTotalCount + " " + data.totalCount);
                    querycallback(null, null, rendercallback);
                } else {
                    if (this.deleteflag === true) {
                        this.deleteflag = false;
                        console.log("数量有变化但第一次 是删除" + this.tempTotalCount + " " + data.totalCount);
                        querycallback(null, null, rendercallback);
                    } else {
                        console.log("数量有变化但第一次 不是删除" + this.tempTotalCount + " " + data.totalCount);
                    }
                }
            }
            else{
                console.log("页数量无差值");
            }
            this.tempTotalCount = data.totalCount;
        }
    }.bind(this)

    this.render = function (data, jumpCallback) {
        var laypage = layui.laypage;
        console.log(777,this)
        layui.use(['laypage'], function () {
            console.log(888,this)
            laypage.render({
                elem: 'page' //注意，这里的 test1 是 ID，不用加 # 号
                , count: data.totalCount //数据总数，从服务端得到
                , limit: this.pageSize
                , last: '末页'
                , curr: this.pageIndex
                , first: '首页'
                , prev: '上一页'
                , next: '下一页'
                , limits: [10,this.pageSize, 30, 40, 50]
                , layout: ['count', 'limit', 'prev', 'page', 'next', 'skip']
                , jump: function (obj, first) {
                    console.log(999,this)
                    jumpCallback(obj, first, data);
                }.bind(this)
            });
        }.bind(this));
    }.bind(this)
}






