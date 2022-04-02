<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-地铁站点</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/Station.js"></script>
</head>
<body>
<div class="bodyMain">
    <jsp:include page="../include/top.jsp"/>
    <script type="text/x-jquery-tmpl" id="StationInfo">
    <tr>
        <td>
            <input type="checkbox" name="" lay-filter="Stationcheckche" lay-skin="primary" value="{{= stationID}}">
            <div class="layui-unselect layui-form-checkbox checkbox" StationInfoID="{{= stationID}}" lay-skin="primary">
                <i class="layui-icon"></i>
            </div>
        </td>
        <td>{{= lineName}}</td>
        <td>{{= stationName}}</td>
        <td>{{= longitudes}}</td>
        <td>{{= latitudes}}</td>
        <td>{{= updateTime}}</td>
        <td>{{= sequence}}</td>
    </tr>
    </script>

    <div class="c-right">

        <div class="container">

            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>字典参数-地铁站点</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>

            <form class="layui-form" action="">
                <div class="menuButton">
                    <span class="layui-btn layui-btn-danger AddData" style="background-color: #BC0000;">新增</span>
                    <span class="layui-btn layui-btn-danger EditData" style="background-color: #BC0000;">编辑</span>
                    <span class="layui-btn layui-btn-danger DelData" style="background-color: #BC0000;">删除</span>
                </div>

                <hr>
                <div style="text-align: left;">
                    <input type="radio" name="metro" lay-filter="All" value="0" title="全部" checked="" />
<%--                    @{--%>
<%--                    for (int i = 0; i < ViewBag.xianlu.Data.Count; i++)--%>
<%--                    {--%>
<%--                    <input type="radio" lay-filter="Rd" name="metro" value="@ViewBag.xianlu.Data[i].LineID" title="@ViewBag.xianlu.Data[i].LineName" />--%>
<%--                    }--%>
<%--                    }--%>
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
                            <th>地铁站点</th>
                            <th>经度</th>
                            <th>纬度</th>
                            <th>更新时间</th>
                            <th>显示顺序</th>
                        </tr>
                        </thead>
                        <tbody class="stationinfo"></tbody>

                    </table>
                </div>
            </div>
            <div id="page">

            </div>

        </div>

        <div class="AddDataHtml">
            <form class="layui-form layui-form-pane" action="" style=" width:90%;margin:auto;margin-top:35px;">

                <table border="0" cellspacing="0" cellpadding="0" class="tb_addSchool">
                    <tr>
                        <td colspan="2">
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>站点名称</label>
                                <div class="layui-input-block">
                                    <input type="text" maxlength="20" name="StationName" IsRequired placeholder="请输入站点名称" autocomplete="off" class="layui-input StationName">
                                </div>
                            </div>
                        </td>
                    </tr>

                    <tr>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>地铁线路</label>
                                <div class="layui-input-block Linename">
                                    <select name="LineID" class="Linese" isrequired lay-filter="LineSelect">
                                        <option value="all">请选择地铁线路</option>
<%--                                        @{--%>
<%--                                        for (int i = 0; i < ViewBag.xianlu.Data.Count; i++)--%>
<%--                                        {--%>
<%--                                        <option value="@ViewBag.xianlu.Data[i].LineID">@ViewBag.xianlu.Data[i].LineName</option>--%>
<%--                                        }--%>
<%--                                        }--%>
                                    </select>
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label">显示排序</label>
                                <div class="layui-input-block SeqStation">
                                    <select name="Sequence" id="Seq" class="Sorting"></select>
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>行政区</label>
                                <div class="layui-input-block DisName">
                                    <select name="DistrictID" isrequired class="DistrictName" lay-filter="DisSelect">
                                        <option value="all">请选择行政区</option>
<%--                                        @{--%>
<%--                                        for (int i = 0; i < ViewBag.xzq.Data.Count; i++)--%>
<%--                                        {--%>
<%--                                        <option value="@ViewBag.xzq.Data[i].DistrictID">@ViewBag.xzq.Data[i].DistrictName</option>--%>
<%--                                        }--%>
<%--                                        }--%>
                                    </select>
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>板块</label>
                                <div class="layui-input-block GscopeID">
                                    <select name="GscopeID" class="GscSele" isrequired id="GsSele">
                                        <option value="all">请选择板块</option>
                                    </select>
                                </div>
                            </div>
                        </td>
                    </tr>

                    <tr>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>经度</label>
                                <div class="layui-input-block">
                                    <input type="text" maxlength="20" filters="float_range" filters-range="0-180" name="Longitudes" IsRequired placeholder="请输入纬度" autocomplete="off" class="layui-input Longitudes">
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>纬度</label>
                                <div class="layui-input-block">
                                    <input type="text" maxlength="20" filters="float_range" filters-range="0-90" name="Latitudes" IsRequired placeholder="请输入纬度" autocomplete="off" class="layui-input Latitudes">
                                </div>
                            </div>
                        </td>
                    </tr>
                </table>
                <input type="hidden" name="StationID" autocomplete="off" class="layui-input StationID">
                <input type="hidden" name="CreateTime" autocomplete="off" class="layui-input CreateTime">
                <input type="hidden" name="UpdateTime" autocomplete="off" class="layui-input UpdateTime">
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