<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>学校管理</title>
    <jsp:include page="../include/headNew.jsp"/>
    <style>
        .app-main-btns .el-button:hover{
            color:#606266;
            border-color:#c6e2ff;
            background-color:#EE6B6B;
            !important;
        }
        .el-select .el-input {
            width: 130px;
        }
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
                <el-main class="app-main">
                    <div>
                        <div class="app-main-top"><span class="header-search-left">操作日志</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <div style="display: inline-block;width: 500px;">
                                <el-input placeholder="请输入内容" v-model="keyword" class="input-with-select">
                                    <el-select v-model="select" slot="prepend" placeholder="学校名称">
                                        <el-option label="餐厅名" value="1"></el-option>
                                        <el-option label="订单号" value="2"></el-option>
                                        <el-option label="用户电话" value="3"></el-option>
                                    </el-select>
                                </el-input>
                            </div>
                            <el-checkbox-group v-model="checked" style="display: inline-block;">
                                <el-checkbox label="1" >中小学</el-checkbox>
                                <el-checkbox label="2">幼儿园</el-checkbox>
                                <el-checkbox label="3">小学</el-checkbox>
                                <el-checkbox label="4">中学</el-checkbox>
                            </el-checkbox-group>
                            <el-button type="danger" size="mini" @click="searchOperateLogApi">搜索</el-button>
                            <el-button type="primary" size="mini" @click="resetEstateForm">重置</el-button>
                        </div>
                        <!-- CURD BTNS-->
                        <div class="app-main-btns app-main-head" style="margin-top: 10px;">
                            <el-button size="mini">新增学校</el-button>
                            <el-button size="mini">编辑</el-button>
                            <el-button size="mini">删除</el-button>
                            <el-button size="mini">下载模板</el-button>
                            <el-button size="mini">导入</el-button>
                            <el-button size="mini">导出</el-button>
                        </div>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <el-table :data="logTableData" stripe style="width: 100%" size="mini">
                                <el-table-column prop="moduleTypeDesc" label="功能模块"></el-table-column>
                                <el-table-column prop="operationItemDesc" label="操作项"></el-table-column>
                                <el-table-column prop="operationTypeDesc" label="操作类型"></el-table-column>
                                <el-table-column prop="operationContent" label="操作日志"></el-table-column>
                                <el-table-column prop="createUser" label="操作人"></el-table-column>
                                <el-table-column prop="createTime" label="操作时间"></el-table-column>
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
                            :total="logTotal">
                    </el-pagination>
                </el-footer>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<script>
    new Vue({
        el: '#app',
        data() {
            return {
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                logTableData: [],
                logTotal: 0,
                value1:[],
                enumId:'',
                enumIds:[],
                OpertionItemSele:'',
                OpertionItemSeles:[],
                OpertionType:'',
                OpertionTypes:[],
                keyword:'',
                pickedIndex: 7,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '小区图管理', '户型图管理', '操作日志', '回收站'],
                select:'',
                keyword:'',
                checked:["1","2"],
            }
        },
        mounted() {
            this.searchOperateLogApi()
            this.initSelect1()
            this.initSelect2()
            this.initSelect3()
        },

        methods: {
            // 重置
            resetEstateForm() {
                // this.$refs.loginFormRef.resetFields();
            },
            initSelect1(){
                let datas1 = { "enumId": 11};
                // 发ajax请求，用以获取数据
                const url = '/OpearteLog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.enumIds = response.data.result;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            initSelect2(){
                let datas1 = { "enumId": 12};
                // 发ajax请求，用以获取数据
                const url = '/OpearteLog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.OpertionItemSeles = response.data.result;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            initSelect3(){
                let datas1 = { "enumId": 13};
                // 发ajax请求，用以获取数据
                const url = '/OpearteLog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.OpertionTypes = response.data.result;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            //请求列表数据接口
            searchOperateLogApi() {
                let datas = {
                    keyWordMatch: this.keyword,
                    startTime: this.value1[0] == null ? '' : this.value1[0] + " 00:00:00",
                    endTime: this.value1[1] == null ? '' : this.value1[1] + " 00:00:00",
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    moduleType:this.enumId,
                    operationItem:this.OpertionItemSele,
                    operationType:this.OpertionType,
                }
                // 发ajax请求，用以获取数据
                const url = '/OpearteLog/searchOperateLog';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.logTableData = result.list;
                        this.logTotal = result.total;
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
                this.searchOperateLogApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.currentPage = currentPage
                console.log(this.currentPage) // 点击第几页
                this.searchOperateLogApi();
            },

            hoverEven(data) {
                this.pickedIndex = data;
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

</html>