<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>2-1 大盘管理-列表</title>
    <link rel="stylesheet" type="text/css" href="/static/resource/layui/css/2-1 大盘管理-列表.css" />
    <link rel="stylesheet" type="text/css" href="https://unpkg.com/layui@2.6.8/dist/css/layui.css" />

    <script type="text/javascript" src="https://unpkg.com/layui@2.6.8/dist/layui.js"></script>
    <script type="text/javascript" src="/static/resource/layui/js/community/managelist.js"></script>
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

        <div class="font-one">大盘管理</div>
        <form   action=""   class="layui-form">
        <!-- 各种表单选择框 -->
        <div class="main-top">
            <div class="layui-inline" >
            <select class="selects-three" name="city" lay-verify="" lay-filter="selectCity">
                <option value="城市">城市</option>
            </select>
            </div>
            <div class="layui-inline" >
            <select class="selects" name="district" lay-verify="" lay-filter="selectDistrict">
                <c:forEach items="${districts}" var="district">
                    <option value="${district.DistrictID}">${district.DistrictName}</option>
                </c:forEach>
            </select>
            </div>
            <div class="layui-inline" >
                <select class="selects" name="regionSectionChange" lay-verify="" lay-filter="selectRegionSectionChange">
                    <option value="region">地理片区</option>
                    <option value="section">板块</option>
                </select>
            </div>
<%--            <div class="layui-inline" >
            <select class="selects" name="regionSection" lay-verify="" lay-filter="selectRegionSection">
                <c:forEach items="${regionSections}" var="regionSection">
                    <option value="${regionSection.code}">${regionSection.name}</option>
                </c:forEach>
            </select>
            </div>--%>
            <div class="layui-inline" >
            <select class="selects" name="businessZone" lay-verify="">
                <option value="communityName">大盘名</option>
            </select>
            </div>
            <div class="layui-inline">
                <input type="text" placeholder="" class="layui-input" />
            </div>

            <div class="layui-inline" >
            <!-- 2个按钮 -->
            <div class="btns">
                <button class="search">搜索</button>
                <button class="reset">重置</button>
            </div>
            </div>
        </div>
        </form>
        <!-- 下方表格 -->
        <div class="main-bottom">
            <div class="main-bottom-btns">
                <a href="./2-2 大盘管理-列表-新增-编辑.html" target="view_window"><div id="main-bottom-btns-add">新增大盘</div> </a>
                <div id="main-bottom-btns-export">全部导出</div>
                <div id="main-bottom-btns-del">删除</div>
            </div>
            <table class="layui-table" lay-even lay-skin="nob">
                <colgroup>
                    <col width="150">
                    <col width="200">
                    <col>
                </colgroup>
                <thead>
                <tr>
                    <th>楼盘名称</th>
                    <th>城区</th>
                    <th>地理片区</th>
                    <th>地址</th>
                    <th>物业用途</th>
                    <th>栋座数</th>
                    <th>总户数</th>
                    <th>照片</th>
                    <th>对口学校</th>
                </tr>
                </thead>
                <tbody>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
                <tr>
                    <td>万峰佳苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>车站北路188</td>
                    <td>住宅/商业</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>20</td>
                    <td>3</td>
                </tr>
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
</html>