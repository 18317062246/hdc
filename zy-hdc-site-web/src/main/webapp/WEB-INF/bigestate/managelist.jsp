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
        <el-header style="height: 30px;background-color: #FFFFFF">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="layui-body layui-form" style="left: 0px">


                    <div class="font-one">大盘管理</div>

                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline selects-div" >
                            <select class="" placeholder="城市"  name="selectCity" id="selectCity" lay-verify="" lay-filter="selectCity">
                                <option value="-1">城市</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div" >
                            <select class="selects" name="selectDistrict" id="selectDistrict" lay-verify="" lay-filter="selectDistrict">
                                <option value="-1">行政区</option>
                            </select>
                        </div>
<%--                        <div class="layui-inline selects-div" >
                            <select class="selects" name="selectRegionSectionChange" id="selectRegionSectionChange" lay-verify="" lay-filter="selectRegionSectionChange">
                                <option value="region">地理片区</option>
                                <option value="section">板块</option>
                            </select>
                        </div>--%>
                        <div class="layui-inline selects-div" >
                            <select class="selects" name="selectRegionSection" id="selectRegionSection" lay-verify="" lay-filter="selectRegionSection">
                                <option value="-1">板块</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div" >
                            <select class="selects" name="selectWebDistrictID" id="selectWebDistrictID" lay-verify="" lay-filter="selectWebDistrictID">
                                <option value="-1">官网城区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div" >
                            <select class="selects" name="selectBusinessZone" id="selectBusinessZone" lay-verify="" lay-filter="selectBusinessZone">
                                <option value="-1">地理片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div">
                            <input type="text" placeholder="大盘名称" id="communityName" class="layui-input input-height" />
                        </div>

                        <div class="layui-inline" >
                            <!-- 2个按钮 -->
                            <div class="btns">
                                <input type="button" class="search" id="btnSearch"  value="搜索"/>
                                <input type="button" class="reset" id="btnReset"  value="重置"/>
                            </div>
                        </div>
                    </div>

                    <!-- 下方表格 -->
                    <div class="main-bottom">
                        <div class="main-bottom-btns">
                            <a href="/bigestate/manage/edit" target="view_window"><div class="search">新增</div> </a>
                            <div id="main-bottom-btns-export" class="search">导出</div>
                            <div id="main-bottom-btns-del" class="search">删除</div>
                        </div>
                        <table class="layui-table" lay-even lay-skin="nob">
                            <colgroup>
                                <col width="150">
                                <col width="200">
                                <col>
                            </colgroup>
                            <thead>
                            <tr>
                                <th class="checkTh"><input type="checkbox" name="" class="cbxChooseAll" lay-skin="primary" lay-filter="cbxChooseAll"></th>
                                <th>大盘名称</th>
                                <th>城区</th>
                                <th>地理片区</th>
                                <th>大盘地址</th>
                                <th>楼盘数</th>
                                <th>栋座数</th>
                                <th>房间数</th>
                                <th>登记时间</th>
                                <th>更新时间</th>
                                <th>维护人</th>
<%--                                <th>操作</th>--%>
                            </tr>
                            </thead>
                            <tbody id="tdCommunityInfo">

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
        el: '#bigEstate',
        data() {
            return {
                pickedIndex: 0,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '小区图管理', '户型图管理', '操作日志', '回收站'],
            }
        },

        mounted() {

        },
        methods: {
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
            },

            jumpUrl(index) {
                // 跳转
                switch (index) {
                    case 0:
                        window.location.href = '/bigestate/manage/list'
                        break;
                    case 1:
                        window.location.href = '/estateManage/index'
                        break;
                    case 2:
                        window.location.href = '/estateframe/manage/list'
                        break;
                    case 3:
                        window.location.href = '/dictionaryManage/index'
                        break;
                    case 4:
                        window.location.href = ''
                        break
                    case 5:
                        window.location.href = ''
                        break
                    case 6:
                        window.location.href = ''
                        break;
                    case 7:
                        window.location.href = '/OpearteLog/index'
                        break;
                    case 8:
                        window.location.href = '/recycleBin/estate-recycle-bin'
                        break;
                }
            },
        },
    })
</script>

<script type="text/x-jquery-tmpl" id="tdCommunityInfoTmpl" length="9">

                <tr>
                    <td>
                        <input type="checkbox" name="cbxChoose" lay-skin="primary" estateid="{{= estateID}}" class="cbxChoose" " lay-filter="cbxChoose">
                        <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                            <i class="layui-icon layui-icon-ok"></i>
                        </div>
                    </td>
                    <td><a target="_blank" class='edit' href="edit?estateID={{= estateID}}">{{= estateName}}</a></td>
                    <td>{{= districtName}}</td>
                    <td>{{= businessZoneName}}</td>
                    <td>{{= detailAddress}}</td>
                    <td><a class='edit' href="/estateframe/manage/list?estateID={{= estateID}}">{{= estateNum}}</a></td>
                    <td>{{= buildingNum}}</td>
                    <td>{{= houseNum}}</td>
                    <td>{{= createTime}}</td>
                    <td>{{= updateTime}}</td>
                    <th>{{= updateUserName}}</th>
<%--                    <td  class="nowarp">
                        <div><a target="_blank" class='edit' href="edit?estateID={{= estateID}}">编辑</a></div>
                    </td>--%>
                </tr>
    </script>

</html>