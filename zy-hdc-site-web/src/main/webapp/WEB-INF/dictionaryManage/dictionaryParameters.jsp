<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-行政区</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/District.js?${version}"></script>
</head>
<body>
<div class="bodyMain">
    <jsp:include page="../include/top.jsp"/>
    <script type="text/x-jquery-tmpl" id="districtInfo">
        <tr>
            <td>{{= districtID}}</td>
            <td>{{= districtName}}</td>
            <td>{{= sequence}}</td>
            <td>{{= showInWeb}}</td>
            <td>{{= updateTime}}</td>
            <td>
                <button class="layui-btn layui-btn-primary layui-btn-small op-edit" keyid='{{= districtID}}'>编辑</button>
                <button class="layui-btn layui-btn-primary  layui-btn-small op-del" keyid='{{= districtID}}'>删除</button>
            </td>
        </tr>
    </script>
    <div class="c-right" style="width:1070px">
        <div class="container" style=" margin-right: 27px; margin-top:60px;">
            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>字典参数-行政区</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>
            <div class="menuButton">
                <button class="layui-btn layui-btn-danger AddData">新增行政区</button>
            </div>
            <hr>
            <div class="c-table">
                <table class="layui-table" lay-even="" lay-skin="nob">
                    <thead>
                    <tr>
                        <th>编号</th>
                        <th>行政区</th>
                        <th>显示顺序</th>
                        <th>官网显示</th>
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

            <form class="layui-form layui-form-pane" action="" style=" width:90%;margin:auto;margin-top:35px;">

                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>行政区名称</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20" name="districtName" isRequired placeholder="请输入行政区名称" autocomplete="off" class="layui-input districtName">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>行政区经度</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20" isRequired filters="float_range" filters-range="0-180" name="longitudes" placeholder="请输入经度" autocomplete="off" class="layui-input longitudes">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>行政区纬度</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20"  filters="float_range" min="0" max="90" isRequired filters-range="0-90" name="latitudes" placeholder="请输入纬度" autocomplete="off" class="layui-input latitudes">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">可选项</label>
                    <div class="layui-input-block grayBorder">
                        <input type="checkbox" lay-filter="CheckShowWeb" lay-skin="primary" class="showWeb" title="是否官网显示">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">显示排序</label>
                    <div class="layui-input-block Dissequence">
                        <select class="metroSort" name="sequence" id="Seq"></select>
                    </div>
                    <span class="getLatDis"><a href="http://api.map.baidu.com/lbsapi/getpoint/index.html" target="_blank">获取坐标</a></span>
                </div>
                <input type="hidden" name="districtID" autocomplete="off" class="layui-input districtID">
                <input type="hidden" name="createTime" autocomplete="off" class="layui-input createTime">
                <input type="hidden" name="updateTime" autocomplete="off" class="layui-input updateTime">
                <input type="hidden" name="showInWeb" autocomplete="off" class="layui-input showInWeb">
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