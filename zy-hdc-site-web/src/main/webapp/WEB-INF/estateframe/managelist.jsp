<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/managelist.css" />
    <script type="text/javascript" src="/static/js/estateframe/managelist.js"></script>

</head>
<body>
<%--<jsp:include page="../include/topNew.jsp"/>--%>
<div id="estateFrame">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="layui-body layui-form" style="left: 0px">


                    <div class="font-one">楼盘框架</div>
                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline selects-div-middle">
                            <select class="selects"  name="selectCity" id="selectCity"  lay-verify="" lay-filter="selectCity">
                                <option value="">城市</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select class="selects" name="selectDistrict" id="selectDistrict" lay-verify="" lay-filter="selectDistrict">
                                <option value="">官网行政区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select class="selects" name="selectGscope" id="selectGscope" lay-verify="" lay-filter="selectGscope">
                                <option value="">板块</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select class="selects" name="selectWebDistrict" id="selectWebDistrict" lay-verify="" lay-filter="selectWebDistrict">
                                <option value="">行政区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select class="selects" name="selectZone" id="selectZone" lay-verify="" lay-filter="selectZone">
                                <option value="">地理片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle"  >
                            <select class="selects" name="selectLock" id="selectLock" lay-verify="" lay-filter="selectLock">
                                <option value="-1">锁定</option>
                                <option value="true">是</option>
                                <option value="false">否</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select class="selects" name="selectPropertyUsage" id="selectPropertyUsage" lay-verify="" lay-filter="selectPropertyUsage">
                                <option value="">物业类型</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div">
                            <input type="text"  placeholder="楼盘名称"  placeholder="" id="communityName" class="layui-input input-height" />
                        </div>

                        <!-- 2个按钮 -->
                        <div class="layui-inline">
                            <input type="button" class="search-middle" id="btnSearch"  value="搜索"/>
                            <input type="button" class="reset" id="btnReset"  value="重置"/>
                        </div>
                    </div>

                    <!-- 下方表格 -->
                    <div class="main-bottom">
                        <div class="main-bottom-btns">
<%--                            <div id="import" class="search-middle">导入</div>
                            <div id="export" class="search-middle">导出</div>--%>
                            <%--                <a href="/estateframe/manage/edit"  target="_blank"><div  class="search-long">新增一手框架</div></a>--%>
                            <div id="addBtn" class="search-long">新增二手框架</div>
                        </div>
                        <table class="layui-table" lay-even="" lay-skin="nob">
                            <thead>
                            <tr>
                                <th>楼盘名称</th>
                                <th>城市</th>
                                <th>官网行政区</th>
                                <th>板块</th>
                                <th>行政区</th>
                                <th>地理片区</th>
                                <th>地址</th>
                                <th>类型</th>
                                <th>栋座数</th>
                                <th>房间数</th>
                                <th>锁定</th>
                                <th>楼盘图/户型图</th>
                                <th>竣工年代</th>
                                <th>新增时间</th>
                                <th>操作</th>
                            </tr>
                            </thead>
                            <tbody id="tdEstateFrameInfo">
                            </tbody>
                        </table>
                    </div>
                    <!-- 分页 -->
                    <div class="laypage">
                        <div id="page">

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
        el: '#estateFrame',
        data() {
            return {
                pickedIndex: 2,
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
                        window.location.href = ''
                        break
                    case 6:
                        //小区图管理
                        window.location.href = ''
                        break;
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

<script type="text/x-jquery-tmpl" id="tdEstateFrameInfoTmpl" length="15">
            <tr>
                <td><a target="_blank" class="edit" href="edit?estateID={{= estateID}}">{{= estateName}}</a></td>
                <td>{{= cityName}}</td>
                <td>{{= districtName}}</td>
                <td>{{= gscopeName}}</td>
                <td>{{= businessDistrictName}}</td>
                <td>{{= businessZoneName}}</td>
                <td>{{= detailAddress}}</td>
                <td>{{= type}}</td>
                <td><a  class='edit' target=”_blank” href="/hdc/estateframe/building/manage/list?estateID={{= estateID}}">{{= buildingNum}}</a></td>
                <td>{{= roomNum}}</td>
                <td>{{= isLock}}</td>
                <td>{{= houseTypeImgNum}}/{{= imgNum}}</td>
                <td>{{= completeYear}}</td>
                <td>{{= createTime}}</td>
                <td  class="nowarp">
<%--                    <div><a target="_blank" class="edit" href="edit?estateID={{= estateID}}">编辑</a></div>--%>
                    <div><a target="_blank" class="edit" estateID="{{= estateID}}" businessDistrictID="{{= businessDistrictID}}" districtID="{{= districtID}}" onclick="transfer(this)">转移区域</a></div>
                    <div onclick="del(this)" estateID="{{= estateID}}" class="edit">删除</div>
                </td>
            </tr>
</script>

<!-- 转移区域 -->
<script type="text/x-jquery-tmpl" class="transferHtml">
                            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: 35px auto;">
                                <div style="width: 445px;margin: 0 auto">
                                    <div style="margin-top: 5px">选中的楼盘转移到</div>
                                    <div style="display: flex;margin-top: 5px">
                                        <div class="layui-inline selects-div-large" style="margin-right: 5px" >
                                            <select class="selects" name="selectSingleGscope" id="selectSingleGscope" lay-verify="required" lay-filter="selectSingleGscope">
                                                <option value="">板块</option>
                                            </select>
                                        </div>
                                        <div class="layui-inline selects-div-large" >
                                            <select class="selects" name="selectSingleZone" id="selectSingleZone" lay-verify="required" lay-filter="selectSingleZone">
                                                <option value="">地理片区</option>
                                            </select>
                                        </div>
                                    </div>
                                    <div style="margin-top: 5px;color: #EE6B6B;">
                                        注意：只能够在所属的当前行政区下变更
                                    </div>
                                </div>
                                <div  style="display: flex;margin: 20px auto; width: 192px;">
                                    <div id="closeBtn" class="closeBtnLarge">取消</div>
                                    <div id="saveBtn"  class="saveBtnLarge" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>
</html>