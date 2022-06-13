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
            border-color:#EE6B6B;
            background-color:#EE6B6B;
            !important;
        }
        .el-select .el-input {
            width: 130px;
        }
        #adclass .el-form-item{
            margin-top: 10px;
            margin-bottom:0;!important;
        }
    </style>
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
                        <div class="app-main-top"><span class="header-search-left">学校管理</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <div style="display: inline-block;width: 500px;">
                                <el-input placeholder="请输入内容" v-model="keyword" class="input-with-select">
                                    <el-select v-model="select" slot="prepend" placeholder="学校名称">
                                        <el-option label="学校名称" value="1"></el-option>
                                        <el-option label="行政区" value="2"></el-option>
                                    </el-select>
                                </el-input>
                            </div>
                            <el-checkbox-group v-model="schoolType" style="display: inline-block;">
                                <el-checkbox label="75">幼儿园</el-checkbox>
                                <el-checkbox label="85">小学</el-checkbox>
                                <el-checkbox label="146">中学</el-checkbox>
                            </el-checkbox-group>
                            <el-button type="danger" size="mini" @click="searchOperateLogApi">搜索</el-button>
                            <el-button type="primary" size="mini" @click="resetEstateForm">重置</el-button>
                        </div>
                        <!-- CURD BTNS-->
                        <div class="app-main-btns app-main-head" style="margin-top: 10px;">
                            <el-button size="mini">新增学校</el-button>
                            <el-button size="mini">编辑</el-button>
                            <el-button size="mini" @click="del">删除</el-button>
<%--                            <el-button size="mini">下载模板</el-button>--%>
<%--                            <el-button size="mini">导入</el-button>--%>
<%--                            <el-button size="mini">导出</el-button>--%>
                        </div>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <el-table :data="logTableData" stripe style="width: 100%" size="mini"
                                      @selection-change="handleSelectionChange"
                                      ref="registTable">
                                <el-table-column type="selection" width="55" align="center"> </el-table-column>
                                <el-table-column prop="schoolID" label="schoolID" v-if="false"></el-table-column>
                                <el-table-column prop="schoolName" label="学校"></el-table-column>
                                <el-table-column prop="districtName" label="官网行政区"></el-table-column>
                                <el-table-column prop="gscopeName" label="板块"></el-table-column>
                                <el-table-column prop="schoolGradeName" label="学校等级"></el-table-column>
                                <el-table-column prop="schoolTypeName" label="学校类型"></el-table-column>
                                <el-table-column prop="sequence" label="排序分"></el-table-column>
                                <el-table-column prop="enrollmentScore" label="入学积分"></el-table-column>
                                <el-table-column prop="schoolPropertyName" label="公/私"></el-table-column>
                                <el-table-column prop="createTime" label="招生简章">
                                    <template slot-scope="scope">
                                        <el-button type="text" @click="newPage(scope.row)">查看</el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="longitudes" label="经度"></el-table-column>
                                <el-table-column prop="latitudes" label="纬度"></el-table-column>
                                <el-table-column prop="createTime" label="日期"></el-table-column>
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
                            :total="logTotal">
                    </el-pagination>
                </el-footer>
            </el-container>
        </el-container>
    </el-container>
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
    <%--//招生简章列表弹出框--%>
    <el-dialog :title="zsjzDialogTitle" :visible.sync="zsjzDialog" width="40%">
        <el-button type="danger" @click="add_zsjz_btn" size="mini">新增</el-button>
        <el-table :data="zsjzData">
            <el-table-column property="admissionsID" label="admissionsID" width="150" v-if="false"></el-table-column>
            <el-table-column property="guideYear" label="招生简章年份" width="150"></el-table-column>
            <el-table-column prop="createTime" label="操作"  width="200">
                <template slot-scope="scope">
                    <el-button type="text" @click="subView(scope.row.admissionsID)">预览</el-button>
                    <el-button type="text" @click="subEdit(scope.row.admissionsID)">编辑</el-button>
                    <el-button type="text" @click="subDel(scope.row.admissionsID)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
    </el-dialog>
    <%--//招生简章新增弹出框--%>
    <el-dialog title="新增" :visible.sync="add_zsjz_isShow" width="40%" id="adclass">
        <el-form ref="form" :model="zsjz_form" label-width="80px">
            <el-form-item label="简章年份">
                <span style="color: red; font-size: 12px;">(必填)</span>
            </el-form-item>
            <div class="container">
                <div class="block">
                    <el-date-picker
                            v-model="zsjz_form.guideYear"
                            type="year"
                            placeholder="选择年"
                            size="mini"
                            value-format="yyyy">
                    </el-date-picker>
                </div>
            </div>
            <el-form-item label="简章内容">
                <span style="color: red; font-size: 12px;">(必填)</span>
            </el-form-item>
            <el-input type="textarea" v-model="zsjz_form.description" rows="10"></el-input>
            <div style="margin: 0 auto;width: 160px;margin-top: 10px;">
                <el-button @click="add_zsjz_isShow=false">取消</el-button>
                <el-button type="danger" @click="zsjz_onSubmit">保存</el-button>
            </div>
        </el-form>
    </el-dialog>
    <%--//招生简章编辑弹出框--%>
    <el-dialog title="编辑" :visible.sync="edit_zsjz_isShow" width="40%" id="adclass">
        <el-form ref="form" :model="zsjz_form" label-width="80px">
            <el-form-item label="简章年份">
                <span style="color: red; font-size: 12px;">(必填)</span>
            </el-form-item>
            <div class="container">
                <div class="block">
                    <el-date-picker
                            v-model="zsjz_form.guideYear"
                            type="year"
                            placeholder="选择年"
                            size="mini"
                            value-format="yyyy"
                            format="yyyy">
                    </el-date-picker>
                </div>
            </div>
            <el-form-item label="简章内容">
                <span style="color: red; font-size: 12px;">(必填)</span>
            </el-form-item>
            <el-input type="textarea" v-model="zsjz_form.description" rows="10"></el-input>
            <div style="margin: 0 auto;width: 160px;margin-top: 10px;">
                <el-button @click="edit_zsjz_isShow=false">取消</el-button>
                <el-button type="danger" @click="zsjz_edit_onSubmit">保存</el-button>
            </div>
        </el-form>
    </el-dialog>
    <%--//招生简章预览弹出框--%>
    <el-dialog title="预览" :visible.sync="view_zsjz_isShow" width="40%" id="adclass">
        <el-form ref="form" :model="zsjz_form" label-width="80px">
            <span>简章年份：{{zsjz_form.guideYear}}</span>
            <el-form-item label="简章内容">
            </el-form-item>
            <span>{{zsjz_form.description}}</span>
            <div style="margin: 0 auto;width: 160px;margin-top: 10px;">
                <el-button @click="view_zsjz_isShow=false">取消</el-button>
                <el-button type="danger" @click="view_zsjz_isShow=false">保存</el-button>
            </div>
        </el-form>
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
                logTableData: [],
                logTotal: 0,
                pickedIndex: 4,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '操作日志', '回收站'],
                select:'1',
                keyword:'',
                districtNameMatch:'',
                schoolNameMatch:'',
                schoolType:[],
                deletes:false,
                zsjzDialog:false,
                zsjzDialogTitle:"",
                zsjzData:[],
                schoolID:'',//
                add_zsjz_isShow:false,
                edit_zsjz_isShow:false,
                view_zsjz_isShow:false,
                zsjz_form:{
                    guideYear:'',
                    description:'',
                },
                admissionID:'',
            }
        },
        mounted() {
            this.searchOperateLogApi()
        },

        methods: {
            // 重置
            resetEstateForm() {
                this.keyword = '';
                this.schoolType = [];
                this.schoolType = [];
                this.select='1';
            },
            //请求列表数据接口
            searchOperateLogApi() {

                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    schoolType:this.schoolType,
                }
                if(this.select == '1' ){
                    datas.schoolNameMatch = this.keyword;
                }
                if(this.select == '2' ){
                    datas.districtNameMatch = this.keyword;
                }

                // 发ajax请求，用以获取数据
                const url = '/school/searchSchool';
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
                        window.location.href = '/school/index'
                        break

                    case 5:
                        window.location.href = '/OpearteLog/index'
                        break;
                    case 6:
                        window.location.href = '/recycleBin/estate-recycle-bin'
                        break;
                }
            },
            newPage(data){
                this.zsjzDialogTitle = data.schoolName;
                let datas = {"schoolID":data.schoolID}
                // 发ajax请求，用以获取数据
                const url = '/school/searchSchoolAdmissions';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.zsjzData = result;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
                this.zsjzDialog = true;
                this.schoolID = data.schoolID;
            },
            handleSelectionChange(val) {
                this.multipleSelection = val;
            },
            del(){
                if(0 < this.$refs.registTable.selection.length){
                    this.deletes = true;
                }else{
                    this.$message({
                        message: '请选择数据！',
                        type: 'warning'
                    });
                }

            },
            onDeletet(){
                let data = {};
                data.schoolIdList = [];
                for (let i = 0; i < this.$refs.registTable.selection.length; i++) {
                    data.schoolIdList.push(this.$refs.registTable.selection[i].schoolID)
                }
                axios.post('/school/batchDeleteSchool', data).then(
                    response => {
                        this.$message({
                            message: '删除成功！',
                            type: 'success'
                        });
                        this.searchOperateLogApi();
                    }
                ).catch(
                    response => {
                        this.$message.error('删除失败');
                    },
                );
                this.deletes = false;
            },
            handleClose(done) {
                this.$confirm('确认关闭？')
                    .then(_ => {
                        done();
                    })
                    .catch(_ => {});
            },
            newSubPage(data){
                alert("正在开发:" + data)
            },
            subDel(data){
                this.$confirm('确定删除该条数据？')
                    .then(_ => {
                        let datas = {"admissionsID":data};
                        // 发ajax请求，用以获取数据
                        const url = '/school/deleteSchoolAdmissions';
                        axios.post(url, datas).then(
                            response => {
                                this.$message({
                                    message: '删除成功！',
                                    type: 'success'
                                });
                                //刷新招生简章列表
                                let datas = {"schoolID":this.schoolID}
                                // 发ajax请求，用以获取数据
                                const url = '/school/searchSchoolAdmissions';
                                axios.post(url, datas).then(
                                    response => {
                                        const result = response.data.result;
                                        this.zsjzData = result;
                                    }
                                ).catch(
                                    response => {
                                        alert('请求失败');
                                    },
                                );
                            }
                        ).catch(
                            response => {
                                this.$message.error('删除失败');
                            },
                        );
                    })
                    .catch(_ => {});
            },
            zsjz_onSubmit(){
                if(this.zsjz_form.guideYear == ''){
                    this.$message({
                        message: '请选择简章年份',
                        type: 'warning'
                    });
                    return;
                }
                if(this.zsjz_form.description == ''){
                    this.$message({
                        message: '请输入简章内容',
                        type: 'warning'
                    });
                    return;
                }
                let data = {
                    "description":this.zsjz_form.description,
                    "guideYear":this.zsjz_form.guideYear,
                    "schoolID":this.schoolID,
                }
                let model = {
                    "model":data
                };
                const url = '/school/addSchoolAdmissions';
                axios.post(url, model).then(
                    response => {
                        this.$message({
                            message: '添加成功',
                            type: 'success'
                        });
                        this.add_zsjz_isShow = false;
                        this.zsjz_form.description = '';
                        this.zsjz_form.guideYear = '';
                        //刷新招生简章列表
                        let datas = {"schoolID":this.schoolID}
                        // 发ajax请求，用以获取数据
                        const url = '/school/searchSchoolAdmissions';
                        axios.post(url, datas).then(
                            response => {
                                const result = response.data.result;
                                this.zsjzData = result;
                            }
                        ).catch(
                            response => {
                                alert('请求失败');
                            },
                        );
                    }
                ).catch(
                    response => {
                        this.$message({
                            message: '请求失败',
                            type: 'success'
                        });
                    },
                );
            },
            add_zsjz_btn(){
                this.add_zsjz_isShow=true;
            },
            subEdit(data){
                this.admissionID = data;
                // 发ajax请求，用以获取数据
                let datas={"admissionsID":data};
                const url = '/school/getSchoolAdmissionsById';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.zsjz_form.guideYear = result.guideYear + "";
                        this.zsjz_form.description = result.description;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
                this.edit_zsjz_isShow=true;
            },
            zsjz_edit_onSubmit(){
                let datas={};
                let model = {
                    "admissionsID":this.admissionID,
                    "description":this.zsjz_form.description,
                    "guideYear":this.zsjz_form.guideYear,
                }
                datas.model = model;
                const url = '/school/updateSchoolAdmissions';
                axios.post(url, datas).then(
                    response => {
                        this.$message({
                            message: '编辑成功！',
                            type: 'success'
                        });
                    }
                ).catch(
                    response => {
                        this.$message.error("请求失败")
                    },
                );
                this.edit_zsjz_isShow=false;
            },
            subView(data){
                this.admissionID = data;
                // 发ajax请求，用以获取数据
                let datas={"admissionsID":data};
                const url = '/school/getSchoolAdmissionsById';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.zsjz_form.guideYear = result.guideYear + "";
                        this.zsjz_form.description = result.description;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
                this.view_zsjz_isShow=true;
            }
        },

    })
</script>

</html>