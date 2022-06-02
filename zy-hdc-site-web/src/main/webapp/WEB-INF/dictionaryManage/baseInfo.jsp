<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div>
    <!-- 下方表格 -->
    <div class="app-main-middle">

        <el-descriptions :column="1" size="mini" border>
            <el-descriptions-item v-for="item in enumList" :label="item.enumDescription" :key="item.enumID" >
                <div class="tag-group">
                    <el-tag v-for="enumItem in enumItemList" :key="enumItem.itemID"
                            type="info" effect="plain" v-if="enumItem.enumID==item.enumID">
                        {{ enumItem.itemName }}
                    </el-tag>
                    <div style="float: right">
                        <el-button size="mini">新增</el-button>
                        <el-button size="mini">编辑</el-button>
                    </div>
                </div>
            </el-descriptions-item>
        </el-descriptions>

    </div>
</div>