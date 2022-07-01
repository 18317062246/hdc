<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../../../include/headNew.jsp"/>
    <jsp:include page="../../../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/building/room/managelist.css"/>
    <script type="text/javascript" src="/static/js/estateframe/building/room/managelist.js"></script>

</head>
<body>
<div id="room">
    <el-container>
        <jsp:include page="../../../include/header.jsp"/>
        <el-container>
            <jsp:include page="../../../include/aside.jsp"/>
            <el-container>
                <div class="layui-body" style="left: 0px">

                        <div class="BuildingP">
                            <p>框架列表</p>
                        </div>
                        <div class="main-top-single">
                            <p class="main-top-one"><span id="districtName"></span> - <span id="zoneName"></span> - <span id="estateName"></span> - <span id="buildingName"></span></p>
                            <p class="main-top-two" >共<span id="roomCount"></span>间房间</p>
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



                    </div>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>
<script>
    new Vue({
        el: '#room',
        data() {
            return {
                pickedIndex: 0,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '操作日志', '回收站'],
            }
        },

        mounted() {

        },
        methods: {
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
            },
            userLogout(){
                let datas = {
                }
                const url = '/User/logout';
                axios.post(url, datas).then(
                    response => {
                        location.href = "/login";
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            jumpUrl(index) {
                // 跳转
                switch (index) {
                    case 0:
                        window.location.href = '/hdc/bigestate/manage/list'
                        break;
                    case 1:
                        window.location.href = '/hdc/estatemanage/index'
                        break;
                    case 2:
                        window.location.href = '/hdc/estateframe/manage/list'
                        break;
                    case 3:
                        window.location.href = '/hdc/dictionarymanage/index'
                        break;
                    case 4:
                        window.location.href = '/hdc/school/index'
                        break

                    case 5:
                        window.location.href = '/hdc/opeartelog/index'
                        break;
                    case 6:
                        window.location.href = '/hdc/recyclebin/index'
                        break;
                }
            },
        },
    })
</script>

<%--展示户型图--%>
<script type="text/x-jquery-tmpl" class="layoutPicViewHtml">
    <img id="imgPicView" src="">
</script>

<%--上传户型图--%>
<script type="text/x-jquery-tmpl" class="layoutPicUploadHtml">
    <form class="layui-form layui-form-pane" action="" style="width: 100%;margin:35px auto;width: 431px;">
        <div >
            <div id="layoutPicUploadBuildingName"></div>
            <div id="uploadPic" >上传图片</div>
        </div>
        <div class="divPic">
            <img class="layui-upload-img" id="imgPic"/>
        </div>
        <div class="layoutPicUploadDiv3">
            <input id="roomNumber" name="roomNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">室</p>
            <input id="hallNumber" name="hallNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">厅</p>
            <input id="toiletNumber" name="toiletNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">卫</p>
            <input id="balconyNumber" name="balconyNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">阳台</p>
        </div>
        <input id="houseTypeName" name="houseTypeName" type="text" placeholder="户型名称" class="layui-input inputWidthLarge"/>
        <input id="shareArea" name="shareArea" type="text" placeholder="分摊面积" class="layui-input inputWidthLarge"/>
        <input id="buildingArea" name="buildingArea" type="text" placeholder="建筑面积" class="layui-input inputWidthLarge"/>
        <input id="actualArea" name="actualArea" type="text" placeholder="实用面积" class="layui-input inputWidthLarge"/>
        <div style="text-align:center; margin:30px auto;display: flex;width: 208px;">
             <div  id="btnlayoutPicUploadClose" name="btnlayoutPicUploadClose" class="btnlayoutPicUploadClose" >取 消 </div>
             <div class="btnlayoutPicUploadEdit" lay-submit_ext=""  lay-submit name="btnlayoutPicUploadEdit" id="btnlayoutPicUploadEdit" lay-filter="btnlayoutPicUploadEdit" >提 交 </div>
        </div>
    </form>

</script>

<!-- 户型图关联 -->
<script type="text/x-jquery-tmpl" class="layoutPicHtml" >
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="selectBox">
                    <div class="layui-form-item">
                        <label class="layui-form-label borderNone">户型类别</label>
                        <div class="layui-input-block" style="left:-26px">
                            <select name="selectHousemodeltype" id="selectHousemodeltype" lay-verify="required" lay-filter="selectHousemodeltype">
                            </select>
                        </div>
                    </div>
                    <div class="layui-form-item" style="margin-left: -49px;">
                        <label class="layui-form-label borderNone">房型</label>
                        <div class="layui-input-block" style="left:-37px">
                            <select name="selectRoomType" id="selectRoomType" lay-verify="required"  lay-filter="selectRoomType">
                                        <option value="-1">全部</option>
                                        <option value="1">一室</option>
                                        <option value="2">二室</option>
                                        <option value="3">三室</option>
                                        <option value="4">四室</option>
                                        <option value="5">五室</option>
                                        <option value="6">六室</option>
                                        <option value="7">七室</option>
                                        <option value="8">八室</option>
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
                                <label class="layui-form-label" style="display:flex">建筑面积<p class="required-fields">（必填）</p></label>
                                <div class="layui-input-block">
                                    <input type="text" id="buildingArea" name="buildingArea" maxlength="10" value="" lay-verify="number" placeholder="请输入面积(m²)..." autocomplete="off" class="layui-input">
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label" style="display:flex">实用面积<p class="required-fields">（必填）</p></label>
                                <div class="layui-input-block">
                                    <input type="text" id="actualArea" name="actualArea" maxlength="10" value="" lay-verify="number" placeholder="请输入面积(m²)..." autocomplete="off" class="layui-input">
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>

                    </tr>
                </table>
                <div style="text-align:center; margin:30px auto;">
                    <button class="layoutPicCancel  btnClose"  >取 消 </button>
                    <button class="layoutPicSave" lay-submit_ext=""  lay-submit name="batchedit" id="batchedit" lay-filter="batchedit" >提 交 </button>
                </div>
            </form>
        </script>
<script id="tmplImage" type="text/x-jquery-tmpl">

                        <div class="layoutCard-one" style="border:2px solid white" houseTypeImgID="{{= houseTypeImgID}}" id="layoutCard-one">
                            <div class="layoutCardImg">
                                <img  src="{{= imageUrl}}">
                                <p class="layoutFont">房型：{{= roomNumber}}</p>
                            </div>
                            <img path="{{= imageUrl}}" class="imgBig" style="cursor: pointer;width: 25px;height: 25px;background-color: thistle;position: fixed;margin-top: -140px;margin-left: 5px;" src="http://localhost:8081/static/img/look.png"/>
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

    {{each(i,room) rooms}} <td><input column="{{= room.column}}" roomCode="{{= room.roomCode}}" class="cellCheckRoom" name="cellCheckRoom" type="checkbox" lay-skin="primary" lay-filter="cellCheckRoom"/><span class="roomSpan">{{= room.roomNo}}</span><span class="roomSpan">{{= room.buildingArea}}m²</span>{{if room.isHouseTypeImgLinked==true}}<span roomCode="{{= room.roomCode}}" class="edit viewImage ">查看户型图</span>{{/if}} </td>  {{/each}}
</script>


<script id="tmpl3" type="text/x-jquery-tmpl">
    <tr>
        <th><input type="checkbox" lay-skin="primary" name="allCheckRoom" lay-filter="allCheckRoom"/></th>
        <th>楼层</th>
    　　 {{tmpl($data) '#tmpl4'}}
    </tr>
</script>
<script id="tmpl4" type="type/x-jquery-tmpl">

    {{each(i,room) rooms}} <th><input column="{{= room.column}}" roomCode="{{= room.roomCode}}" type="checkbox" lay-skin="primary" name="columnCheckRoom" lay-filter="columnCheckRoom"/><span class="roomSpan">房号</span><span class="roomSpan">面积</span></th>  {{/each}}
</script>
</html>