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
                        <el-button size="mini" @click="addBaseInfoInfoVisible()">新增</el-button>
                        <el-button size="mini" @click="editBaseInfoInfo(item.enumID)">编辑</el-button>
                    </div>
                </div>
            </el-descriptions-item>
        </el-descriptions>

        <el-dialog title="编辑" :visible.sync="baseInfoFormVisible">
            <el-form :model="baseInfoForms" :ref="baseInfoForm" :rules="baseInfoCheck" v-for="baseInfoForm in baseInfoForms" :key="baseInfoForm.itemID">
                <el-row type="flex">
                    <el-col :span="10">
                        <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                            <el-input v-model="baseInfoForm.sequence" style="width: 50%"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="12">
                        <el-form-item label="新增字段名" :label-width="formLabelWidth" prop="itemName">
                            <el-input v-model="baseInfoForm.itemName"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="4" :push="1">
                        <el-button @click.prevent="removeBaseInfoFormItem(baseInfoForm)" type="danger" icon="el-icon-delete" circle></el-button>
                    </el-col>
                </el-row>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button @click="baseInfoFormVisible = false" size="mini">取消</el-button>
                <el-button type="danger" @click="saveOrUpdateBaseInfoApi(baseInfoForms,false)" size="mini">确定</el-button>
            </div>
        </el-dialog>

        <el-dialog title="新增" :visible.sync="addBaseInfoFormVisible">
            <el-form :model="baseInfoForms" :ref="baseInfoForm" :rules="baseInfoCheck" v-for="baseInfoForm in baseInfoForms" :key="baseInfoForm.itemID">
                <el-row type="flex">
                    <el-col :span="10">
                        <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                            <el-input v-model="baseInfoForm.sequence" style="width: 50%"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="12">
                        <el-form-item label="新增字段名" :label-width="formLabelWidth" prop="itemName">
                            <el-input v-model="baseInfoForm.itemName"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="4" :push="1">
                        <el-button @click="addBaseInfoFormItem()" size="small" type="danger" icon="el-icon-plus" circle></el-button>
                        <el-button @click.prevent="removeBaseInfoFormItem(baseInfoForm)" size="small" type="danger" icon="el-icon-delete" circle></el-button>
                    </el-col>
                </el-row>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button @click="addBaseInfoFormVisible = false" size="mini">取消</el-button>
                <el-button type="danger" @click="saveOrUpdateBaseInfoApi(baseInfoForms,true)" size="mini">确定</el-button>
            </div>
        </el-dialog>

    </div>
</div>