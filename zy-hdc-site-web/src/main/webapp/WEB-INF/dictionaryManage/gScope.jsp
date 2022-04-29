<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-板块</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/Gscope.js"></script>
</head>
<body>
<jsp:include page="../include/topNew.jsp"/>
<div class="layui-body" style="left: 50px">
    <script type="text/html" id="sectionInfo">
        <tr>
            <td>{{= gscopeID}}</td>
            <td><a class="LookDetails" SectionId="{{= gscopeID}}">{{= gscopeName}}</a></td>
            <td>{{= districtName}}</td>
            <td>{{= sequence}}</td>
            <td>{{= showInWeb}}</td>
            <td>{{= updateTime}}</td>
            <td style="display:none" id="createTime">{{= createTime}}</td>
            <td>
                <button class="layui-btn layui-btn-primary layui-btn-small op-edit" gScopeId="{{= gscopeID}}">编辑</button>
                <button class="layui-btn layui-btn-primary  layui-btn-small op-del" gScopeId="{{= gscopeID}}">删除</button>
            </td>
        </tr>
    </script>
    <div class="c-right">

        <div class="container">
            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>字典参数-板块</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>
            <div class="layui-form" action="">
                <div class="menuButton">
                    <button class="layui-btn  AddData">新增板块</button>
                    <div class="searchRegion" style="width:398px">
                        <div class="selectTypt">
                            <select name="modules" lay-filter="Selectbk">
                                <option value="bk">板块</option>
                                <option value="xzq">行政区</option>
                            </select>
                        </div>
                        <input type="text" name="title" maxlength="20" placeholder="请输入板块" class="layui-input SecName" style="width: 200px;">
                        <span class="layui-btn btn-SearchShcool">搜索</span>
                    </div>
                </div>
            </div>
            <hr>
            <div class="c-table">

                <table class="layui-table" lay-even="" lay-skin="nob">

                    <thead>
                    <tr>
                        <th>编号</th>
                        <th>板块名称</th>
                        <th>行政区</th>
                        <th>显示顺序</th>
                        <th>官网显示</th>
                        <th>更新时间</th>
                        <th> 操作</th>
                    </tr>
                    </thead>
                    <tbody id="rows"></tbody>
                </table>

            </div>

            <div id="page">

            </div>

        </div>

        <div class="AddDataHtml">

            <form class="layui-form layui-form-pane" action="" style=" width:90%;margin:auto;margin-top:35px;">

                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>板块</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20" name="gscopeName" IsRequired placeholder="请输入板块名称" autocomplete="off" class="layui-input GesName">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>行 政 区 </label>
                    <div class="layui-input-block DisName">
                        <select name="districtID" isrequired id="DidName" class="District" lay-filter="SectSelect">
                            <option value="all">请选择行政区</option>
                            <c:forEach items="${districtViewModel}" var="model">
                                <option value="${model.districtID}">${model.districtName}</option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>经度</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20" filters="float_range" filters-range="0-180" name="longitudes" IsRequired placeholder="请输入经度" autocomplete="off" class="layui-input Longitudes">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label"><span class="icon-must">*</span>纬度</label>
                    <div class="layui-input-block">
                        <input type="text" maxlength="20" filters="float_range" filters-range="0-90" name="latitudes" IsRequired placeholder="请输入纬度" autocomplete="off" class="layui-input Latitudes">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">可选项</label>
                    <div class="layui-input-block grayBorder">
                        <input type="checkbox" lay-filter="CheckShowWeb" lay-skin="primary" class="ShowWeb" title="是否官网显示">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">显示排序</label>
                    <div class="layui-input-block SequenceGs">
                        <select class="MetroSort" name="sequence" id="Seq"></select>
                    </div>
                    <span class="getLatDis"><a href="http://api.map.baidu.com/lbsapi/getpoint/index.html" target="_blank">获取坐标</a></span>
                </div>
                <input type="hidden" name="gscopeID" autocomplete="off" class="layui-input GscopeID">
                <input type="hidden" name="createTime" autocomplete="off" class="layui-input CreateTime">
                <input type="hidden" name="updateTime" autocomplete="off" class="layui-input UpdateTime">
                <input type="hidden" name="showInWeb" autocomplete="off" class="layui-input ShowInWeb">
                <div class="btnGroup_opData">
                    <div class="layui-btn  cancelAdd" style="background-color: #BC0000;"> 取 消 </div>
                    <button class="layui-btn layui-btn-danger  Create" type="button" lay-submit lay-filter="go" style="background-color: #BC0000;" onclick="return false;"> 提 交 </button>
                </div>
            </form>

        </div>


        <div class="LookDetailHtml">

            <table class="layui-table table-detail">

                <thead>
                <tr>
                    <th colspan="2" style="text-align:center">板块详情</th>
                </tr>
                </thead>
                <tr>
                    <td style="width: 90px;">板&nbsp;块：</td>
                    <td class="Sectplate"></td>
                </tr>
                <tr>
                    <td>行政区：</td>
                    <td class="SectDistrict"></td>
                </tr>
                <tr>
                    <td>经 &nbsp;度：</td>
                    <td class="Sectlongitude"></td>
                </tr>
                <tr>
                    <td>纬&nbsp;度：</td>
                    <td class="Sectlatitude"></td>
                </tr>
                <tr>
                    <td>官网显示：</td>
                    <td class="website"></td>
                </tr>
            </table>
            <div class="layui-btn  cancelAdd closeLayer"> 确 定 </div>

        </div>
    </div>

</div>
</body>
</html>