<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>楼盘字典列表</title>
    <jsp:include page="../include/headNew.jsp"/>
<%--    <script type="text/javascript" src="/static/js/Estate/EstateMgrHome.js"></script>--%>
    <style>
        .main-top {
            height: 93px;
            background-color: #fff;
            border-radius: 4px;
            margin-left: 0px;
            margin-top: 10px;
            display: flex;
            flex-direction: column;
        }

        .header-search-left {
            float: left;
            font-weight: 700;
            font-size: 16px;
            color: rgb(238, 107, 107);
            text-shadow: rgb(121 0 410) 0px 2px 2px;
        }
        /* 内容框卡片部分 */
        .main-middle {
            width: auto;
            background-color: #fff;
            border-radius: 4px;
            padding: 10px;
            /*margin-left: 0px;*/
            margin-top: 10px;
        }

        .main-bottom {
            width: 100%;
            height: 400px;
            background-color: #fff;
            border-radius: 4px;
            margin-left: 10px;
            margin-top: 10px;
        }

        .element-style {
            margin-top: 10px;
        }
        .main-head {
            background-color: #fff;
            padding: 10px;
            border-radius: 4px;
        }
    </style>
</head>
<body>
<div id="app">
    <el-container>
        <el-header style="height: 30px;">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container style="border: 1px solid #eee">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main style="background: #ECEFF2">
                    <div>
                        <div class="main-top">
                            <!-- 各种表单选择框 -->
                            <div class="main-head">
                                <el-select size="mini" clearable placeholder="城市">
                                </el-select>
                                <el-select size="mini" clearable placeholder="行政区" v-model="districtID">
                                    <c:forEach items="${districtViewModel}" var="model">
                                        <el-option value="${model.districtID}" label="${model.districtName}"></el-option>
                                    </c:forEach>
                                </el-select>
                                <el-select size ="mini" clearable placeholder="地理片区">
                                </el-select>
                                <el-select size="mini" clearable placeholder="类型">
                                </el-select>
                                <el-select size="mini" clearable placeholder="物业类型">
                                </el-select>
                                <el-select size="mini" clearable placeholder="地铁线路" v-model="lineID">
                                    <c:forEach items="${linePos}" var="linePo">
                                        <el-option value="${linePo.lineID}" label="${linePo.lineName}"></el-option>
                                    </c:forEach>
                                </el-select>
                                <el-select size="mini" clearable placeholder="楼盘名" class="element-style">
                                </el-select>

                                <el-select size="mini" clearable placeholder="对口学校" class="element-style">
                                </el-select>

                                <el-button type="danger" size="mini" @click="searchEstateApi">搜索</el-button>
                                <el-button type="primary" size="mini">重置</el-button>
                            </div>
                        </div>
                        <!-- 下方表格 -->
                        <div class="main-middle">
                            <el-table :data="tableData" stripe style="width: 100%" size="mini">
                                <el-table-column prop="estateName" label="楼盘名称">
                                    <template slot-scope="tableData">
                                        <a :href="'/estateManage/getEstateById?estateId='+tableData.row.estateID+''" target="_blank">{{tableData.row.estateName}}</a>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="districtName" label="城区"></el-table-column>
                                <el-table-column prop="zoneName" label="地理片区"></el-table-column>
                                <el-table-column prop="detailAddress" label="地址"></el-table-column>
                                <el-table-column prop="propertyUsages" label="物业用途"></el-table-column>
                                <el-table-column prop="buildingNum" label="栋座数"></el-table-column>
                                <el-table-column prop="houseNum" label="总户数"></el-table-column>
                                <el-table-column prop="imgNum" label="照片"></el-table-column>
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
                            :total="total">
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
                districtID: '',
                lineID: '',
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                tableData: ''
            }
        },

        mounted() {
            this.searchEstateApi()
        },
        methods: {
            //请求列表数据接口
            searchEstateApi() {
                let datas = {
                    districtID: this.districtID,
                    lineID: this.lineID,
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize
                }
                // 发ajax请求，用以获取数据
                const url = '/estateManage/searchEstate';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.tableData = result.list;
                        this.total = result.total;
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
                this.searchEstateApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.currentPage = currentPage
                console.log(this.currentPage) // 点击第几页
                this.searchEstateApi();
            },
        },
    })
</script>

</html>