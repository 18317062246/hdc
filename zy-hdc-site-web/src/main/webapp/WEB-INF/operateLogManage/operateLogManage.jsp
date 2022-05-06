<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html lang="en">
<head>
    <meta charset="utf-8">
    <title>操作日志</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/operateLogManage/opearteLogManage.js"></script>
</head>
<body>
<div class="bodyMain">
    <jsp:include page="../include/topNew.jsp"/>
    <script type="text/x-jquery-tmpl" id="opearteLogList">
    <tr>
        <td>{{= moduleTypeDesc}}</td>
        <td>{{= operationItemDesc}}</td>
        <td>{{= operationTypeDesc}}</td>
        <td>{{= operationContent}}</td>
        <td>{{= createUser}}</td>
        <td>{{= createTime}}</td>
    </tr>
    </script>
    <div class="c-right">
        <div class="container">
            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>操作日志</legend>
                <div class="layui-field-box">
                    <form class="layui-form" action="" name="searchRecycleBin" id="searchRecycleBin">
                        <div class="layui-inline">
                            <select name="enumId" lay-filter="enumId" id="enumId">
                                <option value="">全部模块</option>
                            </select>
                        </div>
                        <div class="layui-inline">
                            <select name="OpertionItemSele" lay-filter="OpertionItemSele" id="OpertionItemSele">
                                <option value="">全部操作项</option>
                            </select>
                        </div>
                        <div class="layui-inline">
                            <select name="OpertionType" lay-filter="OpertionType" id="OpertionType">
                                <option value="">全部操作类型</option>
                            </select>
                        </div>
                        <br>
                        <span style="position:relative;top:-9px;margin-left:10px">&nbsp;&nbsp;时间：</span>
                        <div class="layui-inline" style="width:250px">
                            <input type="text" placeholder="可输入操作人\关键字" class="layui-input lpName AplusId" name="keyWord" id="keyWord"/>
                        </div>

                        <div class="layui-inline" style="margin-left:10px">
                            <span class="layui-btn layui-btn-danger btn_logSearch">搜索</span>
                        </div>
                    </form>
                </div>
            </fieldset>
            <hr>
            <div class="c-table">
                <div class="layui-form">
                    <table class="layui-table" lay-even="" lay-skin="nob">
                        <thead>
                        <tr>
                            <th>功能模块</th>
                            <th>操作项</th>
                            <th>操作类型</th>
                            <th>操作日志</th>
                            <th>操作人</th>
                            <th>操作时间</th>
                        </tr>
                        </thead>
                        <tbody></tbody>
                    </table>

                </div>
            </div>
            <div id="page">
            </div>
        </div>
    </div>
</div>

</body>
</html>