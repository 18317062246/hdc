<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>

    <jsp:include page="../../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/building/managelist.css"/>
    <script type="text/javascript" src="/static/js/estateframe/building/managelist.js"></script>


</head>
<body>
<div class="header">
    <!-- max logo -->
    <div class="maxPic">
        <img src="/static/img/maxPic.png">
    </div>
    <!-- message logo 和 bubble -->
    <div class="messagePic">
        <img src="/static/img/messagePic.png">
        <div class="bubble">
            99+
        </div>
    </div>

    <div class="toolPic">
        <img src="/static/img/toolPic.png">
    </div>

    <div class="head">
        <div class="pic"></div>
    </div>

    <div class="CentaFont">Centa</div>

    <div class="shu">
        |
    </div>

    <!-- 退出按钮 -->
    <div class="quitBtn">退出</div>
</div>
<!-- left side-->
<div class="c-center">
    <div class="c-left">
        <ul class="layui-nav layui-nav-tree" lay-filter="test">
            <li class="layui-nav-item">
                <div><img src="/static/img/home.png"></div>
                <div><a href="">首页</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/img/住宅.png"></div>
                <div><a href="">住宅</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/img/写字楼.png"></div>
                <div><a href="">写字楼</a></div>
            </li>
            <li class="layui-nav-item ">
                <div><img src="/static/img/商铺.png"></div>
                <div><a href="">商铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/云端刷新.png"></div>
                <div><a href="">云铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/营销.png"></div>
                <div><a href="">营销</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/406报表-线性.png"></div>
                <div><a href="">报表</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/安全.png"></div>
                <div><a href="">安全</a></div>
            </li>
        </ul>
    </div>
    <!-- main 楼盘字典中间部分 -->
    <div class="main">
        <div class="layui-tab">
            <ul class="layui-tab-title">
                <li class="layui-this">首页</li>
                <li>通盘房源</li>
                <li>房源详情</li>
            </ul>
        </div>
        <div class="BuildingP">
            <p>栋座</p>
        </div>
        <div class="main-top">
            <div class="main-title">
                <p>
                <div id="estateName" class="font-one"></div>
                </p>
                <p>
                <div class="font-two">楼盘产证名：<span id="certName"></span></div>
                </p>
            </div>

            <div class="title">
                <div class="one-font">
                    <span>城区：<span id="districtName">福田南区</span></span>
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

                <div id="main-bottom-btns-edit">批量编辑</div>

                <div id="main-bottom-btns-del">转移</div>
                <div id="main-bottom-btns-del">合并</div>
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
                        <th>
                            <input type="checkbox" name="" class="cbxChooseAllEstateFrameBuilding" lay-skin="primary"
                                   lay-filter="cbxChooseAllEstateFrameBuilding">
                        </th>
                        <th>栋座名称</th>
                        <th>物业用途</th>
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
            <!-- 房间列表 -->
            <script type="text/x-jquery-tmpl" id="tableListtwoTmpl">
            <tr class='trRoom'><td colspan='11' class='tdRoom' id='tdRoom'>
                <div class="tableContent">
                    <!-- <p>房间信息</p> -->
                    <div class="main-bottom-btns-two">

                        <form class="layui-form" action="">
                            <div id="mainAddRoom" class="mainAddRoom">新增房间</div>
                        </form>
                        <a href="/estateframe/building/room/manage/list?buildingid={{= buildingid}}" target="view_window"><div class="main-bottom-btns-edit">销控列表</div></a>
                        <div buildingid={{= buildingid}} class="importRoom" name="importRoom" id="main-bottom-btns-edit">导入</div>
                        <div buildingid={{= buildingid}} class="exportRoom" name="exportRoom" id="main-bottom-btns-edit">导出</div>
                        <div id="main-bottom-btns-edit">转移</div>
                        <div id="main-bottom-btns-del">合并</div>
                        <div id="main-bottom-btns-del">锁定</div>
                        <div id="main-bottom-btns-del">解锁</div>
                        <div id="tableContentInput"> </div>
                        <div id="tableContentSearch">搜索</div>
                    </div>
                </div>
                <table class="layui-table" lay-even lay-skin="nob">
                    <colgroup>
                        <col width="10">
                        <col width="130">
                        <col>
                    </colgroup>
                    <thead>
                    <tr>
                        <th><input type="checkbox" name="" class="cbxChooseAllRoom" lay-skin="primary" lay-filter="cbxChooseAllRoom"></th>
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
            </td></tr>
            </script>

            <!-- 车位列表 -->
            <script type="text/x-jquery-tmpl" id="tableListthreeTmpl">
            <tr class='trRoom'><td colspan='11' class='tdRoom' id='tdRoom'>
                <div class="tableContent">
                    <!-- <p>房间信息</p> -->
                    <div class="main-bottom-btns-two">
                        <form class="layui-form" action="">
                            <div class="addaddCrport" id="addaddCrport" name="addaddCrport">新增车位</div>
                        </form>
                    </div>
                </div>
                <table class="layui-table" lay-even lay-skin="nob">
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
            </td></tr>
            </script>

        </div>

        <!-- 新增房间 -->
        <script type="text/x-jquery-tmpl" class="addRoomHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">

                <div class="contentTop-one2">
                    <div class="layui-form-item">
                        <input type="radio" name="type" value="住宅" title="生成单个" checked>
                    </div>
                    <div class="layui-form-item">
                        <input type="radio" name="type" value="住宅" title="批量生成房间">
                    </div>
                </div>

                <div class="contentTop-two">
                    <div class="inputBox">
                        <div class="inputBox-one2">
                            <div class="layui-inline inputWidth">
                                <p>房间号</p>
                                <span>（必填）</span>
                                <input type="text" name="roomCode" id="roomCode" placeholder="" class="layui-input inputWidth" />
                            </div>
                            <div class="layui-inline inputWidth">
                                <p>楼层</p>
                                <span>（必填）</span>
                                <input type="text" placeholder="" class="layui-input inputWidth" />
                            </div>
                            <div class="layui-inline inputWidth">
                                <p>楼层</p>
                                <input type="text" placeholder="" class="layui-input inputWidth" />
                            </div>
                        </div>
                        <div class="inputBox-two">
                            <div class="layui-inline inputWidth">
                                <p>建筑面积</p>
                                <input type="text" placeholder="" class="layui-input inputWidth" />
                            </div>
                            <div class="layui-inline inputWidth">
                                <p>实用面积</p>
                                <input type="text" placeholder="" class="layui-input inputWidth" />
                            </div>
                            <div class="layui-inline inputWidth">
                                <p>房号产证名</p>
                                <input type="text" placeholder="" class="layui-input inputWidth" />
                            </div>
                        </div>
                        <div class="inputBox-three">
                            <div class="layui-inline" id="RoomStyle">
                                <p>房型</p>
                                <input type="text" placeholder="" class="layui-input" id="roomInputStyle"/><span>室</span>
                                <input type="text" placeholder="" class="layui-input" id="roomInputStyle"/><span>厅</span>
                                <input type="text" placeholder="" class="layui-input" id="roomInputStyle"/><span>卫</span>
                                <input type="text" placeholder="" class="layui-input" id="roomInputStyle"/><span>阳台</span>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="contentTop-three2">
                    <div class="CheckBox2">
                        <div class="CheckBox-one">
                            <input id="cbxRoom1" name="cbxRoom1" type="checkbox" name="" title="锁定" lay-skin="primary" >
                        </div>

                        <div class="CheckBox-two">
                            <input id="cbxRoom2" name="cbxRoom2" type="checkbox" name="" title="一手房源" lay-skin="primary" >
                        </div>

                        <div class="CheckBox-three">
                            <input id="cbxRoom3" name="cbxRoom3" type="checkbox" name="" title="特殊符号" lay-skin="primary" >
                        </div>

                        <div class="CheckBox-four">
                            <input id="cbxRoom4" name="cbxRoom4" type="checkbox" name="" title="是否双拼" lay-skin="primary" >
                        </div>
                    </div>
                </div>

                <div class="roomBtns">
                    <div class="roomCancel">取消</div>
                    <div id="roomSave"  class="roomSave" name="roomSave"  lay-submit lay-filter="roomSave">保存</div>
                </div>
            </form>

        </script>

        <!-- 新增车位 -->
        <script type="text/x-jquery-tmpl" class="addCarportHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="contentTop-one2">
                    <div class="layui-form-item">
                        <input type="radio" name="radioCarport" value="住宅" title="生成单个" checked>
                    </div>
                    <div class="layui-form-item">
                        <input type="radio" name="radioCarport" value="住宅" title="批量生成车位">
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-one2">
                        <div class="layui-inline inputWidth">
                            <p>起始车位号</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline inputWidth">
                            <p>结束车位号</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline inputWidth">
                            <p>楼层</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>
                </div>
                <div class="TwoBtn2">
                    <div class="carportCancel">取消</div>
                    <div id="carportSave"  class="carportSave" name="carportSave"  lay-submit lay-filter="carportSave" >保存</div>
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
                    <div name="saveAddBuildingHtml" id="saveAddBuildingHtml" lay-submit lay-filter="saveAddBuildingHtml">保存</div>
                </div>
            </form>


        </script>
        <script type="text/x-jquery-tmpl" id="addBuildingHtmlContentTopTmpl">
                <div class="contentTop">
                    <div class="contentTop-one">
                        <div class="layui-form-item">
                            <label class="layui-form-label borderNone">物业用途</label>
                            <input type="radio" name="propertyUsage[{{= id}}]" value="住宅" title="住宅">
                            <input type="radio" name="propertyUsage[{{= id}}]" value="写字楼" title="写字楼">
                            <input type="radio" name="propertyUsage[{{= id}}]" value="商铺" title="商铺">
                            <input type="radio" name="propertyUsage[{{= id}}]" value="车位" title="车位">
                        </div>

                        <div class="jianhao">
                            <p>一</p>
                        </div>
                    </div>

                    <div class="contentTop-two">
                        <div class="layui-inline">
                            <p>栋座名称</p>
                            <input type="text"  name="buildingName[{{= id}}]"   placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>栋座产证名</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>起始层</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>总层数</p>
                            <input type="text" name="floorNum[{{= id}}]"  placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>

                    <div class="contentTop-three">
                        <div class="layui-inline">
                            <p>楼梯类型</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>竣工年代</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>梯户数</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p class="opacity">——————</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>

                    <div class="contentTop-four">
                        <div class="layui-inline">
                            <p>栋座地址</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>
                </div>


        </script>

        <!-- 编辑栋座 -->
        <script type="text/x-jquery-tmpl" class="batchEditHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input type="checkbox" id="cbx1" title="禁增新增" name="cbx1" lay-filter="cbx1" lay-skin="primary" checked/>
                    </div>

                    <div class="CheckBox-two">
                        <input type="checkbox" id="cbx2" title="禁增删除" name="cbx2" lay-filter="cbx2" lay-skin="primary" checked/>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-one">
                        <div class="layui-inline">
                            <p>栋座名称</p>
                            <span>（必填）</span>
                            <input type="text" name="buildingName" id="buildingName" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                        <div class="layui-inline">
                            <p>栋座产证名</p>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline">
                            <p>起始层</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>

                        <div class="layui-inline">
                            <p>总层数</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                    </div>
                    <div class="inputBox-three">
                        <div class="layui-inline">
                            <p>竣工年代</p>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                        <div class="layui-inline">
                            <p>房号规则</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                    </div>
                    <div class="buildingAdress">
                        <p>栋座地址</p>
                        <input type="text" placeholder="" id="inputSize-two" class="layui-input" />
                    </div>
                </div>
                <div class="TwoBtn-three">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div id="editEstateFrameBuildingDetail" name="editEstateFrameBuildingDetail" lay-submit lay-filter="editEstateFrameBuildingDetail">保存</div>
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
                                <input type="checkbox" name="" class="cbxChooseAllBuildingFloor" lay-skin="primary" lay-filter="cbxChooseAllBuildingFloor">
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
                    <div class="cancelAdd">取消</div>
                    <div class="popSave">保存</div>
                </div>
            </form>


        </script>

        <!-- 楼层编辑 -->
        <script type="text/x-jquery-tmpl" class="tableEditHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input type="checkbox" id="cbx1" title="禁止放盘" name="cbx1" lay-filter="cbx1" lay-skin="primary" checked/>
                    </div>

                    <div class="CheckBox-two">
                        <input type="checkbox" id="cbx2" title="只租不售" name="cbx1" lay-filter="cbx1" lay-skin="primary" checked/>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-one">
                        <div class="layui-inline inputWidth">
                            <p>描述</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>物业用途</p>
                            <input type="text" name="propertyUsage" id="propertyUsage" placeholder="住宅" class="layui-input inputWidth" />
                        </div>
                    </div>
                    <div class="inputBox-three">
                        <div class="layui-inline inputWidth">
                            <p>房号规则</p>
                            <input type="text" name="roomNoRule" id="roomNoRule" placeholder="楼层+房间号（1位字母）" class="layui-input inputWidth" />
                        </div>
                    </div>
                </div>
                <div class="TwoBtn">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div  name="editBuildingFloorDetail" id="editBuildingFloorDetail" lay-submit lay-filter="editBuildingFloorDetail">保存</div>
                </div>
            </form>


        </script>

        <!-- 新增楼层 -->
        <script type="text/x-jquery-tmpl"  class="addEstateHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input type="checkbox" id="cbx1" title="禁止放盘" name="cbx1" lay-filter="cbx1" lay-skin="primary"
                               checked/>
                    </div>

                    <div class="CheckBox-two">
                        <input type="checkbox" id="cbx2" title="只租不售" name="cbx1" lay-filter="cbx1" lay-skin="primary"
                               checked/>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>生成楼层</p>
                            <span>（必填）</span>
                            <div class="inputBoxTwo">
                                <input type="text" placeholder="" class="layui-input" id="inputStyle"/>
                                <p class="square">层</p>
                            </div>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>物业用途</p>
                            <span>（必填）</span>
                            <div class="inputBoxTwo">
                                <input type="text" placeholder="住宅" class="layui-input" id="inputStyleTwo"/>
                            </div>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>层高</p>
                            <div class="inputBoxTwo">
                                <input type="text" placeholder="住宅" class="layui-input" id="inputStyle"/>
                                <p class="square">米</p>
                            </div>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>房号规则</p>
                            <span>（必填）</span>
                            <div class="inputBoxTwo">
                                <input type="text" name="roomNoRule" id="roomNoRule" placeholder="楼层+房间号（1位字母）"
                                       class="layui-input"/>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="TwoBtn">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div name="addBuildingFloorDetail" id="addBuildingFloorDetail" lay-submit
                         lay-filter="addBuildingFloorDetail">保存
                    </div>
                </div>
            </form>
        </script>


        <!-- 批量编辑楼层 -->
        <script type="text/x-jquery-tmpl" class="batchEditTwoHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input type="checkbox" id="cbx1" title="禁止放盘" name="cbx1" lay-filter="cbx1" lay-skin="primary" checked/>
                    </div>

                    <div class="CheckBox-two">
                        <input type="checkbox" id="cbx2" title="只租不售" name="cbx1" lay-filter="cbx1" lay-skin="primary" checked/>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-one">
                        <div class="layui-form-item">
                        <p>用电类型</p>

                            <select name="electricityType" id="electricityType" class="electricityType"  lay-verify="" lay-filter="electricityType">
                                <option value="0">请选择</option>
                            </select>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>物业用途</p>
                            <input type="text" name="propertyUsage" id="propertyUsage" placeholder="住宅" class="layui-input inputWidth"/>
                        </div>
                    </div>
                    <div class="inputBox-three">
                        <div class="layui-inline inputWidth">
                            <p>房号规则</p>
                            <input type="text" name="roomNoRule" id="roomNoRule" placeholder="楼层+房间号（1位字母）" class="layui-input inputWidth"/>
                        </div>
                    </div>
                </div>
                <div class="TwoBtn">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div name="batchEditBuildingFloorDetail" id="batchEditBuildingFloorDetail" lay-submit lay-filter="batchEditBuildingFloorDetail" >保存</div>
                </div>
            </form>

        </script>


    </div>
</div>
</div>


</body>
<script type="text/x-jquery-tmpl" id="tdBuildingFloorInfoTmpl" length="8">
                            <tr>
                                <td>
                                    <input type="checkbox" name="cbxChooseBuildingFloor" lay-skin="primary" floorID="{{= floorID}}" class="cbxChooseBuildingFloor" " lay-filter="cbxChooseBuildingFloor">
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
                                    <div floorID="{{= floorID}}" class="tableEdit1">编辑</div>
                                    <div floorID="{{= floorID}}" id="delBuildingFloor">删除</div>
                                </td>
                            </tr>


</script>

<script type="text/x-jquery-tmpl" id="tdEstateFrameBuildingInfoTmpl" length="11">
                    <tr buildingid="{{= buildingID}}">
                        <td>
                                    <input type="checkbox" name="cbxChooseEstateFrameBuilding" lay-skin="primary" buildingid="{{= buildingID}}" class="cbxChooseEstateFrameBuilding" " lay-filter="cbxChooseEstateFrameBuilding">
                                    <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                                        <i class="layui-icon layui-icon-ok"></i>
                                    </div>

                        </td>
                        <td class="editFloor" buildingid="{{= buildingID}}">{{= buildingName}}</td>
                        <td>{{= propertyUsage}}</td>
                        <td>{{= startFloor}}</td>
                        <td class="sumFloor" buildingid="{{= buildingID}}">{{= totalFloors}}</td>
                        <td>{{= elevatorNumber}}/{{= elevatorRoomNumber}}</td>
                        <td>{{= completeYear}}</td>
                        <td>{{= stairTypeName}}</td>
                        <td>{{= denyAdd}}</td>
                        <td>{{= denyDelete}}</td>
                        <td>{{= roomNumber}}<a buildingid="{{= buildingID}}" propertyUsage="{{= propertyUsage}}" href="javascript:void(0);" id="tdRoomNum" ><img src="/static/img/展开箭头.png"></a></td>
                    </tr>


</script>

<script type="text/x-jquery-tmpl" id="tdtableListtwoTmplTmpl" length="8">
                    <tr>
                        <td><input type="checkbox" roomCode="{{= roomCode}}" name="" class="cbxChooseRoom" lay-skin="primary" lay-filter="cbxChooseRoom"></td>
                        <td>{{= roomCode}}</td>
                        <td>{{= floor}}</td>
                        <td>{{= buildingArea}}</td>
                        <td>{{= houseRightName}}</td>
                        <td>{{= houseType}}</td>
                        <td>{{= isLock}}</td>
                        <td class="nowarp">
                             <div roomCode="{{= roomCode}}" class="tableEdit" id="roomEdit">编辑</div>
                            <div roomCode="{{= roomCode}}" id="roomDelete">删除</div>
                        </td>
                    </tr>

</script>

<script type="text/x-jquery-tmpl" id="tdtableListthreeTmplTmpl" length="8">
                    <tr>
                        <td><input type="checkbox" carportCode="{{= carportCode}}" name="" class="cbxChooseCarport" lay-skin="primary" lay-filter="cbxChooseCarport"></td>
                        <td>{{= carportCode}}</td>
                        <td>{{= floor}}</td>
                        <td>{{= buildingArea}}</td>
                        <td>{{= houseRightName}}</td>
                        <td>{{= houseType}}</td>
                        <td>{{= isLock}}</td>
                        <td class="nowarp">
                            <div carportCode="{{= carportCode}}" class="tableEdit" id="carportEdit">编辑</div>
                            <div carportCode="{{= carportCode}}" id="carportDelete">删除</div>
                        </td>
                    </tr>

</script>
</html>