<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-地理片区</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/BusinessZone.js"></script>
</head>
<body>
<div class="bodyMain">
    <jsp:include page="../include/top.jsp"/>
    <script type="text/x-jquery-tmpl" id="RegiInfo">
    <tr>
        <td>{{= zoneID}}</td>
        <td>{{= zoneName}}</td>
        <td>{{= districtName}}</td>
        <td>{{= updateTime}}</td>
        <td>{{= sequence}}</td>
        <td>
            <button class="layui-btn layui-btn-primary layui-btn-small op-edit" keyid="{{= zoneID}}">编辑</button>
            <button class="layui-btn layui-btn-primary  layui-btn-small op-del" keyid="{{= zoneID}}">删除</button>
        </td>
    </tr>
    </script>
    <div class="c-right">
        <div class="container" style=" margin-right: 27px; margin-top:60px;">
            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>字典参数- 地理片区</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>
            <div class="layui-form" action="">
                <div class="menuButton">
                    <button class="layui-btn layui-btn-danger AddData">新增地理片区</button>
                    <div class="searchRegion" style="width:398px">
                        <div class="selectTypt">
                            <select name="modules" lay-filter="Selectdlpq">
                                <option value="dlpq">地理片区</option>
                                <option value="xzq">行政区</option>
                            </select>
                        </div>
                        <input type="text" maxlength="20" name="title" placeholder="请输入地理片区" class="layui-input RegName" style="width: 200px;">
                        <span class="layui-btn layui-btn-danger btn-SearchShcool">搜索</span>
                    </div>
                </div>
            </div>
            <hr>
            <div class="c-table">

                <table class="layui-table" lay-even="" lay-skin="nob">

                    <thead>
                    <tr>
                        <th>编号</th>
                        <th>地理片区</th>
                        <th>行政区</th>
                        <th>更新时间</th>
                        <th>显示顺序</th>
                        <th> 操作</th>
                    </tr>
                    </thead>
                    <tbody></tbody>
                </table>

            </div>

            <div id="page">

            </div>

        </div>

        <div class="AddDataHtml">
            <form class="layui-form layui-form-pane" action="" style=" width:90%;margin:auto;margin-top:35px;">
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>地理片区</label>
                    <div class="layui-input-block">
                        <input type="text" name="zoneName" IsRequired maxlength="20" required lay-verify="required" placeholder="请输入片区名称" autocomplete="off" class="layui-input RegNames">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>行 政 区 </label>
                    <div class="layui-input-block DisName">
                        <select name="districtID" filters="SelectRequired" class="District" isrequired>
                            <option value="all">请选择行政区</option>
                            <option value="20128">浦东新区</option>
                        <%--                            <c:forEach items="${Models}" var="model">--%>
<%--                                <option value="${model.Data.DistrictID}" <c:if test="${newEstateRoomNumberInfo.dictionaryvalue eq obj.houseTypeId}">selected</c:if>>${model.Data.DistrictName}</option>--%>
<%--                            </c:forEach>--%>
                        </select>
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">显示排序</label>
                    <div class="layui-input-block BusinSequence">
                        <select class="MetroSort" name="sequence" id="Seq"></select>
                    </div>
                </div>
                <input type="hidden" name="zoneID" autocomplete="off" class="layui-input">
                <input type="hidden" name="createTime" autocomplete="off" class="layui-input">
                <input type="hidden" name="updateTime" autocomplete="off" class="layui-input">
                <div class="btnGroup_opData">
                    <div class="layui-btn  cancelAdd" style="background-color: #BC0000;"> 取 消 </div>
                    <button class="layui-btn layui-btn-danger  Create" type="button" lay-submit lay-filter="go" style="background-color: #BC0000;" onclick="return false"> 提 交 </button>
                </div>
            </form>
        </div>
    </div>

</div>
</body>
</html>