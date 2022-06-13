<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<el-header style="height: 40px; background-color: #FFFFFF">
    <el-row type="flex" justify="center">
        <el-col :span="8">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-col>
        <el-col :span="5" :offset="21">
            <el-avatar icon="el-icon-user-solid" size="mini"></el-avatar>
        </el-col>
        <el-col :span="5">
            <el-button type="text" @click="userLogout">退出</el-button>
        </el-col>
    </el-row>
</el-header>