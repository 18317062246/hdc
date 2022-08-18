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
                <div class="layui-form">


                    <div class="font-one">楼盘框架</div>
                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline selects-div-middle">
                            <select class="selects"  name="selectCity" id="selectCity"  lay-verify="" lay-filter="selectCity">
                                <option value="">城市</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select  name="selectDistrict" id="selectDistrict" lay-verify="" lay-filter="selectDistrict">
                                <option value="">行政区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select  name="selectGscope" id="selectGscope" lay-verify="" lay-filter="selectGscope">
                                <option value="">板块</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectWebDistrict" id="selectWebDistrict" lay-verify="" lay-filter="selectWebDistrict">
                                <option value="">住宅战区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectZone" id="selectZone" lay-verify="" lay-filter="selectZone">
                                <option value="">住宅片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectShopDistrict" id="selectShopDistrict" lay-verify="" lay-filter="selectShopDistrict">
                                <option value="">工商铺战区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectShopZone" id="selectShopZone" lay-verify="" lay-filter="selectShopZone">
                                <option value="">工商铺片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectOfficeDistrict" id="selectOfficeDistrict" lay-verify="" lay-filter="selectOfficeDistrict">
                                <option value="">写字楼战区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectOfficeZone" id="selectOfficeZone" lay-verify="" lay-filter="selectOfficeZone">
                                <option value="">写字楼片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle"  >
                            <select class="selects" name="selectLockType" id="selectLockType" lay-verify="" lay-filter="selectLockType">
                                <option value="estateLock">楼盘锁定</option>
                                <option value="houseTypeImgLock">户型图锁定</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle"  >
                            <select class="selects" name="selectLock" id="selectLock" lay-verify="" lay-filter="selectLock">
                                <option value="">锁定</option>
                                <option value="true">是</option>
                                <option value="false">否</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select class="selects" name="selectPropertyUsage" id="selectPropertyUsage" lay-verify="" lay-filter="selectPropertyUsage">
                                <option value="">物业用途</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large">
                            <select lay-ignore class="communityName" id="communityName" name="communityName" >
                                <option></option>
                            </select>
                            <%--<input type="text"  placeholder="楼盘名称"  placeholder="" id="communityName" class="layui-input input-height" />--%>
                        </div>
                        <div class="layui-inline selects-div-large">
                            <select lay-ignore class="schoolName" id="schoolName" name="schoolName" >
                                <option></option>
                            </select>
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
                            <div id="addBtn" url="/hdc/estateframe/manage/edit" class="search-long">新增二手框架</div>
                        </div>
                        <div class="estateframeTableDiv">
                            <table class="layui-table estateframeTable" lay-even="" lay-skin="nob">
                                <thead>
                                <tr>
                                    <th>楼盘名称</th>
                                    <th>城市</th>
                                    <th>行政区</th>
                                    <th>板块</th>
                                    <th>住宅战区</th>
                                    <th>住宅片区</th>
                                    <th>工商铺战区</th>
                                    <th>工商铺片区</th>
                                    <th>写字楼战区</th>
                                    <th>写字楼片区</th>
                                    <th>地址</th>
                                    <th>物业用途</th>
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

<script type="text/x-jquery-tmpl" id="tdEstateFrameInfoTmpl" length="19">
            <tr>
                <td><a target="_blank" class="edit" href="edit?estateID={{= estateID}}">{{= estateName}}</a></td>
                <td>{{= cityName}}</td>
                    <td>{{= districtName}}</td>
                    <td>{{= gscopeName}}</td>
                    <td>{{= businessDistrictName}}</td>
                    <td>{{= businessZoneName}}</td>

                    <td>{{= shopDistrictName}}</td>
                    <td>{{= shopZoneName}}</td>
                    <td>{{= officeDistrictName}}</td>
                    <td>{{= officeZoneName}}</td>
                <td>{{= detailAddress}}</td>
                <td>{{= propertyUsage}}</td>
                <td><a  class='edit' target=”_blank” href="/hdc/building/manage/list?estateID={{= estateID}}">{{= buildingNum}}</a></td>
                <td>{{= roomNum}}</td>
                <td>{{= isLock}}</td>
                <td>{{= imgNum}}/{{= houseTypeImgNum}}</td>
                <td>{{= completeYear}}</td>
                <td>{{= createTime}}</td>
                <td  class="nowarp">
<%--                    <div><a target="_blank" class="edit" href="edit?estateID={{= estateID}}">编辑</a></div>--%>
                    <div><a target="_blank" class="edit" estateID="{{= estateID}}" gscopeID="{{= gscopeID}}" businessDistrictID="{{= businessDistrictID}}" districtID="{{= districtID}}" onclick="transfer(this)">转移区域</a></div>
                    <div onclick="deleteEstateFrame(this)" estateID="{{= estateID}}" class="edit">删除</div>
                </td>
            </tr>
</script>

<!-- 转移区域 -->
<script type="text/x-jquery-tmpl" class="transferHtml">
                            <form class="layui-form layui-form-pane" action="" class="transferHtmlForm">
                                <div class="transferTop">
                                    <div class="transferTop-div">选中的楼盘转移到</div>
                                    <div class="transferTop-div">
                                        <p class="transferTop-p">请选择</p>
                                        <div class="layui-inline selects-div-slarge"  >
                                            <select class="selects" name="selectSingleGscope" id="selectSingleGscope" lay-verify="required" lay-filter="selectSingleGscope">
                                                <option value="">板块</option>
                                            </select>
                                        </div>
                                    </div>
                                    <div class="transferTop-div required-fields">
                                        注意：只能够在所属的当前行政区下变更
                                    </div>
                                </div>
                                <div  class="transferDown">
                                    <div id="closeBtn" class="closeBtnLarge">取消</div>
                                    <div id="saveBtn"  class="saveBtnLarge" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>
</html>