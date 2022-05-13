<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<div class="c-top">
    <ul class="layui-nav" lay-filter="">
        <img src="/static/img/logo.png" class="logo" />
        <c:if test="${ViewBagNav != null}">
            <c:forEach var="iter" items="${ViewBagNav}">
                <li class="${iter.functionCategoryCode=='Estate'? 'layui-nav-item layui-this' :'layui-nav-item'}">
                <a href="${iter.URL}">${iter.FunctionCategoryName}</a>
                </li>
            </c:forEach>
        </c:if>
        <c:if test="${ViewBagNav == null}">
        <li class="layui-nav-item">
            <a href="">首页</a>
        </li>
        <li class="layui-nav-item layui-this">
            <a href="/EstateManage/estate">楼盘字典</a>
        </li>
        </c:if>
    </ul>
    <div class="userCenterOp" onmouseout="javascript:$('.dl_message,.dl_username').hide()">
        <div class="user_info" onmouseover="javascript:$('.dl_username').show()">
            <i class="iconfont userHead">&#xe604;</i>
            <span class="menu_username"></span>
            <ul class="dl_username" onmouseout="javascript:$(this).hide()">
                <li>
                    <a href="JavaScript:void(0)" class="LoginOut">退出账号</a>
            </ul>
        </div>
    </div>
</div>
<div class="c-center">
    <div class="c-left">
        <ul class='layui-nav layui-nav-tree' lay-filter='test'>
            <li class="layui-nav-item ${urlRouteName=='estatemanage'?'layui-this':''}">
                <a href='/EstateManage/estate'><i class='iconfont'>&#xe657;</i><br /><span class="menuName">楼盘管理</span></a>
            </li>
            <li class="layui-nav-item ${urlRouteName=='dictionaryManage' ? 'layui-this' : ''}">
                <a href='/dictionaryManage/district'><i class='iconfont'>&#xe63c;</i><br /><span class="menuName">字典参数</span></a>
            </li>
            <li class="layui-nav-item ${urlRouteName=='schoolmanage'?'layui-this':''}">
                 <a href='/SchoolManage/school'>
                    <svg t="1625120904698" class="iconfont" style="margin-left:-8px;margin-bottom:-6px" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" width="42" height="42"><path d="M580 763.5c0-27.611-22.16-50.047-49.665-50.493L529.5 713h-43c-27.611 0-50.047 22.16-50.493 49.665l-0.007 0.835V944H107V556h214V334.081l184-138.259V40a4 4 0 0 1 4-4h156a5 5 0 0 1 5 5v78a5 5 0 0 1-5 5H523v71.638l186 138.443V556h196v388H580V763.5zM872 589H142v323h263V751.5c0-39.488 32.012-71.5 71.5-71.5h61c39.488 0 71.5 32.012 71.5 71.5V912h263V589zM514.241 226.08L354.985 345.236V556h320.029V345.236L514.242 226.08zM514 331c45.287 0 82 36.713 82 82s-36.713 82-82 82-82-36.713-82-82 36.713-82 82-82z m0.5 25c-31.756 0-57.5 25.744-57.5 57.5s25.744 57.5 57.5 57.5 57.5-25.744 57.5-57.5-25.744-57.5-57.5-57.5zM651 49H527a4.992 4.992 0 0 0-4 2v59a4.993 4.993 0 0 0 3.783 1.995L527 112h124a5 5 0 0 0 4.995-4.783L656 107V54a5 5 0 0 0-5-5z" fill='@(ViewContext.RouteData.Values["controller"].ToString().ToLower()=="schoolmanage"?"#FF8C00":"#989898")' p-id="2653"></path></svg>
                    <br /><span class="menuName">学校管理</span>
                </a>
            </li>
            <li class="layui-nav-item ${urlRouteName=='clean'?'layui-this':''}">
                <a href='/Clean/cleanview'><i class='iconfont'>&#xe60b;</i><br /><span class="menuName">清洗工具</span></a>
            </li>
            <li class="layui-nav-item ${urlRouteName=='operatelog'?'layui-this':''}">
                <a href='/OperateLog/OperateLog'><i class='iconfont'>&#xe611;</i><br /><span class="menuName">操作日志</span></a>
            </li>
            <li class="layui-nav-item ${urlRouteName=='RecycleBin'?'layui-this':''}">
                 <a href='/recycleBin/estate-recycle-bin'><i class='iconfont'>&#xe61d;</i><br /><span class="menuName">回收站</span></a>
            </li>
        </ul>
    </div>
</div>