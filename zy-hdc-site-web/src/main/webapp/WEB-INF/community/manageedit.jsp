<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">

<head>
<%--    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>大盘管理-编辑&新增</title>
    <link href="/static/css/centanet.css" rel="stylesheet" />
    <script src="/static/lib/json2.js"></script>
    <script src="/static/lib/jquery.min.js"></script>
    <script src="/static/lib/jqueryUI/jquery-ui.min.js"></script>
    <script src="/static/lib/jquery.tmpl.min.js"></script>
    <link href="/static/lib/jqueryUI/jquery-ui.min.css" rel="stylesheet" />
    <script type="text/javascript" src="/static/js/common.js"></script>
    <link href="/static/js/swfUpload/webuploader.css" rel="stylesheet" />
    <script src="/static/js/swfUpload/webuploader.min.js"></script>
    <link rel="stylesheet" type="text/css" href="https://unpkg.com/layui@2.6.8/dist/css/layui.css" />
    <script type="text/javascript" src="https://unpkg.com/layui@2.6.8/dist/layui.js"></script>--%>

    <%--<script type="text/javascript" src="/static/js/common.base.js"></script>--%>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/community/manageedit.css" />
    <script type="text/javascript" src="/static/js/community/manageedit.js"></script>
</head>
<body>
<div class="header">
    <!-- max logo -->
    <div class="maxPic">
        <img src="/static/image/maxPic.png">
    </div>
    <!-- message logo 和 bubble -->
    <div class="messagePic">
        <img src="/static/image/messagePic.png">
        <div class="bubble">
            99+
        </div>
    </div>

    <div class="toolPic">
        <img src="/static/image/toolPic.png">
    </div>

    <div class="head">
        <div class="pic"></div>
    </div>

    <div class="CentaFont">Centa</div>

    <div class="shu">
        |
    </div>

    <!-- 退出按钮 -->
    <div class="quitBtn">退出</div>
</div>
<!-- left side-->
<div class="c-center">
    <div class="c-left">
        <ul class="layui-nav layui-nav-tree" lay-filter="test">
            <li class="layui-nav-item">
                <div><img src="/static/image/home.png"></div>
                <div><a href="">首页</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/image/住宅.png"></div>
                <div><a href="">住宅</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/image/写字楼.png"></div>
                <div><a href="">写字楼</a></div>
            </li>
            <li class="layui-nav-item ">
                <div><img src="/static/image/商铺.png"></div>
                <div><a href="">商铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/image/云端刷新.png"></div>
                <div><a href="">云铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/image/营销.png"></div>
                <div><a href="">营销</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/image/406报表-线性.png"></div>
                <div><a href="">报表</a></div>
            </li>
            <li class="layui-nav-item">



                <div><img src="/static/image/安全.png"></div>
                <div><a href="">安全</a></div>
            </li>
        </ul>
    </div>
    <!-- main 楼盘字典中间部分 -->
    <div class="main">
        <div class="layui-tab">
            <ul class="layui-tab-title">
                <li class="layui-this">首页</li>
                <li>通盘房源</li>
                <li>房源详情</li>
            </ul>
            <!-- 内容展开部分 需要再打开注释-->
            <!-- <div class="layui-tab-content">
              <div class="layui-tab-item layui-show">内容1</div>
              <div class="layui-tab-item">内容2</div>
              <div class="layui-tab-item">内容3</div>
            </div> -->
        </div>

        <div id="font-one">新增楼盘</div>
        <form class="layui-form" action="">
        <!-- 新增&编辑部分 -->
        <div class="main-content">
            <span>房源信息</span>
            <hr>

            <div class="layui-field-box">
                <div class="layui-form" action="">
                    <div class="layui-inline">
                        大盘名称：
                        <input type="text" name="estateName" id="estateName" placeholder="" class="layui-input" />
                    </div>
                    <div class="layui-inline">
                        楼盘别名：
                        <input type="text" name="estateAlias" id="estateAlias" placeholder="" class="layui-input" />
                    </div>
                    <div class="layui-inline urbanRow">
                        <p id="lableTop">城区名称：</p>
                        <select class="selects" name="districtID" id="districtID" lay-verify="" lay-filter="districtID">
                            <option value="-1">行政区</option>
                        </select>
                        <p id="lableTop-two">地理片区：</p>
                        <select class="selects" name="zoneID" id="zoneID" lay-verify="" lay-filter="zoneID">
                            <option value="-1">地理片区</option>
                        </select>
                    </div>
                    <div class="layui-inline urbanRow">
                        <p id="lableTop">物业用途：</p>
                        <input type="text" name="propertyUsage" id="propertyUsage" placeholder="" class="layui-input urban" />
                        <p id="lableTop-two">竣工年代：</p>
                        <input type="text" name="completeYear" id="completeYear" placeholder="" class="layui-input urban" />
                    </div>
                </div>
                <!-- 右侧的input框 -->
                <div class="layui-form  marginLeft" action="">
                    <div class="layui-inline">
                        楼盘地址：
                        <input type="text" name="detailAddress" id="detailAddress" placeholder="" class="layui-input" />
                    </div>
                    <div class="layui-inline">
                        关联楼盘：
                        <input type="text" placeholder="" class="layui-input" />
                    </div>
                    <div class="layui-inline urbanRow">
                        <p id="lableTop">官网城区：</p>
                        <select class="selects" name="webDistrictID" id="webDistrictID" lay-verify="" lay-filter="webDistrictID">
                            <option value="-1">城区</option>
                        </select>
                        <p id="lableTop-two">板块：</p>
                        <select class="selects" name="gscopeID" id="gscopeID" lay-verify="" lay-filter="gscopeID">
                            <option value="-1">板块</option>
                        </select>
                    </div>
                    <div class="layui-inline urbanRow">
                        <p id="lableTopNo">宗地号：</p>
                        <input type="text" name="landNumber" id="landNumber" placeholder="" class="layui-input urban" />
                        <p id="lableTop-two">城市名称：</p>
                        <select class="selects" name="cityID" id="cityID" lay-verify="" lay-filter="cityID">
                            <option value="-1">城市</option>
                        </select>
                    </div>
                </div>

            </div>
            <div class="saveBtn" name="manageEdit" id="manageEdit" lay-submit lay-filter="manageEdit">保存</div>


        </div>
        <!-- <div class="saveBtn">
           保存
        </div> -->
        </form>
    </div>
</divcityID
</body>
</html>