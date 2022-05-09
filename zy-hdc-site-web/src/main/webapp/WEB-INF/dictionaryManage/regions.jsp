<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<div>
    <!-- 各种表单选择框 -->
    <div>
        <el-button type="danger" size="mini">新增地理片区</el-button>
    </div>
    <!-- 下方表格 -->
    <div>
        <el-table :data="tableData" stripe style="width: 100%" size="mini">
            <el-table-column prop="districtID" label="编号"></el-table-column>
            <el-table-column prop="districtID" label="地理片区"></el-table-column>
            <el-table-column prop="districtName" label="行政区"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>

            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button type="text" size="small" @click="dialogFormVisible = true">编辑</el-button>
                    <el-button @click="deleteDistrict(scope.row.districtID)" type="text" size="small">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
    </div>

<%--    <el-dialog title="新增地理区" :visible.sync="dialogFormVisible">--%>
<%--        <el-form :model="districtForm">--%>
<%--            <el-form-item label="地理片区" :label-width="formLabelWidth">--%>
<%--                <el-input v-model="districtForm.districtName" autocomplete="off"></el-input>--%>
<%--            </el-form-item>--%>
<%--            <el-form-item label="行政区" :label-width="formLabelWidth">--%>
<%--                <el-input v-model="districtForm.longitudes" autocomplete="off"></el-input>--%>
<%--            </el-form-item>--%>
<%--            <el-form-item label="显示排序" :label-width="formLabelWidth">--%>
<%--                <el-select clearable placeholder="请选择" v-model="districtForm.sequence">--%>
<%--                    <el-option--%>
<%--                            v-for="item in sequenceOptions"--%>
<%--                            :key="item.value"--%>
<%--                            :label="item.label"--%>
<%--                            :value="item.value">--%>
<%--                    </el-option>--%>
<%--                </el-select>--%>
<%--            </el-form-item>--%>
<%--        </el-form>--%>
<%--        <div slot="footer" class="dialog-footer">--%>
<%--            <el-button size="small" @click="dialogFormVisible = false">取消</el-button>--%>
<%--            <el-button type="danger" @click="addDistrictApi(districtForm)" size="mini">确定</el-button>--%>
<%--        </div>--%>
<%--    </el-dialog>--%>
</div>