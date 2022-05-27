<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>回收站</title>
    <jsp:include page="../include/headNew.jsp"/>
<%--    <script type="text/javascript" src="/static/js/Estate/EstateMgrHome.js"></script>--%>
    <style>
    </style>
</head>
<body>
<div id="app">
    <el-container>
        <el-header style="height: 30px;">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container class="el-container">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main class="main">
                    <div>
                        <div class="main-top"><span class="header-search-left">回收站</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="main-head">
                            <el-select size="mini" clearable placeholder="全部行政区" v-model="districtId" @change="initSelect2">
                                <el-option v-for="obj1 in districts"
                                           :value="obj1.districtID"
                                           :label="obj1.districtName"
                                           :key="obj1.districtID">
                                </el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="全部地理片区" v-model="zoneId">
                                <el-option v-for="obj1 in zones"
                                           :value="obj1.zoneID"
                                           :label="obj1.zoneName"
                                           :key="obj1.zoneID">
                                </el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="全部" v-model="marketLevel">
                                <el-option value="2">一手代理楼盘</el-option>
                                <el-option value="3">二手楼盘</el-option>
                            </el-select>
                            房源keyid:
                            <div style="display: inline-block;width: 200px;">
                                <el-input placeholder="请输入房源keyid" v-model="aplusId" size="mini"></el-input>
                            </div>
                            <br>
                            楼盘名：
                            <div style="display: inline-block;width: 200px;">
                                <el-input placeholder="请输入楼盘名称" v-model="estateNameMatch" size="mini"></el-input>
                            </div>
                            栋座单元：
                            <div style="display: inline-block;width: 200px;">
                                <el-input placeholder="请输入栋座单元" v-model="buildingNameMatch" size="mini"></el-input>
                            </div>
                            房号：
                            <div style="display: inline-block;width: 200px;">
                                <el-input placeholder="请输入房间号" v-model="roomNoMatch" size="mini"></el-input>
                            </div>
                            <el-button type="danger" size="mini" @click="searchRecycleBinApi">搜索</el-button>
                            <el-button type="primary" size="mini" @click="resetEstateForm">重置</el-button>
                        </div>
                        <!-- 下方表格 -->
                        <div class="main-middle">
                            <el-table :data="RecycleTableData" stripe style="width: 100%" size="mini"
                                      @selection-change="handleSelectionChange">>
                                <el-table-column
                                        type="selection">
                                </el-table-column>
                                <el-table-column prop="districtName" label="行政区"></el-table-column>
                                <el-table-column prop="zoneName" label="地理片区"></el-table-column>
                                <el-table-column prop="houseID" label="房源编号"></el-table-column>
                                <el-table-column prop="estateName" label="楼盘名称"></el-table-column>
                                <el-table-column prop="buildingName" label="栋座单元"></el-table-column>
                                <el-table-column prop="zoneID" label="房号"></el-table-column>
                                <el-table-column prop="updateTime" label="删除时间"></el-table-column>
                                <el-table-column prop="updateUserName" label="删除人	"></el-table-column>
                                <el-table-column prop="createTime" label="操作">
                                    <template slot-scope="scope">
                                        <el-button @click="handleClick(scope.row)" type="text" size="small">恢复</el-button>
                                        <el-button @click="del(true,scope.row)" type="text" size="small">删除</el-button>
                                    </template>
                                </el-table-column>
                            </el-table>
                        </div>
                    </div>
                </el-main>
                <el-footer style="text-align: center;margin-top: 10px">
                    <!-- 分页 -->
                    <el-pagination
                            @size-change="handleSizeChange"
                            @current-change="handleCurrentChange"
                            :current-page="currentPage"
                            :page-sizes="[20, 30, 40, 50]"
                            :page-size="pageSize"
                            layout="total, sizes, prev, pager, next, jumper"
                            :total="RecycleTotal">
                    </el-pagination>
                </el-footer>
            </el-container>
        </el-container>
    </el-container>
</div>
<el-dialog
        title="提示"
        :visible.sync="dialogVisible"
        width="30%"
        :before-close="handleClose">
    <span>这是一段信息</span>
    <span slot="footer" class="dialog-footer">
    <el-button @click="dialogVisible = false">取 消</el-button>
    <el-button type="primary" @click="dialogVisible = false">确 定</el-button>
  </span>
</el-dialog>
</body>

<script>
    new Vue({
        el: '#app',
        data() {
            return {
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                roomNoMatch:'',
                zoneId:'',
                marketLevel:'',
                estateNameMatch:'',
                districtId:'',
                aplusId:'',
                buildingNameMatch:'',
                districts:[],
                zones:[],


                RecycleTableData:[],
                RecycleTotal:0,

            }
        },
        mounted() {
            this.searchRecycleBinApi()
            this.initSelect1()
            // this.initSelect2()
        },

        methods: {
            // 重置
            resetEstateForm() {
                // this.$refs.loginFormRef.resetFields();
            },
            initSelect1(){
                let datas1 = {"pageIndex": 0,"pageSize":1000};
                // 发ajax请求，用以获取数据
                const url = '/dictionary/district/list';
                axios.post(url, datas1).then(
                    response => {
                        this.districts = response.data.data;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            handleSelectionChange(val) {
                this.multipleSelection = val;
            },
            initSelect2(){
                let datas1 = { "pageIndex": 0,"pageSize":1000,"businessDistrictID":this.districtId};
                // 发ajax请求，用以获取数据
                const url = '/dictionary/businessZone/list';
                axios.post(url, datas1).then(
                    response => {
                        this.zones = response.data.data;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            //请求列表数据接口
            searchRecycleBinApi() {
                let datas = {
                    // aplusId: this.aplusId,
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    // buildingNameMatch:this.buildingNameMatch,
                    // districtId:this.districtId,
                    // estateNameMatch:this.estateNameMatch,
                    // marketLevel:this.marketLevel,
                    // roomNoMatch:this.roomNoMatch,
                    // zoneId:this.zoneId
                }
                if(this.aplusId != null && this.aplusId != ''){
                    datas.aplusId=this.aplusId
                }
                if(this.buildingNameMatch != null && this.buildingNameMatch != ''){
                    datas.buildingNameMatch=this.buildingNameMatch
                }
                if(this.districtId != null && this.districtId != ''){
                    datas.districtId=this.districtId
                }
                if(this.estateNameMatch != null && this.estateNameMatch != ''){
                    datas.estateNameMatch=this.estateNameMatch
                }
                if(this.marketLevel != null && this.marketLevel != ''){
                    datas.marketLevel=this.marketLevel
                }
                if(this.roomNoMatch != null && this.roomNoMatch != ''){
                    datas.roomNoMatch=this.roomNoMatch
                }
                if(this.zoneId != null && this.zoneId != ''){
                    datas.zoneId=this.zoneId
                }






                // 发ajax请求，用以获取数据
                const url = '/recycleBin/searchRecycleBins';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data;
                        this.RecycleTableData = result.result;
                        this.RecycleTotal = result.total;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            // size-change	pageSize 改变时会触发	每页条数size
            handleSizeChange: function (size) {
                this.pageSize = size
                console.log(this.pageSize) // 每页下拉显示数据
                this.searchRecycleBinApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.currentPage = currentPage
                console.log(this.currentPage) // 点击第几页
                this.searchRecycleBinApi();
            },
            handleClick(row) {
                console.log(row);
            },
            del(status,data){

            },
        },
    })
</script>

</html>