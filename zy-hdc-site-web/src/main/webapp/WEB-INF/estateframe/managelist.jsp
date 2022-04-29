<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/managelist.css" />
    <script type="text/javascript" src="/static/js/estateframe/managelist.js"></script>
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
<div class="c-center layui-form">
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

        <div class="font-one">楼盘框架</div>
        <!-- 各种表单选择框 -->
        <div class="main-top">
            <div class="layui-inline selects-div">
                <select class="selects"  name="selectCity" id="selectCity"  lay-verify="" lay-filter="selectCity">
                    <option value="-1">城市</option>
                </select>
            </div>
            <div class="layui-inline selects-div" >
                <select class="selects" name="selectDistrict" id="selectDistrict" lay-verify="" lay-filter="selectDistrict">
                    <option value="-1">行政区</option>
                </select>
            </div>
            <div class="layui-inline selects-div" >
                <select class="selects" name="selectRegionSectionChange" id="selectRegionSectionChange" lay-verify="" lay-filter="selectRegionSectionChange">
                    <option value="region">地理片区</option>
                    <option value="section">板块</option>
                </select>
            </div>
            <div class="layui-inline selects-div" >
                <select class="selects" name="selectRegionSection" id="selectRegionSection" lay-verify="" lay-filter="selectRegionSection">
                    <option value="-1">地理片区</option>
                </select>
            </div>
            <div class="layui-inline selects-div" >
                <select class="selects" name="selectLock" id="selectLock" lay-verify="" lay-filter="selectLock">
                    <option value="-1">锁定</option>
                    <option value="true">是</option>
                    <option value="false">否</option>
                </select>
            </div>
            <div class="layui-inline selects-div" >
                <select class="selects" name="selectPropertyUsage" id="selectPropertyUsage" lay-verify="" lay-filter="selectPropertyUsage">
                    <option value="-1">物业类型</option>
                </select>
            </div>
            <div class="layui-inline selects-div" >
                <select class="selects" name="communityName" lay-verify="">
                    <option value="communityName">楼盘名</option>
                </select>
            </div>
            <div class="layui-inline selects-div">
                <input type="text" placeholder="" id="communityName" class="layui-input" />
            </div>

            <!-- 2个按钮 -->
            <div class="btns">
                <input type="button" class="search" id="btnSearch"  value="搜索"/>
                <input type="button" class="reset" id="btnReset"  value="重置"/>
            </div>
        </div>

        <!-- 下方表格 -->
        <div class="main-bottom">
            <div class="main-bottom-btns">
                <div id="import">导入</div>
                <div id="export">全部导出</div>
                <div id="addFramework"><a href="/estateframe/manage/edit"  target="_blank">新增一手框架</a></div>
                <div id="addFramework"><a href="/estateframe/manage/edit"  target="_blank">新增二手框架</a></div>
            </div>
            <table class="layui-table" lay-even="" lay-skin="nob">
                <thead>
                <tr>
                    <th>楼盘名称</th>
                    <th>城区</th>
                    <th>片区</th>
                    <th>板块</th>
                    <th>地址</th>
                    <th>栋座数</th>
                    <th>房间数</th>
                    <th>锁定</th>
                    <th>楼盘图/户型图</th>
                    <th>竣工年代</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody id="tdEstateFrameInfo">

                </tbody>
            </table>
        </div>

        <!-- 分页 -->
        <div class="laypage">
            <div id="page">

            </div>
        </div>

    </div>
</div>
</body>
    <script type="text/x-jquery-tmpl" id="tdEstateFrameInfoTmpl" length="11">

                <tr>
                    <td><a href="/estateframe/building/manage/list?estateID={{= estateID}}">{{= estateName}}</a></td>
                    <td>{{= districtName}}</td>
                    <td>{{= businessZoneName}}</td>
                    <td>{{= gscopeName}}</td>
                    <td>{{= detailAddress}}</td>
                    <td>{{= propertyUsage}}</td>
                    <td>{{= buildingNum}}</td>
                    <td>{{= propertyNumber}}</td>
                    <td>{{= imgNum}}</td>
                    <td>{{= estateSchoolNum}}</td>
                    <td  class="nowarp">
                        <div><a target="_blank" href="edit?estateID={{= estateID}}">编辑</a></div>
                    </td>
                </tr>
    </script>
</html>