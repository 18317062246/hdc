<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>字典参数-行政区</title>
    <jsp:include page="../include/headNew.jsp"/>
<%--    <script type="text/javascript" src="/static/js/Dictionary/District.js?${version}"></script>--%>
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
                    <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
                        <el-tab-pane label="行政区" name="first">
                            <div>
                                <!-- 各种表单选择框 -->
                                <div class="main-head">
                                    <el-button type="danger" size="mini" @click="addDistrictFormVisible">新增</el-button>
                                </div>
                                <!-- 下方表格 -->
                                <div class="main-middle">
                                    <el-table :data="tableData" stripe style="width: 100%" size="mini">
                                        <el-table-column prop="districtID" label="编号"></el-table-column>
                                        <el-table-column prop="districtName" label="行政区"></el-table-column>
                                        <el-table-column prop="sequence" label="显示顺序"></el-table-column>
                                        <el-table-column prop="showInWeb" label="官网显示" :formatter="showInWebFormat"></el-table-column>
                                        <el-table-column prop="updateTime" label="更新时间"></el-table-column>
                                        <el-table-column fixed="right" label="操作" width="100">
                                            <template slot-scope="scope">
                                                <el-button type="text" size="small" @click="editDistrict(scope.row.districtID)">编辑</el-button>
                                                <el-button @click="deleteDistrict(scope.row.districtID)" type="text" size="small">删除</el-button>
                                            </template>
                                        </el-table-column>
                                    </el-table>
                                </div>
                                <el-dialog :title="districtForm.districtID?'修改行政区':'新增行政区'" :visible.sync="districtFormVisible">
                                    <el-form :model="districtForm">
                                        <el-form-item label="行政区名称" :label-width="formLabelWidth">
                                            <el-input v-model="districtForm.districtName" autocomplete="off"></el-input>
                                        </el-form-item>
                                        <el-form-item label="行政区经度" :label-width="formLabelWidth">
                                            <el-input v-model="districtForm.longitudes" autocomplete="off"></el-input>
                                        </el-form-item>
                                        <el-form-item label="行政区纬度" :label-width="formLabelWidth">
                                            <el-input v-model="districtForm.latitudes" autocomplete="off"></el-input>
                                            <el-link type="danger" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取坐标</el-link>
                                        </el-form-item>

                                        <el-form-item label="可选项" :label-width="formLabelWidth">
                                            <el-checkbox v-model="districtForm.showInWeb">是否官网显示</el-checkbox>
                                        </el-form-item>
                                        <el-form-item label="显示排序" :label-width="formLabelWidth">
                                            <el-select clearable placeholder="请选择" v-model="districtForm.sequence">
                                                <el-option
                                                        v-for="item in sequenceOptions"
                                                        :key="item.value"
                                                        :label="item.label"
                                                        :value="item.value">
                                                </el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-form>
                                    <div slot="footer" class="dialog-footer">
                                        <el-button size="small" @click="districtFormVisible = false">取消</el-button>
                                        <el-button type="danger" @click="saveOrUpdateDistrictApi(districtForm)" size="mini">确定</el-button>
                                    </div>
                                </el-dialog>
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
                            </div>
                        </el-tab-pane>
                        <el-tab-pane label="地理片区" name="regions">
                            <jsp:include page="../dictionaryManage/regions.jsp"/>
                        </el-tab-pane>
                        <el-tab-pane label="版块" name="block">
                            <jsp:include page="../dictionaryManage/regions.jsp"/>
                        </el-tab-pane>
                        <el-tab-pane label="地铁路线" name="line">
                            <jsp:include page="../dictionaryManage/regions.jsp"/>
                        </el-tab-pane>
                        <el-tab-pane label="地铁站点" name="station">
                            <jsp:include page="../dictionaryManage/regions.jsp"/>
                        </el-tab-pane>
                        <el-tab-pane label="门店" name="store">
                            <jsp:include page="../dictionaryManage/regions.jsp"/>
                        </el-tab-pane>
                        <el-tab-pane label="楼盘基本信息" name="baseinfo">
                            <jsp:include page="../dictionaryManage/regions.jsp"/>
                        </el-tab-pane>
                    </el-tabs>
                </el-main>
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
                tableData: '',
                districtForm: {
                    districtID: '',
                    districtName: '',
                    longitudes: '',
                    latitudes: '',
                    showInWeb: false,
                    sequence: []
                },
                districtFormVisible: false,
                formLabelWidth: '120px',
                sequenceOptions: [],
                activeName: 'first',
                regionsForm: {
                    districtName: '',
                    longitudes: '',
                    latitudes: '',
                    showInWeb: false,
                    sequence: []
                },
                addFormRegions: false,
            }
        },
        mounted() {
            this.searchDistrictApi(),
            this.metroSort()
        },
        methods: {
            //请求列表数据接口
            searchDistrictApi() {
                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    districtNameMatch: ""
                }
                // 发ajax请求，用以获取数据
                const url = 'district/searchDistrict';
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
            // 新增保存
            addDistrictApi(fields) {
                let datas = {
                    model: {
                        districtName: fields.districtName,
                        latitudes: fields.latitudes,
                        longitudes: fields.longitudes,
                        sequence: fields.sequence,
                        showInWeb: fields.showInWeb
                    }
                }
                // 发ajax请求，用以获取数据
                const url = 'district/addDistrict';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data;
                        if (result.resultNo == 0) {
                            this.districtFormVisible = false;
                            this.$message({
                                type: 'success',
                                message: '保存成功!',
                                duration: 800,
                                onClose:()=>{
                                    this.reload()
                                }
                            });

                        } else {
                            this.$message({
                                type: 'error',
                                message: result.message
                            });
                        }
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
                this.searchDistrictApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.currentPage = currentPage
                console.log(this.currentPage) // 点击第几页
                this.searchDistrictApi();
            },
            // 官网显示格式化显示
            showInWebFormat(row) {
                return row.showInWeb == true ? "是" : "否";
            },

            reload(){
                window.location.reload();
            },
            // 显示排序
            metroSort() {
                let sequences = [];
                for (let i = 1; i <= 50; i++) {
                    sequences.push({'value': i, 'label': i})
                }
                this.sequenceOptions = sequences;
            },
            addDistrictFormVisible:function () {
                this.districtForm = {
                    districtID: '',
                    districtName: '',
                    longitudes: '',
                    latitudes: '',
                    showInWeb: false,
                    sequence: []
                };
                this.districtFormVisible = true;
            },

            editDistrict: function (districtId) {
                if (districtId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.districtFormVisible = true;
                let datas = {
                    districtId: districtId
                }
                // 发ajax请求，用以获取数据
                const url = 'district/getDisInfoById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.districtForm = data.result
                        }
                    }
                ).catch(
                    response => {
                        alert('接口请求失败');
                    },
                );
            },

            // 删除方法
            deleteDistrict: function (districtId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        districtId: districtId
                    }
                    // 发ajax请求，用以获取数据
                    const url = 'district/deleteDistrictById';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.reload()
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            alert('接口请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },

            deleteRegionsApi() {
                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    districtNameMatch: ""
                }
                // 发ajax请求，用以获取数据
                const url = 'district/searchDistrict';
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

            // 保存或者更新
            saveOrUpdateDistrictApi(fields) {
                let updateTime = getNowFormatTime();
                let datas = {
                    model: {
                        districtID: fields.districtID,
                        districtName: fields.districtName,
                        latitudes: fields.latitudes,
                        longitudes: fields.longitudes,
                        sequence: fields.sequence,
                        showInWeb: fields.showInWeb,
                        updateTime: updateTime
                    }
                }
                const url = datas.model.districtID != '' ? 'district/updateDistrict' : 'district/addDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (datas.model.districtID != '' && data.result == 1) {
                            this.$message({
                                type: 'success',
                                message: '修改成功!',
                                duration: 800,
                                onClose:()=>{
                                    this.reload()
                                }
                            });
                            this.districtFormVisible = false;
                        } else if (datas.model.districtID == '' && data.resultNo == 0) {
                            this.districtFormVisible = false;
                            this.$message({
                                type: 'success',
                                message: '保存成功!',
                                duration: 800,
                                onClose:()=>{
                                    this.reload()
                                }
                            });
                        } else {
                            this.$message({
                                type: 'error',
                                message: data.message
                            });
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },

            handleClick(tab, event) {
                console.log(tab, event);
            },

        },
    })
</script>
</html>