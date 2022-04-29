<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-业务行政区</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/BusinessDistrict.js?${version}"></script>
</head>
<body>
<jsp:include page="../include/topNew.jsp"/>
<div class="layui-body" style="left: 50px">
    <script type="text/x-jquery-tmpl" id="districtInfo">
        <tr>
            <td>{{= businessDistrictID}}</td>
            <td>{{= businessDistrictName}}</td>
            <td>{{= sequence}}</td>
            <td>{{= updateTime}}</td>
            <td>
                <button class="layui-btn layui-btn-primary layui-btn-small op-edit" keyid='{{= businessDistrictID}}'>编辑</button>
                <button class="layui-btn layui-btn-primary  layui-btn-small op-del" keyid='{{= businessDistrictID}}'>删除</button>
            </td>
        </tr>
    </script>
    <div class="c-right" style="width:1070px">
        <div class="container">
            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>字典参数-业务行政区</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>
            <div class="menuButton">
                <button class="layui-btn layui-btn-danger AddData">新增业务行政区</button>
            </div>
            <hr>
            <div class="c-table">
                <table class="layui-table" lay-even="" lay-skin="nob">
                    <thead>
                    <tr>
                        <th>编号</th>
                        <th>行政区</th>
                        <th>显示顺序</th>
                        <th>更新时间</th>
                        <th>操作</th>
                    </tr>
                    </thead>
                    <tbody id="rows">

                    </tbody>
                </table>
            </div>

            <div id="page">

            </div>
        </div>

        <div class="AddDataHtml">

            <form class="layui-form layui-form-pane" style=" width:90%; margin:auto; margin-top:35px;">
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>行政区名称</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20" name="businessDistrictName" isRequired placeholder="请输入行政区名称" autocomplete="off" class="layui-input businessDistrictName">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">显示排序</label>
                    <div class="layui-input-block Dissequence">
                        <select class="metroSort" name="sequence" id="Seq"></select>
                    </div>
                </div>
                <input type="hidden" name="businessDistrictID" autocomplete="off" class="layui-input businessDistrictID">
                <input type="hidden" name="createTime" autocomplete="off" class="layui-input createTime">
                <input type="hidden" name="updateTime" autocomplete="off" class="layui-input updateTime">
                <div class="btnGroup_opData">
                    <div class="layui-btn cancelAdd" style="background-color: #BC0000;"> 取 消 </div>
                    <button class="layui-btn layui-btn-danger Create" type="button" lay-submit lay-filter="go" style="background-color: #BC0000;" onclick="return false"> 提 交 </button>
                </div>
            </form>
        </div>

    </div>

</div>
</body>
</html>