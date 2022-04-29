<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../../../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/building/room/managelist.css"/>
    <script type="text/javascript" src="/static/js/estateframe/building/room/managelist.js"></script>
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
            <p>框架列表</p>
        </div>
        <div class="main-top">
            <p class="main-top-one"><span id="districtName"></span> - <span id="zoneName"></span> - <span id="estateName"></span> - <span id="buildingName">15号楼2门</span></p>
            <p class="main-top-two" id="roomCount"></p>
        </div>

        <!-- 内容框卡片部分 -->
        <div class="main-middle">
            <div class="main-bottom-btns">

                <form class="layui-form" action="">
                    <div class="main-bottom-btns-add">批量编辑</div>
                </form>
                <form class="layui-form" action="">
                    <div class="layoutPic">关联户型图</div>
                </form>


                <div class="layoutImgCancel" id="layoutImgCancel">取消户型图</div>
            </div>

            <div class="tableList layui-form">
                <table class="layui-table" lay-even lay-skin="nob">
                    <colgroup>
                        <col width="10">
                        <col width="130">
                        <col>
                    </colgroup>
                    <thead id="theadRoomList">

                    </thead>
                    <tbody id="tbodyRoomList">

                    </tbody>
                </table>
            </div>
        </div>


        <!-- 户型图关联 -->
        <script type="text/x-jquery-tmpl" class="layoutPicHtml" >
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="selectBox">
                    <div class="layui-form-item">
                        <label class="layui-form-label borderNone">户型类别</label>
                        <div class="layui-input-block">
                            <select name="selectHousemodeltype" id="selectHousemodeltype" lay-verify="required" lay-filter="selectHousemodeltype">
                            </select>
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label borderNone">房型</label>
                        <div class="layui-input-block">
                            <select name="selectRoomType" id="selectRoomType" lay-verify="required"  lay-filter="selectRoomType">
                            </select>
                        </div>
                    </div>
                    <div class="selectBoxBtns">
                        <div id="selectSearch">查询</div>
                        <div id="selectUpload">上传户型图</div>
                    </div>
                </div>

                <div class="layoutSelectImg">
                    <div class="layoutImg-top" id="layoutImg-top">
                    </div>


                    <div style="clear: both"></div>
                    <div class="layoutBtns">
                        <div class="layoutPicCancel">取消</div>
                        <div class="layoutPicSave" id="layoutPicSave" name="layoutPicSave"   lay-submit lay-filter="layoutPicSave">保存</div>
                    </div>

                </div>
            </form>
        </script>

        <!-- 批量编辑 -->
        <script type="text/x-jquery-tmpl" class="batchEditHtml" >
            <form action="" class="layui-form layui-form-pane" style="width: 96%; margin: auto; margin-top: 30px;" screen-scroll-box="">
                <table border="0" cellspacing="0" cellpadding="0" class="tb_addSchool">
                    <tr>
                        <td>

                            <div class="layui-form-item">
                                <label class="layui-form-label">建筑面积</label>
                                <div class="layui-input-block">
                                    <input type="text" id="buildingArea" name="buildingArea" maxlength="10" value="" lay-verify="float_num" placeholder="请输入面积(m²)..." autocomplete="off" class="layui-input">
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label">实用面积</label>
                                <div class="layui-input-block">
                                    <input type="text" id="actualArea" name="actualArea" maxlength="10" value="" lay-verify="float_num" placeholder="请输入面积(m²)..." autocomplete="off" class="layui-input">
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>

                    </tr>
                </table>
                <div style="text-align:center; margin:30px auto;">
                    <div class="layui-btn  btnClose" style="background-color: #E5E5E5; color: black;">取 消 </div>
                    <button class="layui-btn layui-btn-danger " lay-submit_ext=""  lay-submit name="batchedit" id="batchedit" lay-filter="batchedit" style="background-color: #BC0000;">提 交 </button>
                </div>
            </form>
        </script>
    </div>
</div>
</div>

<script id="tmplImage" type="text/x-jquery-tmpl">

                        <div class="layoutCard-one" id=1 id="layoutCard-one">
                            <div class="layoutCardImg">
                                <img src="{{= imageUrl}}">
                                <p class="layoutFont">房型：{{= roomNumber}}</p>
                            </div>
                        </div>

</script>


<script id="tmpl1" type="text/x-jquery-tmpl">
    <tr>
        <td><input type="checkbox" lay-skin="primary" name="rowCheckRoom" lay-filter="rowCheckRoom"/></td>
    　　 <td>{{= floor}}</td>
    　　 {{tmpl($data) '#tmpl2'}}
    </tr>
</script>
<script id="tmpl2" type="type/x-jquery-tmpl">

    {{each(i,room) rooms}} <td><input column="{{= room.column}}" roomCode="{{= room.roomCode}}" class="cellCheckRoom" name="cellCheckRoom" type="checkbox" lay-skin="primary" lay-filter="cellCheckRoom"/>{{= room.roomCode}} {{= room.area}}</td>  {{/each}}
</script>


<script id="tmpl3" type="text/x-jquery-tmpl">
    <tr>
        <th><input type="checkbox" lay-skin="primary" name="allCheckRoom" lay-filter="allCheckRoom"/></th>
        <th>楼层</th>
    　　 {{tmpl($data) '#tmpl4'}}
    </tr>
</script>
<script id="tmpl4" type="type/x-jquery-tmpl">

    {{each(i,room) rooms}} <th><input column="{{= room.column}}" roomCode="{{= room.roomCode}}" type="checkbox" lay-skin="primary" name="columnCheckRoom" lay-filter="columnCheckRoom"/></th>  {{/each}}
</script>
</body>
</html>