<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/manageedit.css" />
    <script type="text/javascript" src="/static/js/estateframe/manageedit.js"></script>
</head>
<body>
<div class="header">
    <!-- max logo -->
    <div class="maxPic">
        <img src="/static/img/maxPic.png">
    </div>
    <!-- message logo 和 bubble -->
    <div class="messagePic">
        <img src="/static/img/messagePic.png">
        <div class="bubble">
            99+
        </div>
    </div>

    <div class="toolPic">
        <img src="/static/img/toolPic.png">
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
                <div><img src="/static/img/home.png"></div>
                <div><a href="">首页</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/img/住宅.png"></div>
                <div><a href="">住宅</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/img/写字楼.png"></div>
                <div><a href="">写字楼</a></div>
            </li>
            <li class="layui-nav-item ">
                <div><img src="/static/img/商铺.png"></div>
                <div><a href="">商铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/云端刷新.png"></div>
                <div><a href="">云铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/营销.png"></div>
                <div><a href="">营销</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/406报表-线性.png"></div>
                <div><a href="">报表</a></div>
            </li>
            <li class="layui-nav-item">



                <div><img src="/static/img/安全.png"></div>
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
        </div>

        <div id="font-one">新增楼盘</div>
        <form class="layui-form" action="">
        <!-- 新增&编辑部分 -->
        <div class="main-content">
            <span class="chapter">楼盘信息</span>
            <hr>

            <div class="layui-field-box">
                <div class="layui-form">
                    <div class="layui-inline">
                        楼盘名称：
                        <input id="estateName" name="estateName" type="text" placeholder="" class="layui-input" />
                    </div>
                    <div class="layui-inline">
                        官网名称：
                        <input id="webEstateName" name="webEstateName" type="text" placeholder="" class="layui-input" />
                    </div>
                    <div class="layui-inline">
                        大盘名称：
                        <input id="communityName" name="communityName" type="text" placeholder="" class="layui-input" />
                    </div>
                    <div class="selectStyle">
                        <div class="layui-inline marginRight">
                            城区名称：
                            <select class="selects" name="districtID" id="districtID" lay-verify="" lay-filter="districtID">
                                <option value="-1">行政区</option>
                            </select>
                            物业用途：
                            <select class="selects" name="propertyUsageID" id="propertyUsageID" lay-verify="" lay-filter="propertyUsageID">
                                <option value="-1">物业类型</option>
                            </select>
                            <div>
                                <p>指导均价：</p>
                                <input id="avgPrice" name="avgPrice" type="text" placeholder="" class="layui-input" />
                            </div>
                        </div>

                        <div class="layui-inline marginRight">
                            城市名称：
                            <select class="selects" name="cityID" id="cityID" lay-verify="" lay-filter="cityID">
                                <option value="-1">城市</option>
                            </select>
                            地理片区：
                            <select class="selects" name="zoneID" id="zoneID" lay-verify="" lay-filter="zoneID">
                                <option value="-1">地理片区</option>
                            </select>
                            <div>
                                <p>宗地号：</p>
                                <input id="landNumber" name="landNumber" type="text" placeholder="" class="layui-input" />
                            </div>
                        </div>

                    </div>
                </div>
                <!-- 右侧的input框 -->
                <div class="layui-form  marginLeft" >
                    <div class="layui-inline">
                        楼盘产证名：
                        <input id="certName" name="certName" type="text" placeholder="" class="layui-input" />
                    </div>
                    <div class="layui-inline">
                        楼盘别名：
                        <input id="estateAlias" name="estateAlias" type="text" placeholder="" class="layui-input" />
                    </div>

                    <div class="CheckBox">
                        <div class="CheckBox-one">
                            <input id="cbx1" name="cbx1" type="checkbox" name="" title="清洗后锁定" lay-skin="primary" >
                        </div>

                        <div class="CheckBox-two">
                            <input id="cbx2" name="cbx2" type="checkbox" name="" title="户型图锁定" lay-skin="primary" >
                        </div>

                        <div class="CheckBox-three">
                            <input id="cbx3" name="cbx3" type="checkbox" name="" title="小区图锁定" lay-skin="primary" >
                        </div>

                        <div class="CheckBox-four">
                            <input id="cbx4" name="cbx4" type="checkbox" name="" title="只租不售" lay-skin="primary" >
                        </div>

                        <div class="CheckBox-five">
                            <input id="cbx5" name="cbx5" type="checkbox" name="" title="官网显示" lay-skin="primary" >
                        </div>

                    </div>

                    <div class="selectStyle-two inputMarginTop">
                        <div class="layui-inline marginRight">
                            官网城区：
                            <select class="selects" name="webDistrictID" id="webDistrictID" lay-verify="" lay-filter="webDistrictID">
                                <option value="-1">城区</option>
                            </select>
                            <div class="layui-inline">
                                <p>房号规则：</p>
                                <input type="text" id="roomNoRule" name="roomNoRule" placeholder="" class="layui-input inputWidth" />
                            </div>
                        </div>

                        <div class="layui-inline">
                            板块：
                            <select class="selects" name="gscopeID" id="gscopeID" lay-verify="" lay-filter="gscopeID">
                                <option value="-1">板块</option>
                            </select>
                            <div class="layui-inline">
                                <p>行家对应楼盘：</p>
                                <input type="text" id="estateExpert" name="estateExpert" placeholder="" class="layui-input inputWidth" />
                            </div>
                        </div>

                    </div>
                </div>

            </div>
        </div>

        <div class="main-content-two">
            <span>端口房源对应名称</span>
            <span class="searchVillage">查询磐石小区</span>
            <hr>
            <div class="layui-inline marginLeft10px">
                <div class="layui-inline marginRight">
                    <p>新浪</p>
                    <input id="sinaName" name="sinaName" type="text" placeholder="" class="layui-input inputWidth" />
                </div>
                <div class="layui-inline marginRight">
                    <p>搜房</p>
                    <input id="sofangName" name="sofangName" type="text" placeholder="" class="layui-input inputWidth" />
                </div>
                <div class="layui-inline marginRight">
                    <p>安居客</p>
                    <input id="anjukeName" name="anjukeName" type="text" placeholder="" class="layui-input inputWidth" />
                </div>
            </div>
        </div>
        <div class="saveBtn" name="manageEdit" id="manageEdit" lay-submit lay-filter="manageEdit">
            保存
        </div>
        </form>
    </div>
</div>
</body>
</html>