<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>楼盘字典列表</title>
    <!-- 1. 引入vue -->
    <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/vue/dist/vue.js"></script>
    <!-- 2. 引入样式 -->
    <link rel="stylesheet" href="https://unpkg.com/element-ui/lib/theme-chalk/index.css">
    <!-- 3. 引入组件库 -->
    <script src="https://unpkg.com/element-ui/lib/index.js"></script>

<%--    <jsp:include page="../include/common.jsp"/>--%>
<%--    <link rel="stylesheet" href="/static/resource/layui/css/1-1%20楼盘字典-列表.css">--%>
<%--    <script type="text/javascript" src="/static/js/Estate/EstateMgrHome.js"></script>--%>
</head>

<body>
<div id="app">
<%--<jsp:include page="../include/topNew.jsp"/>--%>
    <el-container>
        <el-header style="height: 30px;">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container style="border: 1px solid #eee">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main style="border: 1px solid #eee">
                    <div>
                        <div class="font-one">楼盘字典</div>
                        <!-- 各种表单选择框 -->
                        <div>
                            <el-select size="mini" clearable placeholder="城市">
                                <el-option value="010" label="北京"></el-option>
                                <el-option value="021" label="上海"></el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="行政区">
                                <c:forEach items="${districtViewModel}" var="model">
                                    <el-option value="${model.districtID}" label="${model.districtName}"></el-option>
                                </c:forEach>
                            </el-select>
                            <el-select size ="mini" clearable placeholder="地理片区">
                                <el-option value="010" label="北京"></el-option>
                                <el-option value="021" label="上海"></el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="类型">
                                <el-option value="010" label="北京"></el-option>
                                <el-option value="021" label="上海"></el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="物业类型">
                                <el-option value="010" label="北京"></el-option>
                                <el-option value="021" label="上海"></el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="地铁线路">
                                <c:forEach items="${linePos}" var="linePo">
                                    <el-option value="${linePo.lineID}" label="${linePo.lineName}"></el-option>
                                </c:forEach>
                            </el-select>
                            <el-select size="mini" clearable placeholder="楼盘名">
                                <el-option value="010" label="北京"></el-option>
                                <el-option value="021" label="上海"></el-option>
                            </el-select>

                            <el-select size="mini" clearable placeholder="对口学校">
                                <el-option value="010" label="北京"></el-option>
                                <el-option value="021" label="上海"></el-option>
                            </el-select>

                            <el-button type="danger" size="mini">搜索</el-button>
                            <el-button type="primary" size="mini">重置</el-button>
                        </div>
                        <!-- 下方表格 -->
                        <div>
                            <el-table :data="tableData" stripe style="width: 100%" size="mini">
                                <el-table-column prop="estateName" label="楼盘名称"></el-table-column>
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
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                tableData: ''
            }
        },

        mounted() {
            this.jurisdictionApi()
        },
        methods: {
            //请求列表数据接口
            jurisdictionApi() {
                let datas = {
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
                this.jurisdictionApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.currentPage = currentPage
                console.log(this.currentPage) // 点击第几页
                this.jurisdictionApi();
            },
        },
    })
</script>

</html>