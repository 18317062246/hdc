<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>楼盘字典列表</title>
    <jsp:include page="../include/head.jsp"/>
    <link rel="stylesheet" href="/static/resource/layui/css/1-1%20楼盘字典-列表.css">
    <script type="text/javascript" src="/static/js/Estate/EstateMgrHome.js"></script>

</head>

<body>
<jsp:include page="../include/topNew.jsp"/>
<div class="layui-body" style="left: 50px">
    <div style="padding: 15px;">
        <script type="text/x-jquery-tmpl"  id="estateTmpl">
            <tr>
                <td>{{= estateName}}</td>
                <td>{{= districtName}}</td>
                <td>{{= zoneName}}</td>
                <td>{{= detailAddress}}</td>
                <td>{{= propertyUsages}}</td>
                <td>{{= buildingNum}}</td>
                <td>{{= houseNum}}</td>
                <td>{{= imgNum}}</td>
                <td style="display:none" id="estateID">{{= estateID}}</td>
            </tr>
        </script>
        <div class="layui-tab">
            <ul class="layui-tab-title">
                <li class="layui-this">首页</li>
                <li>通盘房源</li>
                <li>房源详情</li>
            </ul>
        </div>

        <div class="font-one">楼盘字典</div>
        <!-- 各种表单选择框 -->
        <div class="main-top">
            <select class="selects" name="city" lay-verify="">
                <option value="">城市</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects" name="city" lay-verify="">
                <option value="">行政区</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects-three" name="city" lay-verify="">
                <option value="">地理片区</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects" name="city" lay-verify="">
                <option value="">全部类型</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects" name="city" lay-verify="">
                <option value="">物业类型</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects" name="city" lay-verify="">
                <option value="">地铁线路</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <!-- 2个按钮 -->
            <button  class="search">搜索</button>
            <button  class="reset">重置</button>
            <br>
            <select class="selects-three" name="city" lay-verify="">
                <option value="">楼盘名</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects-three" name="city" lay-verify="">
                <option value="">对口学校</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
        </div>

        <!-- 下方表格 -->
        <div class="main-bottom">
            <table class="layui-table" lay-even lay-skin="nob">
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
                </tr>
                </thead>
                <tbody id="rows">
                </tbody>
            </table>
        </div>

        <!-- 分页 -->
        <div id="page">

        </div>
    </div>
</div>
<script type="text/javascript" src="/static/resource/layui/layui.js"></script>
<script type="text/javascript" src="/static/resource/layui/js/Estate.js"></script>
<script src="/static/resource/layui/js/common.js"></script>
</body>
</html>