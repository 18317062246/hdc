<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- 字典参数-地理片区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="main-head">
        <el-button type="danger" size="mini" @click="addRegionsFormVisible">新增地理片区</el-button>
    </div>
    <!-- 下方表格 -->
    <div class="main-middle">
        <el-table :data="tableRegionsData" stripe style="width: 100%" size="mini">
            <el-table-column prop="zoneID" label="编号"></el-table-column>
            <el-table-column prop="zoneName" label="地理片区"></el-table-column>
            <el-table-column prop="districtName" label="行政区"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button type="text" size="small" @click="addFormRegions = true">编辑</el-button>
                    <el-button @click="deleteRegionsApi(scope.row.districtID)" type="text" size="small">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
    </div>

    <el-dialog :title="regionsForm.zoneID?'修改地理片区':新增地理片区" :visible.sync="addFormRegions">
        <el-form :model="regionsForm">
            <el-form-item label="地理片区" :label-width="formLabelWidth">
                <el-input v-model="regionsForm.zoneName" autocomplete="off"></el-input>
            </el-form-item>
            <el-form-item label="行政区" :label-width="formLabelWidth">
                <el-select clearable placeholder="行政区" v-model="regionsForm.districtID">
                    <c:forEach items="${businessDistrictPos}" var="businessDistrictPo">
                        <el-option value="${businessDistrictPo.districtID}" label="${businessDistrictPo.districtName}"></el-option>
                    </c:forEach>
                </el-select>
            </el-form-item>
            <el-form-item label="显示排序" :label-width="formLabelWidth">
                <el-select clearable placeholder="请选择" v-model="regionsForm.sequence">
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
            <el-button size="small" @click="addFormRegions = false">取消</el-button>
            <el-button type="danger" @click="addRegionsApi(regionsForm)" size="mini">确定</el-button>
        </div>
    </el-dialog>

</div>