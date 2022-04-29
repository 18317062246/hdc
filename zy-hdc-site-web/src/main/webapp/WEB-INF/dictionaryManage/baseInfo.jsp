<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>字典参数-楼盘基本信息</title>
    <jsp:include page="../include/head.jsp"/>
    <script type="text/javascript" src="/static/js/Dictionary/BaseInfo.js"></script>
</head>
<body>
<jsp:include page="../include/topNew.jsp"/>
<div class="layui-body" style="left: 50px">
    <script type="text/x-jquery-tmpl" id="BaseInfo">
        <div class="Basegroup">
            <div class="baseName" keyid="{{= enumID}}">{{= enumDescription}}</div>
            <div class="{{= enumName}}" id="{{= enumID}}">
                <div>
                    <div class="Enumdiv">
                        <ul class="EnumItem"></ul>
                        <div class="acGroup">
                            <span class="layui-btn layui-btn-primary btnOpBaseInfo" style="" enumtype="{{= enumDescription}}" enumnameen="{{= enumName}}" keyid="{{= enumID}}" types="户型">新增</span>
                            <span class="layui-btn layui-btn-primary btnOpBaseInfo" style="" enumtype="{{= enumDescription}}" enumnameen="{{= enumName}}" keyid="{{= enumID}}" types="户型">编辑</span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </script>

    <script type="text/x-jquery-tmpl" id="BaseItem">
        <span class=" itload" keyItemID="{{= itemID}}" keyEnumID="{{= enumID}}">{{= itemName}}</span>
        <span class="xzzd"></span>
    </script>

    <script type="text/x-jquery-tmpl" id="fxMb">
        <input type="checkbox" lay-skin="primary" name="RelationIdList" lay-filter="filterFxZd" value="{{= itemID}}" title="{{= itemName}}" keyid="{{= itemID}}" class="{{= itemID}}">
    </script>
    <div class="c-right">

        <div class="container">

            <fieldset class="layui-elem-field" style="text-align: left; width: 1029px ; padding: 7px;">
                <legend>字典参数-楼盘基本信息</legend>
                <jsp:include page="./partialDis.jsp"/>
            </fieldset>
            <div class="c-baseinfo">

            </div>
        </div>
    </div>

    <!-- 新增/编辑-->
    <div class="html_baseInfo  lay-html">
        <form class="layui-form layui-form-pane base-item" action="" style=" width:90%;margin:auto;margin-top:35px;">
            <div class="layitem-group">
                <div class="layitem-group-item">
                    <div class="layui-form-item">
                        <label class="layui-form-label"><span class="icon-must">*</span>显示排序</label>
                        <div class="layui-input-block">
                            <input type="text" name="Sequence" maxlength="5" filters="number" IsRequired placeholder="请输入序号" autocomplete="off" class="layui-input Sequence">
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label"><span class="icon-must">*</span>新增字段名</label>
                        <div class="layui-input-block">
                            <input type="text" name="ItemName" maxlength="20" IsRequired placeholder="请输入字段名" autocomplete="off" class="layui-input ItemName">
                        </div>
                    </div>

                    <div class="layui-form-item" style="display:none;">
                        <div class="layui-input-block">
                            <input type="text" name="EnumID" autocomplete="off" class="EnumID">
                        </div>
                    </div>

                    <div class="layui-form-item" style="display:none;">
                        <div class="layui-input-block">
                            <input type="text" name="ItemID" autocomplete="off" class="ItemID">
                        </div>
                    </div>

                    <div class="layui-form-item" style="display:none;">
                        <div class="layui-input-block">
                            <input type="text" name="UpTime" autocomplete="off" class="UpTime">
                        </div>
                    </div>

                    <span class="layui-btn item-operate"><i class="layui-icon">&#x1006;</i></span>
                </div>
            </div>

            <div class="btnGroup_opData">
                <div class="layui-btn  cancelAdd" style="background-color: #BC0000;"> 取 消 </div>
                <button class="layui-btn layui-btn-danger  Create" type="button" lay-submit lay-filter="go" style="background-color: #BC0000;" onclick="return false;"> 提 交 </button>
            </div>
        </form>
    </div>
    <!-- 房型信息新增/编辑-->
    <div class="html_HouseType">
        <form class="layui-form layui-form-pane base-item" action="" style="width: 90%;margin: auto;margin-top: 35px;">
            <div class="layitem-group HouseTypeGroup">
                <div class="layitem-group-item HousTypeClass">
                    <div class="layui-form-item" style="width: 200px;">
                        <label class="layui-form-label"><span class="icon-must">*</span>显示排序</label>
                        <div class="layui-input-block">
                            <input type="text" name="Sequence" maxlength="5" filters="number" IsRequired placeholder="请输入序号" autocomplete="off" class="layui-input Sequence">
                        </div>
                    </div>
                    <div class="layui-form-item" style="width: 250px;">
                        <label class="layui-form-label"><span class="icon-must">*</span>字段名</label>
                        <div class="layui-input-block">
                            <input type="text" name="ItemName" maxlength="20" IsRequired placeholder="请输入字段名" autocomplete="off" class="layui-input ItemName">
                        </div>
                    </div>

                    <div class="layui-form-item" style="width: 150px;">
                        <label class="layui-form-label">应用值为</label>
                        <div class="layui-input-block ItValue">
                            <select class="ItemValue" lay-filter="ItemValueSelect">
                                <option value="=">=</option>
                                <option value=">">></option>
                                <option value="<"><</option>
                            </select>
                        </div>
                        <input type="hidden" value="" class="ItemValueInput" />
                    </div>

                    <div class="layui-form-item HoValue" style="width: 100px;">
                        <select class="HousValue" lay-filter="HouSelect">
                            <option value="1">1室</option>
                            <option value="2">2室</option>
                            <option value="3">3室</option>
                            <option value="4">4室</option>
                            <option value="5">5室</option>
                            <option value="6">6室</option>
                            <option value="7">7室</option>
                            <option value="8">8室</option>
                            <option value="9">9室</option>
                            <option value="10">10室</option>
                        </select>
                    </div>
                    <div class="layui-form-item" style="display:none;">
                        <div class="layui-input-block">
                            <input type="text" name="EnumID" autocomplete="off" class="EnumID">
                        </div>
                    </div>

                    <div class="layui-form-item" style="display:none;">
                        <div class="layui-input-block">
                            <input type="text" name="ItemID" autocomplete="off" class="ItemID">
                        </div>
                    </div>

                    <div class="layui-form-item" style="display:none;">
                        <div class="layui-input-block">
                            <input type="text" name="UpTime" autocomplete="off" class="UpTime">
                        </div>
                    </div>
                    <span class="layui-btn item-operate"><i class="layui-icon">&#x1006;</i></span>
                </div>
            </div>

            <div class="btnGroup_opData">
                <div class="layui-btn  cancelAdd" style="background-color: #BC0000;"> 取 消 </div>
                <button class="layui-btn layui-btn-danger  Create" type="button" lay-submit lay-filter="HuosTypego" style="background-color: #BC0000;" onclick="return false;"> 提 交 </button>
            </div>
        </form>
    </div>
    <!--选择字段编辑页面-->
    <div class="html_SelectField">

        <form class="layui-form layui-form-pane base-item" action="" style=" width:90%;margin: auto;margin-top: 35px;">
            <div class="fxList">

            </div>
            <div class="btnGroup_opData">
                <div class="layui-btn  cancelAdd" style="background-color: #BC0000;"> 取 消 </div>
                <button class="layui-btn layui-btn-danger  Create" type="button" lay-submit lay-filter="editfxzd" style="background-color: #BC0000;" onclick="return false;">保存</button>
            </div>
        </form>
    </div>

</div>
</body>
</html>