<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>回收站</title>
    <jsp:include page="../include/headNew.jsp"/>
</head>
<body>
<div id="app">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container class="el-container">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main class="app-main">
                    <div>
                        <div class="app-main-top"><span class="header-search-left">回收站</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <el-row type="flex">
                                <el-col :span="4">
                                    <el-select size="mini" clearable placeholder="行政区" v-model="districtId" @change="initSelect2">
                                        <el-option v-for="obj1 in districts"
                                                   :value="obj1.districtID"
                                                   :label="obj1.districtName"
                                                   :key="obj1.districtID">
                                        </el-option>
                                    </el-select>
                                </el-col>
                                <el-col :span="4">
                                    <el-select
                                            size="mini"
                                            v-model="zoneId"
                                            filterable
                                            remote
                                            reserve-keyword
                                            placeholder="地理片区"
                                            :remote-method="remoteZoneMethod"
                                            :loading="loading" >
                                        <el-option
                                                v-for="obj in zones"
                                                :key="obj.zoneID"
                                                :label="obj.zoneName"
                                                :value="obj.zoneID">
                                        </el-option>
                                    </el-select>
                                </el-col>
                                <el-col :span="4">
                                    <el-select size="mini" clearable placeholder="楼盘" v-model="marketLevel">
                                        <el-option
                                                v-for="obj in marketLevelList"
                                                :key="obj.value"
                                                :label="obj.label"
                                                :value="obj.value">
                                        </el-option>
                                    </el-select>
                                </el-col>
                                <el-col :span="6">
                                    <div style="display: inline-block;width: 300px;">
                                        <el-input placeholder="请输入房源keyId" v-model="aplusId" size="mini"></el-input>
                                    </div>
                                </el-col>
                            </el-row>

                            <el-row type="flex" style="padding: 10px 0;">
                                <el-col :span="6">
                                    <div style="display: inline-block;width: 300px;">
                                        <el-select
                                                size="mini"
                                                v-model="estateNameMatch"
                                                filterable
                                                remote
                                                reserve-keyword
                                                placeholder="请输入楼盘名称"
                                                :remote-method="remoteEstateMethod"
                                                :loading="loading2" >
                                            <el-option
                                                    v-for="obj in estateList"
                                                    :key="obj.estateName"
                                                    :label="obj.estateName"
                                                    :value="obj.estateName">
                                            </el-option>
                                        </el-select>

<%--                                        <el-input placeholder="请输入楼盘名称" v-model="estateNameMatch" size="mini"></el-input>--%>
                                    </div>
                                </el-col>
                                <el-col :span="6">
                                    <div style="display: inline-block;width: 300px;">
                                        <el-select
                                                size="mini"
                                                v-model="buildingNameMatch"
                                                filterable
                                                remote
                                                reserve-keyword
                                                placeholder="请输入栋座单元"
                                                :remote-method="remoteBudingMethod"
                                                :loading="loading3" >
                                            <el-option
                                                    v-for="obj in buildingList"
                                                    :key="obj.buildingName"
                                                    :label="obj.buildingName"
                                                    :value="obj.buildingName">
                                            </el-option>
                                        </el-select>
<%--                                        <el-input placeholder="请输入栋座单元" v-model="buildingNameMatch" size="mini"></el-input>--%>
                                    </div>
                                </el-col>
                                <el-col :span="6">
                                    <div style="display: inline-block;width: 300px;">
                                        <el-select
                                                size="mini"
                                                v-model="roomNoMatch"
                                                filterable
                                                remote
                                                reserve-keyword
                                                placeholder="请输入房间号"
                                                :remote-method="remoteRoomMethod"
                                                :loading="loading4" >
                                            <el-option
                                                    v-for="obj in rooms"
                                                    :key="obj.roomNo"
                                                    :label="obj.roomNo"
                                                    :value="obj.roomNo">
                                            </el-option>
                                        </el-select>
<%--                                        <el-input placeholder="请输入房间号" v-model="roomNoMatch" size="mini"></el-input>--%>
                                    </div>
                                </el-col>
                                <el-col :span="6">
                                    <el-button type="danger" size="mini" @click="searchBtn">搜索</el-button>
                                    <el-button type="primary" size="mini" @click="resetEstateForm">重置</el-button>
                                </el-col>
                            </el-row>
                        </div>
                        <el-button type="danger" size="mini" @click="batchRestore">恢复房源</el-button>
                        <el-button type="danger" size="mini" @click="batchDelete">删除房源</el-button>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <el-table
                                    :data="RecycleTableData"
                                    stripe
                                    style="width: 100%"
                                    size="mini"
                                    @selection-change="handleSelectionChange"
                                    ref="registTable"
                            >
                                <el-table-column type="selection" width="55" align="center"> </el-table-column>
                                <el-table-column prop="districtName" label="行政区"></el-table-column>
                                <el-table-column prop="zoneName" label="地理片区"></el-table-column>
                                <el-table-column prop="houseCode" label="房源编号"></el-table-column>
                                <el-table-column prop="createTime" label="房源编号">
                                    <template slot-scope="scope">
                                        <el-button type="text" @click="newPage(scope.row.aplusId)">{{scope.row.houseCode}}</el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="estateName" label="楼盘名称"></el-table-column>
                                <el-table-column prop="buildingName" label="栋座单元"></el-table-column>
                                <el-table-column prop="roomNo" label="房号"></el-table-column>
                                <el-table-column prop="updateTime" label="删除时间"></el-table-column>
                                <el-table-column prop="updateUserName" label="删除人	"></el-table-column>
                                <el-table-column prop="createTime" label="操作">
                                    <template slot-scope="scope">
                                        <el-button @click="handleClick(scope.row)" type="text" size="small">恢复</el-button>
                                        <el-button @click="del(scope.row)" type="text" size="small">删除</el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="aplusId" label="aplusId" v-if="false"></el-table-column>
                            </el-table>
                        </div>
                    </div>
                </el-main>
                <el-footer style="text-align: center;margin-top: 10px">
                    <!-- 分页 -->
                    <el-pagination
                            background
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
    <%--//恢复弹出框--%>
    <el-dialog
            title="提示"
            :visible.sync="restores"
            width="30%"
            :before-close="handleClose">
        <span>确定要恢复选中的数据吗？</span>
        <span slot="footer" class="dialog-footer">
    <el-button @click="restores = false">取 消</el-button>
    <el-button type="primary" @click="onRestore">确 定</el-button>
  </span>
    </el-dialog>
    <%--//删除弹出框--%>
    <el-dialog
            title="提示"
            :visible.sync="deletes"
            width="30%"
            :before-close="handleClose">
        <span>确定要删除选中的数据吗？</span>
        <span slot="footer" class="dialog-footer">
    <el-button @click="deletes = false">取 消</el-button>
    <el-button type="primary" @click="onDeletet">确 定</el-button>
  </span>
    </el-dialog>
</div>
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
                estateList:[],
                buildingList:[],
                rooms:[],
                marketLevelList:[
                    {value:'',label:'全部'},{value:'2',label:'一手代理楼盘'},{value:'3',label:'二手楼盘'}
                ],
                restores: false,//恢复弹框可视
                deletes:false,//删除弹框可视
                RecycleTableData:[],
                RecycleTotal:0,
                pickedIndex: 6,
                loading:false,
                loading2:false,
                loading3:false,
                loading4:false,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '操作日志', '回收站'],
            }
        },
        mounted() {
            this.searchRecycleBinApi()
            this.initSelect1()
            // this.initSelect2()
        },

        methods: {
            //地理片区下拉使用，只显示20条
            remoteZoneMethod(query) {
                if (query !== '') {
                    this.loading = true;
                    setTimeout(() => {
                        this.loading = false;
                        let datas = {
                            zoneNameMatch: query.trim(),
                            pageIndex: 1,
                            pageSize: 20
                        }
                        // 发ajax请求，用以获取数据
                        const url = '/dictionary/businessZone/list';
                        axios.post(url, datas).then(
                            response => {
                                const data = response.data;
                                if (data.resultNo == 0){
                                    this.zones = data.data;
                                } else {
                                    this.$message.error(data.message);
                                }
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            },
                        );
                    }, 200);
                } else {
                    this.zones = [];
                }
            },
            //楼盘下拉使用，只显示20条
            remoteEstateMethod(query) {
                if (query !== '') {
                    this.loading2 = true;
                    setTimeout(() => {
                        this.loading2 = false;
                        let datas = {
                            estateNameMatch: query.trim(),
                            pageIndex: 1,
                            pageSize: 20
                        }
                        // 发ajax请求，用以获取数据
                        const url = '/recyclebin/searchRecycleBins';
                        axios.post(url, datas).then(
                            response => {
                                const data = response.data;
                                if (data.resultNo == 0){
                                    this.estateList = this.unique(data.result, "estateName");
                                } else {
                                    this.$message.error(data.message);
                                }
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            },
                        );
                    }, 200);
                } else {
                    this.estateList = [];
                }
            },
            //单元下拉使用
            remoteBudingMethod(query) {
                if (query !== '') {
                    this.loading3 = true;
                    setTimeout(() => {
                        this.loading3 = false;
                        let datas = {
                            estateNameMatch: this.estateNameMatch,
                            buildingNameMatch:query.trim(),
                            pageIndex: 1,
                            pageSize: 20
                        }
                        // 发ajax请求，用以获取数据
                        const url = '/recyclebin/searchRecycleBins';
                        axios.post(url, datas).then(
                            response => {
                                const data = response.data;
                                if (data.resultNo == 0){
                                    this.buildingList = this.unique(data.result, "buildingName");
                                } else {
                                    this.$message.error(data.message);
                                }
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            },
                        );
                    }, 200);
                } else {
                    this.buildingList = [];
                }
            },
            //房间下拉
            remoteRoomMethod(query) {
                if (query !== '') {
                    this.loading4 = true;
                    setTimeout(() => {
                        this.loading4 = false;
                        let datas = {
                            estateNameMatch: this.estateNameMatch,
                            buildingNameMatch:this.buildingNameMatch,
                            roomNoMatch:query.trim(),
                            pageIndex: 1,
                            pageSize: 20
                        }
                        // 发ajax请求，用以获取数据
                        const url = '/recyclebin/searchRecycleBins';
                        axios.post(url, datas).then(
                            response => {
                                const data = response.data;
                                if (data.resultNo == 0){
                                    this.rooms = this.unique(data.result, "roomNo");
                                } else {
                                    this.$message.error(data.message);
                                }
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            },
                        );
                    }, 200);
                } else {
                    this.rooms = [];
                }
            },
            searchBtn(){
                let datas = {
                    pageIndex: 1,
                    pageSize: 20,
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
                const url = '/recyclebin/searchRecycleBins';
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
                const url = '/recyclebin/searchRecycleBins';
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
                let data = {};
                data.houseIdList = [];
                data.houseIdList.push(row.houseID);
                axios.post('/recyclebin/batchRestoreHouse', data).then(
                    response => {
                        this.$message({
                            message: '恢复成功！',
                            type: 'success'
                        });
                        this.searchRecycleBinApi();
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            del(dataRow){
                let data = {};
                data.houseIdList = [];
                data.houseIdList.push(dataRow.houseID);
                axios.post('/recyclebin/batchDeleteHouse', data).then(
                    response => {
                        this.$message({
                            message: '删除成功！',
                            type: 'success'
                        });
                        this.searchRecycleBinApi();
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            hoverEven(data) {
                this.pickedIndex = data;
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
                        this.$message.error('请求失败');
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
            batchRestore(){
                console.log(this.$refs.registTable.selection)
                console.log(this.$refs.registTable.selection.length)
                if(this.$refs.registTable.selection.length > 0){
                    this.restores= true;
                }else{
                    this.opens();
                }

            },
            batchDelete(){
                console.log(this.$refs.registTable.selection)
                console.log(this.$refs.registTable.selection.length)
                if(this.$refs.registTable.selection.length > 0){
                    this.deletes= true;
                }else{
                    this.opens();
                }
            },
            handleClose(done) {
                this.$confirm('确认关闭？')
                    .then(_ => {
                        done();
                    })
                    .catch(_ => {});
            },
            onDeletet(){
                this.deletes = false;
                let data = {};
                data.houseIdList = [];
                for (let i = 0; i < this.$refs.registTable.selection.length; i++) {
                    data.houseIdList.push(this.$refs.registTable.selection[i].houseID)
                }
                axios.post('/recyclebin/batchDeleteHouse', data).then(
                    response => {
                        this.$message({
                            message: '删除成功！',
                            type: 'success'
                        });
                        this.searchRecycleBinApi();
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );

            },
            onRestore(){
                this.restores = false;
                let data = {};
                data.houseIdList = [];
                for (let i = 0; i < this.$refs.registTable.selection.length; i++) {
                    data.houseIdList.push(this.$refs.registTable.selection[i].houseID)
                }
                axios.post('/recyclebin/batchRestoreHouse', data).then(
                    response => {
                        this.$message({
                            message: '恢复成功！',
                            type: 'success'
                        });
                        this.searchRecycleBinApi();
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            opens() {
                this.$message({
                    message: '请选择数据！',
                    type: 'warning'
                });
            },
            newPage(data){
                window.open("http://10.7.11.39:11012/property/details?houseKeyId="+data)
            },
            unique(arr, val) {
                const res = new Map()
                return arr.filter((item) => !res.has(item[val]) && res.set(item[val], 1))
            },
        },
    })
</script>

</html>