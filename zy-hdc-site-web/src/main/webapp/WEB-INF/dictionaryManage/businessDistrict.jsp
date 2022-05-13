<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-行政区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="main-head">
        <el-button type="danger" size="mini" @click="addDistrictFormVisible">新增</el-button>
    </div>
    <!-- 下方表格 -->
    <div class="main-middle">
        <el-table :data="tableBusinessDistrictData" stripe style="width: 100%" size="mini">
            <el-table-column prop="businessDistrictID" label="编号"></el-table-column>
            <el-table-column prop="businessDistrictName" label="行政区"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button type="text" size="small" @click="editDistrict(scope.row.businessDistrictID)">编辑</el-button>
                    <el-button @click="deleteDistrict(scope.row.businessDistrictID)" type="text" size="small">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
    </div>
<%--    <el-dialog :title="districtForm.districtID?'修改行政区':'新增行政区'" :visible.sync="districtFormVisible">--%>
<%--        <el-form :model="districtForm">--%>
<%--            <el-form-item label="行政区名称" :label-width="formLabelWidth">--%>
<%--                <el-input v-model="districtForm.districtName" autocomplete="off"></el-input>--%>
<%--            </el-form-item>--%>
<%--            <el-form-item label="行政区经度" :label-width="formLabelWidth">--%>
<%--                <el-input v-model="districtForm.longitudes" autocomplete="off"></el-input>--%>
<%--            </el-form-item>--%>
<%--            <el-form-item label="行政区纬度" :label-width="formLabelWidth">--%>
<%--                <el-input v-model="districtForm.latitudes" autocomplete="off"></el-input>--%>
<%--                <el-link type="danger" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取坐标</el-link>--%>
<%--            </el-form-item>--%>

<%--            <el-form-item label="可选项" :label-width="formLabelWidth">--%>
<%--                <el-checkbox v-model="districtForm.showInWeb">是否官网显示</el-checkbox>--%>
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
<%--            <el-button size="small" @click="districtFormVisible = false">取消</el-button>--%>
<%--            <el-button type="danger" @click="saveOrUpdateDistrictApi(districtForm)" size="mini">确定</el-button>--%>
<%--        </div>--%>
<%--    </el-dialog>--%>
    <el-footer style="text-align: center;margin-top: 10px">
        <!-- 分页 -->
        <el-pagination
                @size-change="businessDistrictSizeChange"
                @current-change="businessDistrictCurrentChange"
                :current-page="currentPage"
                :page-sizes="[20, 30, 40, 50]"
                :page-size="pageSize"
                layout="total, sizes, prev, pager, next, jumper"
                :total="businessDistrictTotal">
        </el-pagination>
    </el-footer>
</div>