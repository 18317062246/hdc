<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/community/managelist.css" />
    <script type="text/javascript" src="/static/js/community/managelist.js"></script>
</head>
<body>
<jsp:include page="../include/topNew.jsp"/>
<div class="layui-body" style="left: 70px">
            <div class="layui-tab">
                <ul class="layui-tab-title">
                    <li class="layui-this">首页</li>
                    <li>通盘房源</li>
                    <li>房源详情</li>
                </ul>
            </div>

            <div class="font-one">大盘管理</div>

            <!-- 各种表单选择框 -->
            <div class="main-top">
                <div class="layui-inline selects-div" >
                    <select class="selects-three" name="selectCity" id="selectCity" lay-verify="" lay-filter="selectCity">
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
                    <select class="selects" name="communityName" lay-verify="">
                        <option value="communityName">大盘名</option>
                    </select>
                </div>
                <div class="layui-inline selects-div">
                    <input type="text" placeholder="" id="communityName" class="layui-input" />
                </div>

                <div class="layui-inline" >
                    <!-- 2个按钮 -->
                    <div class="btns">
                        <input type="button" class="search" id="btnSearch"  value="搜索"/>
                        <input type="button" class="reset" id="btnReset"  value="重置"/>
                    </div>
                </div>
            </div>

            <!-- 下方表格 -->
            <div class="main-bottom">
                <div class="main-bottom-btns">
                    <a href="/community/manage/edit" target="view_window"><div id="main-bottom-btns-add">新增大盘</div> </a>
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
                        <th><input type="checkbox" name="" class="cbxChooseAll" lay-skin="primary" lay-filter="cbxChooseAll"></th>
                        <th>楼盘名称</th>
                        <th>城区</th>
                        <th>地理片区</th>
                        <th>地址</th>
                        <th>物业用途</th>
                        <th>栋座数</th>
                        <th>总户数</th>
                        <th>照片</th>
                        <th>对口学校</th>
                        <th>操作</th>
                    </tr>
                    </thead>
                    <tbody id="tdCommunityInfo">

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
</form>

</body>
<script type="text/x-jquery-tmpl" id="tdCommunityInfoTmpl" length="9">

                <tr>
                    <td>
                        <input type="checkbox" name="cbxChoose" lay-skin="primary" estateid="{{= estateID}}" class="cbxChoose" " lay-filter="cbxChoose">
                        <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                            <i class="layui-icon layui-icon-ok"></i>
                        </div>
                    </td>
                    <td><a href="/estateframe/manage/list?estateID={{= estateID}}">{{= estateName}}</a></td>
                    <td>{{= districtName}}</td>
                    <td>{{= businessZoneName}}</td>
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