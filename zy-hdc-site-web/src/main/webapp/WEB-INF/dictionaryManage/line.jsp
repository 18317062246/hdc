<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-地铁路线 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="main-head">
        <el-button type="danger" size="mini">新增</el-button>
        <el-button type="danger" size="mini">编辑</el-button>
        <el-button type="danger" size="mini">删除</el-button>
    </div>
    <!-- 下方表格 -->
    <div class="main-middle">
        <el-table :data="tableLineData" stripe style="width: 100%" size="mini">
            <el-table-column prop="lineID" type="selection" width="55" ></el-table-column>
            <el-table-column prop="lineName" label="地铁线路"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
        </el-table>
    </div>
</div>