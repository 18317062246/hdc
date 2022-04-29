<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-门店</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/Store.js"></script>
</head>
<body>
<jsp:include page="../include/topNew.jsp"/>
<div class="layui-body" style="left: 50px">
    <script type="text/x-jquery-tmpl" id="StoreLoadtmp">
        <tr>
            <td style="width:160px;white-space:inherit;"><a class="LookDetails" keyid="{{= storeID}}">{{= storeName}}</a></td>
            <td>{{= districtName}}</td>
            <td>{{= gscopeName}}</td>
            <td style="width:300px;white-space:inherit;">{{= storeAddress}}</td>
            <td>{{= storeTEL}}</td>
            <td>{{= updateTime}}</td>
            <td class="nowarp">
                <button class="layui-btn layui-btn-primary layui-btn-small op-edit" keyid="{{= storeID}}">编辑</button>
                <button class="layui-btn layui-btn-primary  layui-btn-small op-del" keyid="{{= storeID}}">删除</button>
            </td>
        </tr>
    </script>
    <div class="c-right">
        <div class="container">
            <fieldset class="layui-elem-field" style="text-align: left;">
                <legend>字典参数- 门店</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>
            <div class="layui-form" action="">
                <div class="menuButton">
                    <button class="layui-btn layui-btn-danger AddData">新增门店</button>
                    <div class="searchRegion" style="width:398px">
                        <div class="selectTypt">
                            <select name="modules" lay-filter="SelectMd">
                                <option value="md">门店</option>
                                <option value="bk">板块</option>
                                <option value="xzq">行政区</option>
                            </select>
                        </div>

                        <input type="text" maxlength="20" name="title" placeholder="请输入门店" class="layui-input storename" style="width: 200px;">
                        <span class="layui-btn layui-btn-danger btn-SearchShcool">搜索</span>
                    </div>
                </div>
            </div>
            <hr>
            <div class="c-table">

                <table class="layui-table" lay-even="" lay-skin="nob">

                    <thead>
                    <tr>
                        <th>门店</th>
                        <th>所属行政区</th>
                        <th>板块</th>
                        <th>地址</th>
                        <th>电话</th>
                        <th>更新时间</th>
                        <th> 操作</th>
                    </tr>
                    </thead>
                    <tbody class="StoreInfo"></tbody>
                </table>

            </div>

            <div id="page">

            </div>

        </div>

        <div class="AddDataHtml">
            <form class="layui-form layui-form-pane" action="" style=" width:90%;margin:auto;margin-top:35px;">

                <table border="0" cellspacing="0" cellpadding="0" class="tb_addSchool">
                    <tr>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>门店名称</label>
                                <div class="layui-input-block">
                                    <input type="text" maxlength="20" name="StoreName" IsRequired placeholder="请输入门店名称" autocomplete="off" class="layui-input StoreName">
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must"></span>门店电话</label>
                                <div class="layui-input-block">
                                    <input type="text" maxlength="12" name="StoreTEL"  filters="tel" placeholder="请输入电话号码" autocomplete="off" class="layui-input StoreTEL">
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>行政区</label>
                                <div class="layui-input-block DIsName">
                                    <select name="DistrictID" isrequired id="DistrictName" class="Disnames" lay-filter="DiName">
                                        <option value="all">请选择行政区</option>
                                        <c:forEach items="${districtViewModel}" var="model">
                                            <option value="${model.districtID}">${model.districtName}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>官网板块</label>
                                <div class="layui-input-block GsName">
                                    <select name="GscopeID" isrequired class="GsID">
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
                                    <input type="text" filters="float_range" filters-range="0-180" maxlength="20" IsRequired name="Longitudes" placeholder="请输入纬度" autocomplete="off" class="layui-input Longitudes">
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>纬度</label>
                                <div class="layui-input-block">
                                    <input type="text" filters="float_range" name="Latitudes" maxlength="20" filters-range="0-90" IsRequired placeholder="请输入纬度" autocomplete="off" class="layui-input Latitudes">
                                </div>
                                <span class="getLatStore"><a href="http://api.map.baidu.com/lbsapi/getpoint/index.html" target="_blank">获取坐标</a></span>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <div class="layui-form-item">
                                <label class="layui-form-label">主营小区</label>
                                <div class="layui-input-block addText">
                                    <div class="item-group">
                                        <input type="text" filters="fromDrop" value="" placeholder="请输入小区名称" class="layui-input lp-add StoreText ui-autocomplete-input EsName" autocomplete="off">
                                        <input type="hidden" name="HouseList" value="0" autocomplete="off" class="layui-input StoreIDList">
                                        <span class="layui-btn item-operate item-addVillage"><i class='layui-icon'>&#xe654;</i></span>
                                    </div>
                                </div>
                            </div>
                        </td>

                    </tr>
                    <tr>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must"></span>运营状态</label>
                                <div class="layui-input-block">
                                    <select name="Status" class="Status">
                                        <option value="0">营运</option>
                                        <option value="1">休眠</option>
                                        <option value="2">撤铺</option>
                                    </select>
                                </div>
                            </div>
                        </td>
                        <td>
                            <c:if test="${keyBoxState}">
                                <div class="layui-form-item">
                                    <label class="layui-form-label">钥匙箱状态</label>
                                    <div class="layui-input-block">
                                        <select name="CentaBoxSwitch" class="CentaBoxSwitch">
                                            <option value="false">关闭</option>
                                            <option value="true">开启</option>
                                        </select>
                                    </div>
                                </div>
                            </c:if>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <div class="layui-form-item">
                                <label class="layui-form-label"><span class="icon-must">*</span>门店地址</label>
                                <div class="layui-input-block">
                                    <input type="text" name="StoreAddress" IsRequired placeholder="请输入门店地址" maxlength="50" autocomplete="off" class="layui-input StoreAddress">
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <div class="layui-form-item">
                                <label class="layui-form-label school-label">门店简介</label>
                                <div class="layui-input-block">
                                    <textarea placeholder="请输入门店简介" name="StoreInfo" class="layui-textarea school-text num_jianjie StorInfo" maxlength="500" tj="num_storejj"></textarea>
                                    <span class="num_storejj">还能输入<span style="color:#D50000" class="num_jj">500</span>个字</span>
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <div class="layui-form-item">
                                <label class="layui-form-label school-label">门店荣誉</label>
                                <div class="layui-input-block">
                                    <textarea placeholder="请输入门店荣誉" name="StoreHonor" class="layui-textarea school-text num_rongyu StoreHonor" maxlength="500" tj="num_storery"></textarea>
                                    <span class="num_storery">还能输入<span style="color:#D50000" class="num_ry">500</span>个字</span>
                                </div>
                            </div>
                        </td>
                    </tr>
                </table>
                <input type="hidden" name="StoreID" autocomplete="off" class="layui-input StoreID">
                <input type="hidden" name="CreateTime" autocomplete="off" class="layui-input CreateTime">
                <input type="hidden" name="UpdateTime" autocomplete="off" class="layui-input UpdateTime">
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
                    <th colspan="4" style="text-align:center">门店详情</th>
                </tr>
                </thead>
                <tr>
                    <td style="width: 90px;">门店名称：</td>
                    <td class="StoName"></td>
                    <td style="width: 90px;">门店电话：</td>
                    <td class="StorePhone"></td>
                </tr>
                <tr>
                    <td>行&nbsp;&nbsp;政&nbsp;&nbsp;区：</td>
                    <td class="District"></td>
                    <td>板&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;块：</td>
                    <td class="Gscope"></td>
                </tr>

                <tr>
                    <td>经 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;度：</td>
                    <td class="StoreLongitudes"></td>
                    <td>纬&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;度：</td>
                    <td class="StoreLatitudes"></td>
                </tr>
                <tr>
                    <c:choose>
                        <c:when test="${keyBoxState}">
                            <td>
                                运营状态：
                            </td>
                            <td class="StoStatus"></td>
                            <td>
                                钥匙箱状态
                            </td>
                            <td class="StoCentaBoxSwitch"></td>
                        </c:when>
                        <c:otherwise>
                            <td>
                                运营状态：
                            </td>
                            <td colspan="3" class="StoStatus"></td>
                        </c:otherwise>
                    </c:choose>
                </tr>
                <tr>
                    <td>主营小区：</td>
                    <td colspan="3" class="Estate"></td>
                </tr>
                <tr>
                    <td>门店简介：</td>
                    <td colspan="3" class="StoreIntroduce"></td>
                </tr>
                <tr>
                    <td>门店荣誉：</td>
                    <td colspan="3" class="Stohonor"></td>
                </tr>
                <tr>
                    <td>门店地址：</td>
                    <td colspan="3" class="StoAddress"></td>
                </tr>
            </table>
            <div class="layui-btn  cancelAdd closeLayer"> 确 定 </div>

        </div>
    </div>


</div>
</body>
</html>