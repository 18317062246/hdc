<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/building/managelist.css"/>
    <script type="text/javascript" src="/static/js/building/managelist.js"></script>


</head>
<body>
<div id="building">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="bodyDiv" >
                    <div class="BuildingP">
                        <div id="font-one">栋座</div>
                    </div>
                    <div class="main-top-single">
                        <div class="main-title">
                            <p>
                            <div id="estateName" class="font-one-single"></div>
                            </p>
                            <p>
                            <div class="font-two">楼盘产证名：<span id="estateFrameDetailCertName"></span></div>
                            </p>
                        </div>

                        <div class="title">
                            <div class="one-font">
                                <span>行政区：<span id="districtName"></span></span>
                                <span class="loupanNo">地理片区：<span id="zoneName"></span></span>
                                <span class="loupanNo">楼盘编号：<span id="estateCode"></span></span>
                            </div>
                        </div>
                    </div>

                    <!-- 内容框卡片部分 -->
                    <div class="main-middle layui-form">
                        <div class="main-bottom-btns">

                            <form class="layui-form" action="">
                                <div class="main-bottom-btns-add">新增栋座</div>
                            </form>

                            <div id="main-bottom-btns-edit" class="batchEditBuilding">批量编辑</div>
                            <div id="batchLockBuilding" >批量锁定</div>
                            <div id="batchUnLockBuilding" >批量解锁</div>
                            <div id="transferEstateBuilding" onclick="transferbuilding(this)">转移</div>
                            <div id="mergeEstateBuilding" onclick="mergebuilding(this)">合并</div>
                            <div id="delEstateBuilding">删除</div>
                        </div>

                        <!-- 列表部分 -->
                        <div class="tableList">
                            <table class="layui-table" lay-even lay-skin="nob">
                                <colgroup>
                                    <col width="10">
                                    <col width="130">
                                    <col>
                                </colgroup>
                                <thead>
                                <tr>
                                    <th class="checkFirst">
                                        <input type="checkbox" name="" class="cbxChooseAllEstateFrameBuilding" lay-skin="primary"
                                               lay-filter="cbxChooseAllEstateFrameBuilding">
                                    </th>
                                    <th>栋座名称</th>
                                    <th>物业用途</th>
                                    <th>栋座类型</th>
<%--                                    <th>划盘用途</th>--%>
                                    <th>起始层</th>
                                    <th>总层数</th>
                                    <th>梯/户</th>
                                    <th>竣工年代</th>
                                    <th>楼梯类型</th>
                                    <th>禁增</th>
                                    <th>禁删</th>
                                    <th>房间</th>
                                </tr>
                                </thead>
                                <tbody id="tdEstateFrameBuildingInfo">

                                </tbody>
                            </table>
                        </div>
                        <!-- 分页 -->
                        <div class="laypage">
                            <div id="page">

                            </div>
                        </div>

                        <div id="test"></div>


                    </div>



                </div>
            </el-container>
        </el-container>
    </el-container>
</div>


</body>

<!-- 合并房间或车位 -->
<script type="text/x-jquery-tmpl" class="mergeRoomHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: 35px auto;">
                                <div style="width: 475px;margin: 0 auto">
                                    <div style="margin-top: 5px">房间号合并</div>
                                    <div style="display: flex;margin-top: 5px">
                                         <input type="text" name="mergeRoomInput1" class="mergeRoomInput" readonly  id="mergeRoomInput1"  />
                                         <div class="arrow">→</div>
                                         <input type="text" name="mergeRoomInput2"  class="mergeRoomInput"  readonly  id="mergeRoomInput2"  />
                                    </div>
                                    <div style="margin-top: 5px">资料合并</div>
                                    <div style="display: flex;margin-top: 5px">
                                        <div><input id="isMergeFollow"  class="cbxmergeRoom" type="checkbox" title="跟进记录" lay-skin="primary"></div>
                                        <div><input id="isMergeContact"  class="cbxmergeRoom" type="checkbox"   title="联系人信息" lay-skin="primary"></div>
                                        <div><input id="isMergeSurvey"  class="cbxmergeRoom" type="checkbox"   title="实勘" lay-skin="primary"></div>
                                        <div><input id="isMergeEntrust"  class="cbxmergeRoom" type="checkbox"  title="委托" lay-skin="primary"></div>
                                        <div><input id="isMergeKey"  class="cbxmergeRoom" type="checkbox"   title="钥匙" lay-skin="primary"></div>
                                        <div><input id="isMergeDeal"  class="cbxmergeRoom" type="checkbox"   title="成交记录" lay-skin="primary"></div>

                                    </div>
                                    <div style="margin-top: 5px">归属人</div>
                                    <div style="margin-top: 5px">
                                                <select class="" lay-verify="required"  name="selectPropertyChiefName" id="selectPropertyChiefName" lay-filter="selectPropertyChiefName"  >
                                                    <option value="">归属人</option>
                                                </select>
                                    </div>
                                </div>
                                <div  style="display: flex;margin: 20px auto; width: 192px;">
                                    <div id="closeBtn" class="closeBtnLarge">取消</div>
                                    <div id="saveBtn"  class="saveBtnLarge" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>

<!-- 转移房间或车位 -->
<script type="text/x-jquery-tmpl" class="transferRoomHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: 35px auto;">
                                <div style="width: 440px;margin: 0 auto">
                                    <div style="margin-top: 5px">请选择楼盘<span style="color:red">（必填）</span></div>
                                    <div style="display: flex;margin-top: 5px">
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                            </select>--%>
                                        <select lay-ignore class="estateSumo2" id="estateSumo2" name="state" >
                                            <option></option>
                                        </select>
                                        </div>
                                    </div>
                                    <div style="margin-top: 5px">请选择栋座<span style="color:red">（必填）</span></div>
                                    <div style="display: flex;margin-top: 5px">
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select cname="栋座" lay-ignore multiple="multiple" placeholder="请选择" class="buildingSumo">
                                            </select>--%>
                                        <select lay-ignore cname="栋座" class="buildingSumo2" id="buildingSumo2" name="state" >
                                            <option></option>
                                        </select>
                                        </div>
                                    </div>
                                </div>
                                <div  style="display: flex;margin: 20px auto; width: 192px;">
                                    <div id="closeBtn" class="closeBtnLarge">取消</div>
                                    <div id="saveBtn"  class="saveBtnLarge" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>

<!-- 转移栋座 -->
<script type="text/x-jquery-tmpl" class="transferBuildingHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: 35px auto;">
                                <div style="width: 440px;margin: 0 auto">
                                    <div style="margin-top: 5px">选中的栋座转移到</div>
                                    <div style="display: flex;margin-top: 5px">
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select cname="栋座" lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                            </select>--%>
                                            <select lay-ignore cname="栋座" class="estateSumo2" id="estateSumo2" name="state" >
                                                <option></option>
                                            </select>
                                        </div>
                                    </div>
                                </div>
                                <div  style="display: flex;margin: 20px auto; width: 192px;">
                                    <div id="closeBtn" class="closeBtnLarge">取消</div>
                                    <div id="saveBtn"  class="saveBtnLarge" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>

<!-- 合并栋座 -->
<script type="text/x-jquery-tmpl" class="mergeBuildingHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: 35px auto;">
                                <div style="width: 440px;margin: 0 auto">
                                    <div style="margin-top: 5px">选中的栋座合并到</div>
                                    <div style="display: flex;margin-top: 5px">
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                            </select>--%>
                                        <select lay-ignore class="estateSumo2" id="estateSumo2" name="state" >
                                            <option></option>
                                        </select>
                                        </div>
                                    </div>
                                    <div style="margin-top: 5px">栋座对应关系</div>
                                    <div style="display: flex;margin-top: 5px">
                                        <div class="layui-inline" style="margin-right:5px">
                                            <table class="layui-table" id="tableBuildingRelationLeft">
                                                <thead><tr><th style="display:none">隐藏</th><th>栋座</th></tr></thead>
                                                <tbody id="tdBuildingRelationLeft">
                                                </tbody>
                                            </table>
                                        </div>

                                        <div class="layui-inline">
                                            <table class="layui-table" id="tableBuildingRelationRight">
                                                <thead><tr><th style="display:none">隐藏</th><th>合并入的栋座</th></tr></thead>
                                                <tbody id="tdBuildingRelationRight">
                                                </tbody>

                                            </table>
                                        </div>
                                    </div>
                                </div>
                                <div  style="display: flex;margin: 20px auto; width: 192px;">
                                    <div id="closeBtn" class="closeBtnLarge">取消</div>
                                    <div id="saveBtn"  class="saveBtnLarge" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>
<script type="text/x-jquery-tmpl" id="tdBuildingRelationLeftTmpl" length="1">
                <tr>
                    <td style="display:none">{{= fromBuildingID}}</td>
                    <td>
                        {{= fromBuildingName}}
                    </td>
                </tr>
</script>
<script type="text/x-jquery-tmpl" id="tdBuildingRelationRightTmpl" length="1">
                <tr>
                    <td style="display:none">{{= fromBuildingID}}</td>
                    <td>

                                        <div class="layui-inline" style="width:100% !important">
<%--                                            <select lay-ignore cname="栋座" multiple="multiple" placeholder="请选择" class="buildingSumo">
                                            </select>--%>
                                        <select lay-ignore cname="栋座" class="buildingSumo{{= fromBuildingID}}" id="buildingSumo{{= fromBuildingID}}" name="state" >
                                            <option></option>
                                        </select>
                                        </div>
                    </td>
                </tr>
</script>


<!-- 房间列表 -->
<script type="text/x-jquery-tmpl" id="tableListtwoTmpl">
                            <tr class='trRoom'><td colspan='12' class='tdRoom' id='tdRoom'>
                                <div class="tableContent">
                                    <!-- <p>房间信息</p> -->
                                    <div class="main-bottom-btns-two">

                                        <form class="layui-form" action="">
                                            <div id="mainAddRoom" class="mainAddRoom">新增房间</div>
                                        </form>
                                        <a href="/hdc/house/manage/list?buildingid={{= buildingid}}&estateID={{= estateID}}" target="view_window"><div class="main-bottom-btns-edit">销控列表</div></a>
<%--                                        <div buildingid={{= buildingid}} class="importRoom" name="importRoom" id="main-bottom-btns-edit">导入</div>
                                        <div buildingid={{= buildingid}} class="exportRoom" name="exportRoom" id="main-bottom-btns-edit">导出</div>--%>
                                        <div id="main-bottom-btns-edit" class="transferroom">转移</div>
                                        <div id="main-bottom-btns-del" class="mergeroom">合并</div>
                                        <div id="btnLock" class="main-bottom-btns-edit">锁定</div>
                                        <div id="btnUnlock"  class="main-bottom-btns-edit">解锁</div>
                                        <div id="btnRoomDelete"  class="main-bottom-btns-edit">删除</div>
                                        <input type="text" name="tableContentInput" id="tableContentInput"  />
                                        <div buildingid={{= buildingid}} id="tableContentSearch">搜索</div>
                                    </div>
                                </div>
                                <table class="layui-table secondTable" lay-even lay-skin="nob">
                                    <colgroup>
                                        <col width="10">
                                        <col width="130">
                                        <col>
                                    </colgroup>
                                    <thead>
                                    <tr>
                                        <th><input type="checkbox" name="" class="cbxChooseAllRoom" name="cbxChooseAllRoom" lay-skin="primary" lay-filter="cbxChooseAllRoom"></th>
                                        <th>房间号</th>
                                        <th>楼层</th>
                                        <th>建筑面积</th>
                                        <th>房号产证名</th>
                                        <th>房型</th>
                                        <th>锁定</th>
                                        <th>操作</th>
                                    </tr>
                                    </thead>
                                    <tbody id="tdtableListtwoTmpl">

                                    </tbody>
                                </table>
                                <div class="laypageRoom">
                                    <div id="pageRoom">
                                    </div>
                                </div>
                            </td></tr>

                        </script>

<!-- 批量编辑栋座 -->
<script type="text/x-jquery-tmpl" class="batchEditBuildingHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                                <div class="BatchEditBuildingDivOne">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="cbxDenyAdd" title="禁止新增" name="cbxDenyAdd"    lay-skin="primary" />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="cbxDenyDelete" title="禁止删除" name="cbxDenyDelete"   lay-skin="primary" />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one2 ">
                                        <div class="layui-inline inputWidth" style="margin: 0 auto;">
                                            <p>竣工年代</p>
                                            <span class="required-fields">（必填）</span>
                                            <input type="text" placeholder="" lay-verify="required"  class="batchEditBuildingCompleteYear" name="batchEditBuildingCompleteYear" id="batchEditBuildingCompleteYear"  class="layui-input inputWidth" />
                                        </div>
                                    </div>
                                </div>
                                <div class="batchEditBuildingTwoBtn">
                                    <div id="cancelBatchEditBuildingSave" class="cancelAdd">取消</div>
                                    <div id="batchEditBuildingSave"  class="submitAdd" name="batchEditBuildingSave"  lay-submit lay-filter="batchEditBuildingSave" >保存</div>
                                </div>
                            </form>
</script>

<!-- 车位列表 -->
<script type="text/x-jquery-tmpl" id="tableListthreeTmpl">
                            <tr class='trRoom'><td colspan='11' class='tdRoom' id='tdRoom'>
                                <div class="tableContent">
                                    <!-- <p>房间信息</p> -->
                                    <div class="main-bottom-btns-two">
                                        <form class="layui-form" action="">
                                            <div class="addCarport" id="addCarport" name="addCarport">新增车位</div>
                                        </form>
                                        <a href="/hdc/house/manage/list?buildingid={{= buildingid}}&estateID={{= estateID}}" target="view_window"><div class="main-bottom-btns-edit">销控列表</div></a>
<%--                                        <div buildingid={{= buildingid}} class="importRoom" name="importRoom" id="main-bottom-btns-edit">导入</div>
                                        <div buildingid={{= buildingid}} class="exportRoom" name="exportRoom" id="main-bottom-btns-edit">导出</div>--%>
                                        <div id="main-bottom-btns-edit" class="transfercarport">转移</div>
                                        <div id="main-bottom-btns-del" class="mergecarport">合并</div>
                                        <div id="btnLockCarport" class="main-bottom-btns-edit">锁定</div>
                                        <div id="btnUnlockCarport"  class="main-bottom-btns-edit">解锁</div>
                                        <div id="btnCarportDelete"  class="main-bottom-btns-edit">删除</div>
                                        <input type="text" name="tableContentInputCarport" id="tableContentInputCarport"  />
                                        <div buildingid={{= buildingid}} id="tableContentSearchCarport">搜索</div>
                                    </div>
                                </div>
                                <table class="layui-table secondTable" lay-even lay-skin="nob">
                                    <colgroup>
                                        <col width="10">
                                        <col width="130">
                                        <col>
                                    </colgroup>
                                    <thead>
                                    <tr>
                                        <th>
                                            <input type="checkbox" name="" class="cbxChooseAllCarport" lay-skin="primary" lay-filter="cbxChooseAllCarport">
                                        </th>
                                        <th>房间号</th>
                                        <th>楼层</th>
                                        <th>建筑面积</th>
                                        <th>房号产证名</th>
                                        <th>房型</th>
                                        <th>锁定</th>
                                        <th>操作</th>
                                    </tr>
                                    </thead>
                                    <tbody id="tdtableListthreeTmpl">
                                    </tbody>
                                </table>
                                <div class="laypageCarport">
                                    <div id="pageCarport">
                                    </div>
                                </div>
                            </td></tr>

                        </script>

<!-- 新增房间 -->
<script type="text/x-jquery-tmpl" class="addRoomHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">

                                <div class="contentTop-one2" style="margin-left:23px !important">
                                    <div class="layui-form-item">
                                        <input type="radio" name="roomSingle" id="roomSingle" value="roomSingle" lay-filter="roomSingle" title="生成单个" checked>
                                    </div>
                                    <div class="layui-form-item">
                                        <input type="radio" name="roomSingle" id="roomBatch" value="roomBatch" lay-filter="roomSingle" title="批量生成房间">
                                    </div>
                                </div>

                                <div class="contentTop-two">
                                    <div class="inputBox">
                                        <div class="inputBox-one2 " >
                                            <div class="layui-inline inputWidth divSingle">
                                                <p>房间号</p>
                                                <span>（必填）</span>
                                                <input style="width:166px !important;" type="text" lay-verify="required" name="roomNo" id="roomNo" placeholder="" class="layui-input inputWidth inputSingleRequiredVerify" />
                                            </div>
                                            <div class="layui-inline inputWidth divSingle">
                                                <p>楼层</p>
                                                <span>（必填）</span>
                                                <input style="width:166px !important;" type="text"  name="floor" id="floor" lay-verify="number" placeholder="" class="layui-input inputWidth inputSingleNumberVerify" />
                                            </div>
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>起始房间号</p>
                                                <span>（必填）</span>
                                                <input style="width:166px !important;" type="text" name="roomNoFrom"  id="roomNoFrom" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify" />
                                            </div>
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>结束房间号</p>
                                                <span>（必填）</span>
                                                <input style="width:166px !important;" type="text" name="roomNoTo"  id="roomNoTo" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify" />
                                            </div>

                                            <div class="layui-inline inputWidth xzfj">
                                                <p>朝向</p>
                                                <select class="" name="direction" id="direction" lay-filter="direction"  >
                                                    <option value="">朝向</option>
                                                </select>
                                            </div>

                                        </div>
                                        <div class="inputBox-two">
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>起始楼层</p>
                                                <span>（必填）</span>
                                                <input style="width:166px !important;" type="text"  name="floorFrom"  id="floorFrom" placeholder="" class="layui-input inputWidth inputBatchNumberVerify" />
                                            </div>
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>结束楼层</p>
                                                <span>（必填）</span>
                                                <input style="width:166px !important;" type="text"  name="floorTo"  id="floorTo" placeholder="" class="layui-input inputWidth inputBatchNumberVerify" />
                                            </div>
                                        </div>
                                        <div class="inputBox-two">
                                            <div class="layui-inline inputWidth">
                                                <p>建筑面积</p>
                                                <input style="width:166px !important;;" type="text" name="buildingArea" id="buildingArea" placeholder="" class="layui-input inputWidth" />
                                            </div>
                                            <div class="layui-inline inputWidth">
                                                <p>实用面积</p>
                                                <input style="width:166px !important;;" type="text" name="actualArea" id="actualArea"  placeholder="" class="layui-input inputWidth" />
                                            </div>
                                            <div class="layui-inline inputWidth divSingle">
                                                <p>房号产证名</p>
                                                <input style="width:166px !important;;" type="text" name="houseRightName" id="houseRightName"  placeholder="" class="layui-input inputWidth" />
                                            </div>
                                        </div>
                                        <div class="inputBox-three divSingle">
                                            <div class="layui-inline" id="RoomStyle">
                                                <p class="marginTop10" style="width:50px;margin-top: 10px !important;">房型</p>
                                                <input type="text" id="roomNumber" style="width:80px !important;margin-left:-5px !important;" name="roomNumber" placeholder="" class="layui-input roomInputStyle" />
                                                <p class="marginTop10" style="margin-left:2px !important;margin-top: 10px !important;">室</p>
                                                <input type="text" id="hallNumber" style="width:80px !important;margin-left:17px !important;" name="hallNumber" placeholder="" class="layui-input roomInputStyle"  />
                                                <p class="marginTop10" style="margin-left:2px !important;margin-top: 10px !important;">厅</p>
                                                <input type="text" id="toiletNumber" style="width:80px !important;margin-left:17px !important;" name="toiletNumber" placeholder="" class="layui-input roomInputStyle"  />
                                                <p class="marginTop10" style="margin-left:2px !important;margin-top: 10px !important;">卫</p>
                                                <input type="text" id="balconyNumber" style="width:80px !important;margin-left:17px !important;" name="balconyNumber" placeholder="" class="layui-input roomInputStyle" />
                                                <p class="marginTop10" style="margin-left:2px !important;margin-top: 10px !important;">阳台</p>
                                            </div>
                                        </div>
                                    </div>
                                </div>

                                <div class="contentTop-three3">
                                    <div class="CheckBox2">
                                        <div class="CheckBox-one">
                                            <input id="isLock" name="isLock" type="checkbox" name="" title="锁定" lay-skin="primary" >
                                        </div>

                                        <div class="CheckBox-two">
                                            <input id="isNewHouse" name="isNewHouse" type="checkbox" name="" title="一手房源" lay-skin="primary" >
                                        </div>

                                        <div class="CheckBox-three">
                                            <input id="isSpecialRoomNo" name="isSpecialRoomNo" type="checkbox" name="" title="特殊符号" lay-skin="primary" >
                                        </div>

                                        <div class="CheckBox-four">
                                            <input id="isDuplexHouse" name="isDuplexHouse" type="checkbox" name="" title="是否双拼" lay-skin="primary" >
                                        </div>
                                    </div>
                                </div>

                                <div class="roomBtns">
                                    <div id="roomCancel" class="cancelAdd">取消</div>
                                    <div id="roomSave"  class="submitAdd" name="roomSave"  lay-submit lay-filter="roomSave">保存</div>
                                </div>
                            </form>


                    </script>

<!-- 新增车位 -->
<script type="text/x-jquery-tmpl" class="addCarportHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                                <div class="contentTop-one2">
                                    <div class="layui-form-item">
                                        <input type="radio" name="radioCarport" lay-filter="radioCarport" value="roomSingle" title="生成单个" checked>
                                    </div>
                                    <div class="layui-form-item">
                                        <input type="radio" name="radioCarport" lay-filter="radioCarport" value="roomBatch" title="批量生成车位">
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one2 ">
                                        <div class="layui-inline inputWidth divBatch" style="display:none">
                                            <p>前缀</p>
                                            <span></span>
                                            <input style="width:65px !important"  type="text" name="namePrefix" id="namePrefix" placeholder="" class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline inputWidth divBatch" style="display:none">
                                            <p>起始车位号</p>
                                            <span>（必填）</span>
                                            <input style="width:135px !important"  type="text" name="roomNoFrom" id="roomNoFrom" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify" />
                                        </div>
                                        <div class="layui-inline inputWidth divBatch" style="display:none">
                                            <p>结束车位号</p>
                                            <span>（必填）</span>
                                            <input style="width:135px !important"   type="text" name="roomNoTo" id="roomNoTo" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify" />
                                        </div>
                                        <div class="layui-inline inputWidth divSingle " >
                                            <p>车位号</p>
                                            <span>（必填）</span>
                                            <input style="width:177px !important" lay-verify="required" name="roomNo" id="roomNo" type="text" placeholder="" class="layui-input inputWidth inputSingleRequiredVerify" />
                                        </div>
                                        <div class="layui-inline inputWidth">
                                            <p>楼层</p>
                                            <span>（必填）</span>
                                            <input style="width:177px !important" lay-verify="number" name="floor" id="floor"  type="text" placeholder="" class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline inputWidth divSingle">
                                            <p>车位产证名</p>
                                            <span>（必填）</span>
                                            <input style="width:177px !important" lay-verify="required" name="houseRightName" id="houseRightName" type="text" placeholder="" class="layui-input inputWidth inputSingleRequiredVerify" />
                                        </div>
                                    </div>
                                </div>
                                <div class="addCarportTwoBtn">
                                    <div id="carportCancel" class="cancelAdd">取消</div>
                                    <div id="carportSave"  class="submitAdd" name="carportSave"  lay-submit lay-filter="carportSave" >保存</div>
                                </div>
                            </form>


                    </script>

<!-- 新增栋座 -->
<script type="text/x-jquery-tmpl" class="addBuildingHtmlTmpl">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">

                                <div class="popHeader">
                                    <div class="addSomeBuild">
                                        <p>批量新增栋座</p>
                                    </div>
                                    <div class="addPic" id="addBuildingHtmlPic">
                                        <p>十</p>
                                    </div>
                                </div>
                                <div class="addBuildingHtmlContent">

                                </div>
                                <div class="twoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div name="saveAddBuildingHtml" class="submitAdd" id="saveAddBuildingHtml" lay-submit lay-filter="saveAddBuildingHtml">保存</div>
                                </div>
                            </form>



                    </script>
<script type="text/x-jquery-tmpl" id="addBuildingHtmlContentTopTmpl">
                                <div class="contentTop">
                                    <div class="contentTop-one">
                                        <div class="layui-form-item">
                                            <label class="layui-form-label borderNone">栋座类型</label>
<%--                                            <input type="radio" name="buildingType[{{= id}}{{= data[0].enumItemID}}]" lay-filter="buildingType[{{= id}}]" value="住宅" title="住宅" checked>
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="写字楼" title="写字楼">
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="商铺" title="商铺">
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="车位" title="车位">--%>

                                            {{each(i,buildingType) data}} <input type="radio" name="buildingType[{{= id}}]" {{if i==0}}checked{{/if}} lay-filter="buildingType[{{= id}}]" value="{{= buildingType.enumItemName}}" title="{{= buildingType.enumItemName}}"> {{/each}}
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="车位" title="车位">
                                        </div>

                                        <div class="jianhao">
                                            <p>一</p>
                                        </div>
                                    </div>
                                    <div class="contentTop-two" style="display:none">
                                        <div class="layui-inline" >
                                            <div style="display: flex;"><p>车位名称</p><p class="required-fields">（必填）</p></div>
                                            <input type="text"  name="buildingCarportName[{{= id}}]" lay-verify="requiredclose"   class="layui-input inputWidth" />
                                        </div>
                                    </div>
                                    <div class="contentTop-two">
                                        <div class="layui-inline">
                                            <div style="display: flex;"><p>栋座名称</p><p class="required-fields">（必填）</p></div>
                                            <input type="text"  name="buildingName[{{= id}}]" lay-verify="required"  class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <p>栋座产证名</p>
                                            <input type="text" placeholder="" name="certName[{{= id}}]" class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <div style="display: flex;"><p>起始层</p><p class="required-fields">（必填）</p></div>
                                            <input type="text" name="startFloor[{{= id}}]" lay-verify="number"  class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <div style="display: flex;"><p>总层数</p><p class="required-fields">（必填）</p></div>
                                            <input type="text" name="totalFloors[{{= id}}]" lay-verify="number"   placeholder="" class="layui-input inputWidth" />
                                        </div>
                                    </div>

                                    <div class="contentTop-three">
                                        <div class="layui-inline">
                                            <div style="display: flex;"><p>楼梯类型</p><p class="required-fields">（必填）</p></div>
                                            <select class="" lay-verify="required" name="selectStairType[{{= id}}]" id="selectStairType[{{= id}}]"   >
                                                <option value="">楼梯类型</option>
                                            </select>
                                        </div>
                                        <div class="layui-inline">
                                            <p>竣工年代</p>
                                            <input type="text" placeholder="" name="completeYear[{{= id}}]" id="completeYear[{{= id}}]"  class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <p>梯户数</p>
                                            <input type="text" placeholder="" style="width: 125px !important;" name="elevatorNumber[{{= id}}]"   class="layui-input inputWidth" />
                                            <p class="square3">梯</p>
                                        </div>
                                        <div class="layui-inline" style="    left: 42px;">
                                            <p style="visibility:hidden">梯户数</p>
                                            <input type="text" placeholder="" style="width: 125px !important;" name="elevatorRoomNumber[{{= id}}]"   class="layui-input inputWidth" />
                                            <p class="square3">户</p>
                                        </div>
                                    </div>

                                    <div class="contentTop-four">
                                        <div class="layui-inline">
                                            <p>栋座地址</p>
                                            <input type="text" placeholder=""   name="address[{{= id}}]"   class="address layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline" style="display:none">
                                            <p >划盘用途</p>
                                                <select class="" name="estateBusinessType[{{= id}}]" id="estateBusinessType[{{= id}}]"  >
                                                    <option value="">划盘用途</option>
                                                </select>
                                        </div>
                                    </div>
                                </div>



                    </script>
<script type="text/x-jquery-tmpl" class="addBuildingUpdateFloorTmpl">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;">

                                    <div class="addBuildingUpdateFloorDiv">
                                        <div class="layui-inline propertyUsageNameDiv">
                                            <p>物业用途</p>
                                        </div>
                                        <div class="layui-inline">
                                            <select class="" name="propertyUsage" lay-verify="required"  id="selectPropertyUsage"  lay-filter="selectPropertyUsage">
                                                    <option value="">物业用途</option>
                                            </select>
                                        </div>
                                    </div>
                                <div class="addBuildingUpdateFloorSubmit">
                                    <div name="submitAddBuilding" id="submitAddBuilding" lay-submit lay-filter="submitAddBuilding">保存</div>
                                </div>
                            </form>
</script>

<%--批量新增栋座--%>
<script type="text/x-jquery-tmpl" class="batchAddBuildingHtmlContentTmpl">
<form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
    <div class="batchAddBuildingContentTop">
        <div class="contentTop-one">
            <div class="layui-form-item">
                <label class="layui-form-label borderNone">栋座类型</label>
                <input type="radio" name="buildingType" lay-filter="buildingType" value="214" title="住宅" checked>
                <input type="radio" name="buildingType" lay-filter="buildingType" value="212" title="写字楼">
                <input type="radio" name="buildingType" lay-filter="buildingType" value="261" title="商铺">
            </div>
        </div>

        <div class="contentTop-two">
            <div class="layui-inline">
                <div style="display: flex;"><p>栋座序号</p><p class="required-fields">（必填）</p></div>
                <input type="text" name="buildingNamePrefix" lay-verify="required"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <p>&nbsp;</p>
                <input type="text" name="buildingNoFrom" lay-verify="number"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <p>&nbsp;</p>
                至
            </div>
            <div class="layui-inline">
                <p>&nbsp;</p>
                <input type="text" name="buildingNoTO" lay-verify="number"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <p>&nbsp;</p>
                <select class="" name="buildingNamePostfix"   lay-verify="required"  id="buildingNamePostfix"   >
                    <option value="">后缀</option>
                </select>
            </div>
        </div>
        <div class="contentTop-two">
            <div class="layui-inline">
                <div style="display: flex;"><p>起始层</p><p class="required-fields">（必填）</p></div>
                <input type="text" name="startFloor" lay-verify="number"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <div style="display: flex;"><p>总层数</p><p class="required-fields">（必填）</p></div>
                <input type="text" name="totalFloors" lay-verify="number"   placeholder="" class="layui-input inputWidth" />
            </div>
        </div>

        <div class="contentTop-three">
            <div class="layui-inline">
                <p>楼梯类型</p>
                <select class="" name="stairType" id="stairType"   >
                    <option value="">楼梯类型</option>
                </select>
            </div>
            <div class="layui-inline">
                <p>竣工年代</p>
                <input type="text" placeholder="" name="completeYear" id="completeYear"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <p>&nbsp;&nbsp;&nbsp;&nbsp;</p>
            </div>
            <div class="layui-inline">
                <p>梯户数</p>
                <input type="text" placeholder="" style="width: 125px !important;" name="elevatorNumber"   class="layui-input inputWidth" />
                <p class="square3">梯</p>
            </div>
            <div class="layui-inline" style="    left: 42px;">
                <p style="visibility:hidden">梯户数</p>
                <input type="text" placeholder="" style="width: 128px !important;margin-left: -4px;" name="elevatorRoomNumber"   class="layui-input inputWidth" />
                <p class="square3">户</p>
            </div>
        </div>
    </div>
        <div class="batchAddBuildingTwoBtn">
            <div id="cancelBatchAddBuildingHtml" class="cancelAdd">取消</div>
            <div name="saveBatchAddBuildingHtml" class="saveAdd" id="saveBatchAddBuildingHtml" lay-submit lay-filter="saveBatchAddBuildingHtml">保存</div>
        </div>
</form>
</script>

<!-- 编辑栋座非车位 -->
<script type="text/x-jquery-tmpl" class="batchEditHtml">
                            <form class="layui-form layui-form-pane" action="" style="margin-top: 35px;    margin-left: 50px;">
                                <div class="CheckBox">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="cbxDenyAdd" title="禁止新增" name="cbxDenyAdd"    lay-skin="primary" />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="cbxDenyDelete" title="禁止删除" name="cbxDenyDelete"   lay-skin="primary" />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="buildingAdress divRoomNoRule">
                                        <p>房号规则</p>
                                        <span>（必填）</span>
                                            <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule" lay-verify=""
                                                    lay-filter="roomNoRule">
                                                <option value="">房号规则</option>
                                            </select>
                                    </div>
                                    <div class="inputBox-one">
                                        <div class="layui-inline">
                                            <p>栋座名称</p>
                                            <span>（必填）</span>
                                            <input style="width:160px !important;" type="text" lay-verify="required"  name="buildingName" id="buildingName" placeholder=""   class="layui-input inputSize" />
                                        </div>
                                        <div class="layui-inline">
                                            <p>栋座产证名</p>
                                            <input style="width:160px !important;"  type="text" placeholder="" id="certName" name="certName" class="layui-input inputSize" />
                                        </div>
                                    </div>

                                    <div class="inputBox-two">
                                        <div class="layui-inline">
                                            <p>起始层</p>
                                            <span>（必填）</span>
                                            <input style="width:160px !important;" lay-verify="number"   type="text" placeholder="" id="startFloor" name="startFloor" class="layui-input inputSize" />
                                        </div>

                                        <div class="layui-inline">
                                            <p>总层数</p>
                                            <span>（必填）</span>
                                            <input style="width:160px !important;" lay-verify="number"   type="text" placeholder="" id="totalFloors" name="totalFloors" class="layui-input inputSize" />
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline">
                                            <p>梯户数</p>
                                            <input type="text" placeholder="" style="width: 122px !important;" name="elevatorNumber" id="elevatorNumber"   class="layui-input inputWidth" />
                                            <p style="margin-left:0px !important;" class="square2">梯</p>
                                        </div>
                                        <div class="layui-inline" style="    left: 42px;">
                                            <p style="visibility:hidden">梯户数</p>
                                            <input type="text" placeholder="" style="width: 122px !important;margin-left: 14px !important;" name="elevatorRoomNumber" id="elevatorRoomNumber"  class="layui-input inputWidth" />
                                            <p style="margin-left:0px !important;" class="square2">户</p>
                                        </div>
                                    </div>

                                    <div class="inputBox-three">
                                        <div class="layui-inline">
                                            <p>竣工年代</p>
                                            <input style="width:160px !important;"  type="text" placeholder="" id="completeYear" name="completeYear" class="layui-input inputSize" />
                                        </div>
                                        <div class="layui-inline bjdz">
                                            <p>栋座类型</p>
                                            <span>（必填）</span>
                                            <select class="" name="buildingType" lay-verify="required"   id="buildingType"
                                                    lay-filter="buildingType">
                                                <option value="">栋座类型</option>
                                            </select>
                                        </div>
                                    </div>

                                    <div class="buildingAdress">
                                        <p>栋座地址</p>
                                        <input style="width:340px !important;"  type="text" placeholder="" id="address" name="address" class="layui-input inputSize-two" />
                                    </div>
                                </div>
                                <div class="editBuildingTwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div id="editEstateFrameBuildingDetail" name="editEstateFrameBuildingDetail" class="submitAdd"  lay-submit lay-filter="editEstateFrameBuildingDetail">保存</div>
                                </div>
                            </form>



                    </script>
<%--编辑栋座车位--%>
<script type="text/x-jquery-tmpl" class="batchEditCarportBuildingHtml">
                            <form class="layui-form layui-form-pane" action="" style="margin-top: 35px;    margin-left: 50px;">
                                <div class="CheckBox">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="cbxDenyAdd" title="禁止新增" name="cbxDenyAdd"    lay-skin="primary" />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="cbxDenyDelete" title="禁止删除" name="cbxDenyDelete"   lay-skin="primary" />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one">
                                        <div class="layui-inline">
                                            <p>栋座名称</p>
                                            <span>（必填）</span>
                                            <input style="width:335px !important;" type="text" lay-verify="required"  name="buildingName" id="buildingName" placeholder=""   class="layui-input inputSize" />
                                        </div>
                                    </div>
                                </div>
                                <div class="editBuildingTwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div id="editEstateFrameBuildingDetail" name="editEstateFrameBuildingDetail" class="submitAdd" lay-submit lay-filter="editEstateFrameBuildingDetail">保存</div>
                                </div>
                            </form>



                    </script>
<!-- 楼层列表 -->
<script type="text/x-jquery-tmpl" class="editFloorHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                                <div class="editBtns">
                                    <div class="addFloor">新增楼层</div>
                                    <div class="batchEdit">批量编辑</div>
                                    <div class="batchDelBuildingFloor" id="batchDelBuildingFloor">批量删除</div>
                                </div>

                                <div class="tableList">
                                    <table class="layui-table" lay-even="" lay-skin="nob" lay-size="sm">
                                        <colgroup>
                                            <col width="50">
                                            <col width="100">
                                            <col>
                                        </colgroup>
                                        <thead>
                                        <tr>
                                            <th>
                                                <input type="checkbox" name="" id="cbxChooseAllBuildingFloor" class="cbxChooseAllBuildingFloor" lay-skin="primary" lay-filter="cbxChooseAllBuildingFloor">
                                            </th>
                                            <th>楼层</th>
                                            <th>物业用途</th>
                                            <th>描述</th>
                                            <th>禁止放盘</th>
                                            <th>只租不售</th>
                                            <th>房号规则</th>
                                            <th>操作</th>
                                        </tr>
                                        </thead>
                                        <tbody  id="tdBuildingFloorInfo">


                                        </tbody>

                                    </table>

                                </div>

                                <div class="popEditBtns">
                                    <div class="editFloorCancelDiv cancelAdd" >取消</div>
                                    <%--<div class="popSave">保存</div>--%>
                                </div>
                            </form>



                    </script>

<!-- 编辑楼层 -->
<script type="text/x-jquery-tmpl" class="tableEditHtml">
                            <form class="layui-form layui-form-pane" action="" style="margin-left: 60px;margin-top: 20px;">
                                <div class="CheckBox">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary"/>
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary" />
                                    </div>
                                </div>
                                <div>
                                            <div class='divSingle'>
                                            <p class="p-single">描述</p>
                                            <input type="text"  style="width: 300px !important;" class="layui-input input-single" id="floorDESC" name="floorDESC"/>
                                            </div>
                                            <div style="display: flex;">
                                            <p  class="p-single">物业用途</p>
                                            <p style="margin-left:0px" class="p-single required-fields">（必填）</p>
                                            </div>
                                            <div class="input-single bjlc">
                                            <select class="" name="propertyUsage" lay-verify="required"  id="selectPropertyUsage"  lay-filter="selectPropertyUsage">
                                                    <option value="">物业用途</option>
                                            </select>
                                            </div>
                                             <div style="display: flex;">
                                            <p  class="p-single">房号规则</p>
                                            <p style="margin-left:0px" class="p-single required-fields">（必填）</p>
                                            </div>
                                            <div class="input-single bjlc">
                                            <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule"
                                                    lay-filter="roomNoRule">
                                                <option value="">房号规则</option>
                                            </select>
                                            </div>
                                             <div style="display: flex;">
                                            <p class="p-single">划盘用途</p>
                                            <p style="margin-left:0px" class="p-single required-fields">（必填）</p>
                                            </div>
                                            <div class="input-single bjlc">
                                                <select class="selects" name="estateBusinessType" id="selectEstateBusinessType" lay-verify="required"  lay-filter="selectEstateBusinessType">
                                                    <option value="">划盘用途</option>
                                                </select>
                                            </div>
                                </div>
                                <div class="tableEditTwoBtn" >
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div  name="editBuildingFloorDetail" id="editBuildingFloorDetail" class="submitAdd" lay-submit lay-filter="editBuildingFloorDetail">保存</div>
                                </div>
                            </form>



                    </script>

<!-- 新增楼层 -->
<script type="text/x-jquery-tmpl" class="addEstateHtml">
                            <form class="layui-form layui-form-pane" action="" style="margin: 10px auto;width: 334px;">
                                <div class="CheckBox">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary"
                                               />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary"
                                               />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth">
                                            <p>生成楼层</p>
                                            <span>（必填）</span>
<%--                                            <div class="inputBoxTwo">
                                                <input type="text" placeholder="" class="layui-input inputStyle" lay-verify="number" id="floorName" name="floorName"/>
                                                <p class="square">层</p>
                                            </div>--%>
                                            <div style="display: flex;">
                                                <input type="text" style="width:140px !important" placeholder="起始楼层" class="layui-input inputStyle" lay-verify="number" id="startFloor" name="startFloor"/>
                                                <input type="text" style="width:140px !important" placeholder="结束楼层" class="layui-input inputStyle" lay-verify="number" id="totalFloors" name="totalFloors"/>
                                            </div>


                                        </div>
                                    </div>
                                    <div class="inputBox-two" >
                                        <div class="layui-inline inputWidth">
                                            <p>物业用途</p>
                                            <span>（必填）</span>
                                            <div class="inputBoxTwo xzlc" style="margin-left: 18px;">
                                                <select class="selects" name="propertyUsage" id="selectPropertyUsage" lay-verify="required" lay-filter="selectPropertyUsage">
                                                    <option value="">物业类型</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two" >
                                        <div class="layui-inline inputWidth">
                                            <p>划盘用途</p>
                                            <span>（必填）</span>
                                            <div class="inputBoxTwo xzlc" style="margin-left: 18px;">
                                                <select class="selects" name="estateBusinessType" id="selectEstateBusinessType" lay-verify="required" lay-filter="selectEstateBusinessType">
                                                    <option value="">划盘用途</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth">
                                            <p>层高</p>
                                            <div class="inputBoxTwo">
                                                <input type="text" placeholder="住宅"  class="layui-input inputStyle" id="floorHight" name="floorHight"/>
                                                <p class="square">米</p>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth fhgz">
                                            <p>房号规则</p>
                                            <span>（必填）</span>
                                            <div class="inputBoxTwo" style="margin-left: 18px !important;">
                                                <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule" lay-verify=""
                                                        lay-filter="roomNoRule">
                                                    <option value="">房号规则</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>

                                </div>
                                <div class="addEstateTwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div name="addBuildingFloorDetail" id="addBuildingFloorDetail" class="submitAdd" lay-submit
                                         lay-filter="addBuildingFloorDetail">保存
                                    </div>
                                </div>
                            </form>

                    </script>


<!-- 批量编辑楼层 废弃 合并到编辑楼层 -->
<script type="text/x-jquery-tmpl" class="batchEditTwoHtml">
                            <form class="layui-form layui-form-pane" action="" style="margin-left:65px; margin-top: 20px;">
                                <div class="CheckBox">
<%--                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary" checked/>
                                    </div>--%>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary" checked/>
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one">
                                        <div class="layui-form-item">
                                        <p>用电类型</p>
                                            <div style="margin-left: 20px;" class="plbjlc">
                                            <select name="electricityType" id="electricityType" class="electricityType"  lay-verify="" lay-filter="electricityType">
                                                <option value="-1">请选择</option>
                                                <option value="民电">民电</option>
                                                <option value="商电">商电</option>
                                            </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth">
                                            <p>物业用途</p>
                                            <div  style="margin-left: 20px;" class="plbjlc">
                                            <select class="selects" name="selectPropertyUsage" id="selectPropertyUsage" lay-verify="" lay-filter="selectPropertyUsage">
                                                <option value="-1">物业类型</option>
                                            </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-three">
                                        <div class="layui-inline inputWidth">
                                            <p>房号规则</p>
                                            <input type="text" name="roomNoRule" id="roomNoRule" placeholder="楼层+房间号（1位字母）" style="width: 299px !important;" class="layui-input inputWidth"/>
                                        </div>
                                    </div>
                                </div>
                                <div class="TwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div name="batchEditBuildingFloorDetail" id="batchEditBuildingFloorDetail" lay-submit lay-filter="batchEditBuildingFloorDetail" >保存</div>
                                </div>
                            </form>


                    </script>


<script type="text/x-jquery-tmpl" id="tdBuildingFloorInfoTmpl" length="8">
                            <tr>
                                <td>
                                    <input type="checkbox" name="cbxChooseBuildingFloor" id="cbxChooseBuildingFloor" lay-skin="primary" floorID="{{= floorID}}" class="cbxChooseBuildingFloor" " lay-filter="cbxChooseBuildingFloor">
                                    <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                                        <i class="layui-icon layui-icon-ok"></i>
                                    </div>
                                </td>
                                <td>{{= floor}}</td>
                                <td>{{= propertyUsage}}</td>
                                <td>{{= floorDESC}}</td>
                                <td>{{= noPublic}}</td>
                                <td>{{= isOnlyRent}}</td>
                                <td>{{= roomNoRule}}</td>
                                <td class="nowarp">
                                    <div floorID="{{= floorID}}" floorName="{{= floorName}}" class="tableEdit1 edit">编辑</div>
                                    <div floorID="{{= floorID}}" class="tableEdit edit" id="delBuildingFloor">删除</div>
                                </td>
                            </tr>



</script>

<script type="text/x-jquery-tmpl" id="tdEstateFrameBuildingInfoTmpl" length="11">
                    <tr buildingid="{{= buildingID}}" buildingName="{{= buildingName}}">
                        <td class="checkFirst">
                                    <input type="checkbox" name="cbxChooseEstateFrameBuilding" lay-skin="primary" buildingName="{{= buildingName}}" buildingid="{{= buildingID}}" class="cbxChooseEstateFrameBuilding" " lay-filter="cbxChooseEstateFrameBuilding">
                                    <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                                        <i class="layui-icon layui-icon-ok"></i>
                                    </div>

                        </td>
                        <td class="edit editFloor" buildingTypeName="{{= buildingTypeName}}" buildingid="{{= buildingID}}">{{= buildingName}}</td>
                        <td>{{= propertyUsage}}</td>
                        <td>{{= buildingTypeName}}</td>
<%--                        <td>{{= estateBusinessType}}</td>--%>
                        <td>{{= startFloor}}</td>
                        <td class="{{if buildingTypeName!="车位"}}edit sumFloor{{/if}}" buildingid="{{= buildingID}}">{{= totalFloors}}</td>
                        <td>{{= elevatorNumber}}/{{= elevatorRoomNumber}}</td>
                        <td>{{= completeYear}}</td>
                        <td>{{= stairTypeName}}</td>
                        <td>{{= denyAdd}}</td>
                        <td>{{= denyDelete}}</td>
                        <td class="edit"><a testid="11" buildingid="{{= buildingID}}" buildingTypeName="{{= buildingTypeName}}" propertyUsage="{{= propertyUsage}}" href="javascript:void(0);" class="tdRoomNum edit" id="tdRoomNum" >{{= roomNumber}}<img src="/static/img/展开箭头.png"></a></td>
                    </tr>



</script>

<script type="text/x-jquery-tmpl" id="tdtableListtwoTmplTmpl" length="8">
                    <tr>
                        <td><input type="checkbox" roomCode="{{= roomCode}}" name="" class="cbxChooseRoom" lay-skin="primary" lay-filter="cbxChooseRoom"></td>
                        <td>{{= roomNo}}</td>
                        <td>{{= floor}}</td>
                        <td>{{= buildingArea}}</td>
                        <td>{{= houseRightName}}</td>
                        <td>{{= houseType}}</td>
                        <td>{{= isLock}}</td>
                        <td class="nowarp">
                             <div roomCode="{{= roomCode}}" class="tableEdit edit" id="roomEdit">编辑</div>
                            <div roomCode="{{= roomCode}}" class="tableEdit edit" id="roomDelete">删除</div>
                        </td>
                    </tr>


</script>

<script type="text/x-jquery-tmpl" id="tdtableListthreeTmplTmpl" length="8">
                    <tr>
                        <td><input type="checkbox" roomCode="{{= roomCode}}" name="" class="cbxChooseCarport" lay-skin="primary" lay-filter="cbxChooseCarport"></td>
                        <td>{{= roomNo}}</td>
                        <td>{{= floor}}</td>
                        <td>{{= buildingArea}}</td>
                        <td>{{= houseRightName}}</td>
                        <td>{{= houseType}}</td>
                        <td>{{= isLock}}</td>
                        <td class="nowarp">
                            <div roomCode="{{= roomCode}}" class="tableEdit edit" id="carportEdit">编辑</div>
                            <div roomCode="{{= roomCode}}" class="tableEdit edit" id="carportDelete">删除</div>
                        </td>
                    </tr>


</script>

<script>
    new Vue({
        el: '#building',
        data() {
            return {
                pickedIndex: 0,
                menus: [],
            }
        },

        mounted() {
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
        },
        methods: {
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
            },
            userLogout() {
                userLogout();
            },
            jumpUrl(navigationName, domainName, menuUrl) {
                if(navigationName != '楼盘字典') {
                    // 跳转
                    window.location.href = domainName+menuUrl
                } else {
                    // 跳转
                    window.location.href = menuUrl
                }
            },
        },
    })
</script>
</html>