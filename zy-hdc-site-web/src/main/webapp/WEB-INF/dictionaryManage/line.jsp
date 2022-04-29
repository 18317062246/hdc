<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-地铁线路</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/Line.js"></script>
</head>
<body>
<jsp:include page="../include/topNew.jsp"/>
<div class="layui-body" style="left: 50px">
    <script type="text/x-jquery-tmpl" id="LindInfo">
        <tr>
            <td>
                <input type="checkbox" class="check" lay-filter="Linecheckche" lay-skin="primary" LinelInfoID="{{= lineID}}" value='{{= lineID}}' />
                <div class="layui-unselect layui-form-checkbox checkbox" LinelInfoID="{{= lineID}}" lay-skin="primary">
                    <i class="layui-icon"></i>
                </div>
            </td>
            <td>{{= lineName}}</td>
            <td>{{= updateTime}}</td>
            <td>{{= sequence}}</td>
            <td id="createTime" style="display:none">{{= createTime}}</td>
        </tr>
    </script>
    <div class="c-right">

        <div class="container">

            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>字典参数-地铁线路</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>

            <form class="layui-form" action="">
                <div class="menuButton">
                    <span class="layui-btn layui-btn-danger AddData" style="background-color: #BC0000;">新增</span>
                    <span class="layui-btn layui-btn-danger EditData" style="background-color: #BC0000;">编辑</span>
                    <span class="layui-btn layui-btn-danger DelData" style="background-color: #BC0000;">删除</span>
                </div>
            </form>

            <hr>
            <div class="c-table">
                <div class="layui-form">
                    <table class="layui-table" lay-even="" lay-skin="nob">
                        <thead>
                        <tr>
                            <th><input type="checkbox" class="allData" name="" lay-skin="primary" lay-filter="allChoose"></th>
                            <th>地铁线路</th>
                            <th>更新时间</th>
                            <th>显示顺序</th>
                        </tr>
                        </thead>
                        <tbody id="rows"></tbody>
                    </table>

                </div>
            </div>
            <div id="page">

            </div>

        </div>

        <div class="AddDataHtml">
            <form class="layui-form layui-form-pane" action="" style=" width:90%;margin:auto;margin-top:35px;">
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>地铁线路</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20" name="lineName" id="LineTitle" IsRequired placeholder="请输入线路名称" autocomplete="off" class="layui-input LineName">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">显示排序</label>
                    <div class="layui-input-block LintSqe">
                        <select class="MetroSort" name="sequence">
                        </select>
                    </div>
                </div>
                <input type="hidden" name="lineID" autocomplete="off" class="layui-input LineID">
                <input type="hidden" name="createTime" autocomplete="off" class="layui-input CreateTime">
                <input type="hidden" name="updateTime" autocomplete="off" class="layui-input UpdateTime">
                <div class="btnGroup_opData">
                    <div class="layui-btn  cancelAdd" style="background-color: #BC0000;"> 取 消 </div>
                    <button class="layui-btn layui-btn-danger  Create" type="button" lay-submit lay-filter="go" style="background-color: #BC0000;" onclick="return false;"> 提 交 </button>
                </div>
            </form>

        </div>
    </div>

</div>
</body>
</html>