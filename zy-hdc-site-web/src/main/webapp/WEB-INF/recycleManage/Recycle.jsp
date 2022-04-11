<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html lang="en">
<head>
    <meta charset="utf-8">
    <title>回收站</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/RecycleBin/RecycleBin.js"></script>
</head>
<body>
<div class="bodyMain">
    <jsp:include page="../include/top.jsp"/>
    <script type="text/x-jquery-tmpl" id="recycleBinList">
    <tr>
        <td><input type="checkbox" name="" lay-filter="Recycheckche" data-id="{{= houseID}}" lay-skin="primary" /></td>
        <td>{{= districtName}}</td>
        <td>{{= zoneName}}</td>
<%--        {{if MarketLevel == @((int)MarketLevel.Ershoufang)}}--%>
<%--        <td>--%>
<%--            <a href="${Config.AplusDetailUrl.replace(Config.replaceValue,APlusId)}" target="_blank" class="LookDetails">{{= houseCode}}</a>--%>
<%--        </td>--%>
<%--        {{else}}--%>
<%--        <td>{{= houseCode}}</td>--%>
<%--        {{/if}}--%>
        <td>{{= EstateName}}</td>
        <td>{{= buildingName}}</td>
        <td>{{= roomNo}}</td>
        <td>{{= updateTime}}</td>
        <td>{{= updateUserName}}</td>
        <td class="nowarp">
            <button class="layui-btn layui-btn-primary layui-btn-small op-rec" lay-filter="op-rec" data-id="{{= houseID}}">恢复</button>
            <button class="layui-btn layui-btn-primary  layui-btn-small op-del" lay-filter="op-del" data-id="{{= houseID}}">删除</button>
        </td>
    </tr>
    </script>
    <div class="c-right">
        <div class="container">
            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>回收站</legend>
                <div class="layui-field-box">
                    <form class="layui-form" action="" name="searchRecycleBin" id="searchRecycleBin">
                        <div class="layui-inline">
                            <select name="DistrictId" lay-filter="district">
                                <option value="all">全部行政区</option>
                            </select>
                        </div>
                        <div class="layui-inline">
                            <select name="ZoneId" lay-filter="zone">
                                <option value="all">全部地理片区</option>
                            </select>
                        </div>

                        <div class="layui-inline" style="width: 120px;">
                            <select name="MarketLevel" lay-filter="MLevelId">
                                <option value="all">全部</option>
                                @if (Config.Instance.BizUnit.DefControl.DisNewProp)
                                {
                                <option value="2">一手代理楼盘</option>
                                }
                                <option value="3">二手楼盘</option>
                            </select>
                        </div>

                        <span style="position:relative;top:-9px;margin-left:10px">&nbsp;&nbsp;房源keyid：</span>
                        <div class="layui-inline" style="width:250px">
                            <input type="text" placeholder="请输入房源keyid" class="layui-input lpName AplusId" name="AplusId" />
                        </div>

                        <br />
                        <span style="position:relative;top:-9px">楼盘名：</span> <div class="layui-inline" style="width:120px">
                        <input type="text" placeholder="请输入楼盘名称" class="layui-input lpName EstateNameMatch" name="EstateNameMatch" />
                    </div><span style="position:relative;top:-9px;margin-left:10px">栋座单元：</span>
                        <div class="layui-inline" style="width:150px">
                            <input type="text" placeholder="请输入栋座单元" class="layui-input lpName BuildingNameMatch" name="BuildingNameMatch" readonly="readonly" />
                        </div><span style="position: relative; top: -9px; margin-left: 10px">房号：</span>
                        <div class="layui-inline" style="width:120px">
                            <input type="text" placeholder="请输入房间号" class="layui-input lpName RoomNoMatch" name="RoomNoMatch" readonly="readonly" />
                        </div>

                        <div class="layui-inline" style="margin-left:10px">
                            <span class=" layui-btn-danger btn_lpSearch">搜索</span>
                            <span class=" layui-btn-danger btn_lpReset">重置</span>
                        </div>
                    </form>
                </div>
            </fieldset>

            <form class="layui-form" action="">
                <div class="menuButton">
                    <span class="layui-btn layui-btn-danger Recover">恢复房源</span>
                    <span class="layui-btn layui-btn-danger Del" style="background-color: #C21A1A">删除房源</span>
                </div>

            </form>

            <hr>
            <div class="c-table">
                <div class="layui-form">
                    <table class="layui-table" lay-even="" lay-skin="nob">
                        <thead>
                        <tr>
                            <th><input type="checkbox" class="allData" name="" lay-skin="primary" lay-filter="allChoose"></th>
                            <th>行政区</th>
                            <th>地理片区</th>
                            <th>房源编号</th>
                            <th>楼盘名称</th>
                            <th>栋座单元</th>
                            <th>房号</th>
                            <th>删除时间</th>
                            <th>删除人</th>
                            <th>操作</th>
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