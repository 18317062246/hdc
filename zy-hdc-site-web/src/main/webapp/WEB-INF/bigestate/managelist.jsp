<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/bigestate/managelist.css" />
    <script type="text/javascript" src="/static/js/bigestate/managelist.js"></script>

</head>
<body>
<div id="bigEstate">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="layui-form">


                    <div class="font-one">大盘管理</div>

                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline selects-div-middle" >
                            <select  placeholder="城市"  name="selectCity" id="selectCity" lay-verify="" lay-filter="selectCity">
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
                            <select class="selects" name="selectSearchStr" id="selectSearchStr" lay-verify="" lay-filter="selectSearchStr">
                                <option value="estateName">大盘名称</option>
                                <option value="certName">楼盘产证名</option>
                                <option value="detailAddress">楼盘地址</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div">
                            <input style="display: none" type="text" placeholder="大盘名称" id="communityName" class="layui-input input-height" />
                            <div id="communityNameDiv" >
                                <select  lay-ignore class="communityNameSelect" id="communityNameSelect" name="communityNameSelect" >
                                    <option></option>
                                </select>
                            </div>

                        </div>

                        <div class="layui-inline" >
                            <!-- 2个按钮 -->
                            <div class="btns">
                                <input type="button" class="search-middle" id="btnSearch"  value="搜索"/>
                                <input type="button" class="reset" id="btnReset"  value="重置"/>
                            </div>
                        </div>
                    </div>

                    <!-- 下方表格 -->
                    <div class="main-bottom">
                        <div class="main-bottom-btns">
                            <a class="hdcestate-bigmanageradd" href="/hdc/bigestate/manage/edit" target="view_window"><div class="search-middle">新增</div> </a>
                            <%--<div id="main-bottom-btns-export" class="search-middle">导出</div>--%>
                            <div id="main-bottom-btns-del" class="search-middle hdcestate-bigmanagerdelete">删除</div>
                        </div>
                        <div class="bigestateTableDiv">

                        <table class="layui-table bigestateTable" lay-even lay-skin="nob">
                            <colgroup>
                                <col width="10">
                            </colgroup>
                            <thead>
                            <tr>
                                <th class="checkFirst"><input type="checkbox" name="" class="cbxChooseAll" lay-skin="primary" lay-filter="cbxChooseAll"></th>
                                <th>大盘名称</th>
                                <th>城市</th>
                                <th>行政区</th>
                                <th>板块</th>
                                <th>住宅战区</th>
                                <th>住宅片区</th>
                                <th>工商铺战区</th>
                                <th>工商铺片区</th>
                                <th>写字楼战区</th>
                                <th>写字楼片区</th>
                                <th>大盘地址</th>
                                <th>楼盘数</th>
                                <th>栋座数</th>
                                <th>房间数</th>
                                <th>登记时间</th>
                                <th>更新时间</th>
                                <th>更新人</th>
<%--                                <th>操作</th>--%>
                            </tr>
                            </thead>
                            <tbody id="tdCommunityInfo">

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
        el: '#bigEstate',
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

<script type="text/x-jquery-tmpl" id="tdCommunityInfoTmpl" length="18">

                <tr>
                    <td class="checkFirst">
                        <input type="checkbox" name="cbxChoose" lay-skin="primary" estateid="{{= estateID}}" class="cbxChoose" " lay-filter="cbxChoose">
                        <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                            <i class="layui-icon layui-icon-ok"></i>
                        </div>
                    </td>
                    <td><a target="_blank" class='edit hdcestate-bigmanageredit' href="edit?estateID={{= estateID}}">{{= estateName}}</a></td>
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
                    <td><a class='edit navhdcestateframe' target="_blank" href="/hdc/estateframe/manage/list?estateID={{= estateID}}">{{= estateNum}}</a></td>
                    <td>{{= buildingNum}}</td>
                    <td>{{= houseNum}}</td>
                    <td>{{= createTime}}</td>
                    <td>{{= updateTime}}</td>
                    <td>{{= updateUserName}}</td>
<%--                    <td  class="nowarp">
                        <div><a target="_blank" class='edit' href="edit?estateID={{= estateID}}">编辑</a></div>
                    </td>--%>
                </tr>
    </script>

</html>