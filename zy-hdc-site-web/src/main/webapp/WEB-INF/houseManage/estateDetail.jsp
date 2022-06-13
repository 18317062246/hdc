<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>楼盘字典概况</title>
    <jsp:include page="../include/headNew.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/resource/layui/css/1-2 楼盘字段-概况.css" />
</head>
</head>

<body>
<div id="estateDetail">
    <el-container>
        <el-header style="height: 30px;background-color: #FFFFFF">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container class="el-container">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main class="app-main">
                    <div>
                        <div class="app-main-head" style="height: 80px">
                            <el-row type="flex">
                                <el-col :span="4">
                                    <el-input value="${estatePo.estateID}" ref="estateID" style="display:none"></el-input>
                                    <div style="font-size: 16px;font-weight: bold;"><p>${estatePo.estateName}</p></div>
                                </el-col>
                                <el-col :span="4">
                                    <div style="font-size: 12px;font-weight: bold;margin-top: 18px;">
                                        <p>【${estatePo.estateName}】
                                            <c:if test="${estatePo.isEstateImgLock}">
                                                <i class="el-icon-lock" style="text-align: center;width: 21px;height: 17px;background-color: #FCBA70;border-radius: 4px"></i>
                                            </c:if>
                                        </p>
                                    </div>
                                </el-col>
                            </el-row>
                            <el-row type="flex" style="font-size: 12px;color: #999999;">
                                <el-col :span="10">
                                    ${estatePo.districtName}-${estatePo.gscopeName} / ${estatePo.detailAddress}
                                </el-col>
                                <el-col :span="6">
                                    楼盘编号：${estatePo.estateCode}
                                </el-col>
                            </el-row>
                        </div>
                        <div class="app-main-middle">
                            <div class="sampleImg"><img src="${estatePo.defaultImg.imgPath}"></div>
                            <div class="middle-font">
                                <div class="middle-one">
                                    <div>楼盘产证名：${estatePo.estateName}</div>
                                    <div>首字母缩写：${estatePo.estateNameFirstPY}</div>
                                    <div>总户数：${estatePo.propertyNumber}</div>
                                    <div>房号规则：${estatePo.roomNoRule}</div>
                                    <div>行家对应：中海康城</div>
                                </div>
                                <div class="middle-two">
                                    <div>官网名称：${estatePo.districtName}</div>
                                    <div>板块：${estatePo.gscopeName}</div>
                                    <div>宗地号：${estatePo.landNumber}</div>
                                    <div>竣工年代：${estatePo.completedYear}</div>
                                </div>
                                <div class="middle-three">
                                    <div>官网城区：${estatePo.estateName}</div>
                                    <div>所属大盘：${estatePo.estateName}</div>
                                    <div>物业用途：${estatePo.propertyUsagesStr}</div>
                                    <div>指导均价：${estatePo.avgPrice} 元/平</div>
                                </div>
                            </div>
                            <div class="line"></div>
                            <div class="middle-bottom">
                                <div class="title-one">端口房源对应名称</div>
                                <div class="title-two">
                                    新浪：${estatePo.estateName}
                                    <div>搜房：${estatePo.estateName}</div>
                                    <div>安居客：${estatePo.estateName}</div>
                                </div>
                                <div style="margin-left: 10px">
                                    <el-tag :type="${estatePo.showInWeb} =='true' ? 'warning' : 'info'">官网显示</el-tag>
                                    <el-tag :type="${estatePo.isOnlyRent} =='true' ? 'warning' : 'info'">只租不售</el-tag>
                                    <el-tag :type="${estatePo.noPublic} =='true' ? 'warning' : 'info'">禁止放盘</el-tag>
                                    <el-tag :type="${estatePo.isEstateImgLock} =='true' ? 'warning' : 'info'">小区图锁定</el-tag>
                                </div>
                            </div>
                        </div>

                        <div class="app-main-middle">
                            <el-tabs v-model="activeName" @tab-click="handleClick">
                                <el-tab-pane label="概况信息" name="first">
                                    <el-form>
                                        <el-row>
                                            <el-col :span="24" :push="20">
                                                <el-button size="mini" @click="">编辑</el-button>
                                            </el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="建筑类型:">
                                                <span style="font-size: 12px">${estatePo.architectureType}</span>
                                            </el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="建筑结构:"><span style="font-size: 12px">${estatePo.architecturalStructure}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="建筑面积:">
                                                <span style="font-size: 12px">${estatePo.buildingArea}平</span>
                                            </el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="占地面积:"><span style="font-size: 12px">${estatePo.coverArea}平</span></el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="产证地址:"><span style="font-size: 12px">${estatePo.certAddress}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="产权年限:"><span style="font-size: 12px">${estatePo.propertyRightYears}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="车位数量:"><span style="font-size: 12px">${estatePo.parkingSpace}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="停车费:"><span style="font-size: 12px">${estatePo.parkingFee}元/月</span></el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="开发商:"><span style="font-size: 12px">${estatePo.developer}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="绿化率:"><span style="font-size: 12px">${estatePo.greeningRate}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="容积率:"><span style="font-size: 12px">${estatePo.floorRate}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="经纬度:"><span style="font-size: 12px">${estatePo.longitudes},${estatePo.latitudes}</span></el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="物业公司:"><span style="font-size: 12px">${estatePo.propertyCompany}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="物业电话:"><span style="font-size: 12px">${estatePo.propertyCompanyTel}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="管理费:"><span style="font-size: 12px">${estatePo.propertyManagementFeeDesc}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="供暖类型:"><span style="font-size: 12px">${estatePo.heatingType}</span></el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="用水类型:"><span style="font-size: 12px">${estatePo.waterType}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="用电类型:"><span style="font-size: 12px">${estatePo.electricityType}</span></el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="燃气:"><span style="font-size: 12px">${estatePo.gasType}</span></el-form-item></el-col>
                                        </el-row>
                                        <el-row>
                                            <el-col :span="24"><el-form-item label="楼盘概况:"><span style="font-size: 12px">${estatePo.estateFeature}</span></el-form-item></el-col>
                                        </el-row>
                                    </el-form>
                                </el-tab-pane>
                                <el-tab-pane label="基础设施" name="jjsz">
                                    <el-form>
                                        <el-row>
                                            <el-col :span="24" :push="20">
                                                <el-button size="mini" @click="">编辑</el-button>
                                            </el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="物业等级:">${estatePo.uplinkInfo.propertyLevel}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="土地用途:">${estatePo.landUsage}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="电梯品牌:">${estatePo.uplinkInfo.elevatorBrand}</el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="网   络:">${estatePo.uplinkInfo.network}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="外   墙:">${estatePo.uplinkInfo.wallOut}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="空调系统:">${estatePo.uplinkInfo.elevatorBrand}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="空调类型:">${estatePo.uplinkInfo.airConditioningType}</el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="空调加班费:">${estatePo.uplinkInfo.airFeeDesc}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="空调计费方式:">${estatePo.uplinkInfo.airConditioning}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="空调开放时间:">${estatePo.uplinkInfo.elevatorBrand}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="可注册公司:">${estatePo.uplinkInfo.isRegisterCompany}</el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="商业总层:">${estatePo.uplinkInfo.propertyLevel}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="标准层高:">${estatePo.uplinkInfo.businessFloorAll}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="标准层面积:">${estatePo.uplinkInfo.floorArea}</el-form-item></el-col>
                                        </el-row>
                                        <el-row>
                                            <el-col :span="24">
                                                <el-form-item label="备注:">
                                                   <span style="font-size: 12px">
                                                       ${estatePo.estateDESC}
                                                   </span>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                    </el-form>
                                </el-tab-pane>
                                <el-tab-pane label="栋座信息" name="dzxx">
                                    <el-table :data="tableBuildingData" stripe style="width: 100%" size="mini">
                                        <el-table-column prop="buildingName" label="栋座名称">
                                            <template slot-scope="scope">
                                                <el-button type="text" size="mini" @click="searchBuildingFloor(scope.row.buildingID,scope.row.buildingName)">
                                                    {{scope.row.buildingName}}
                                                </el-button>
                                            </template>
                                        </el-table-column>
                                        <el-table-column prop="propertyUsagesStr" label="物业用途"></el-table-column>
                                        <el-table-column prop="totalFloors" label="总层数"></el-table-column>
                                        <el-table-column label="梯/户">
                                            <template slot-scope="scope">
                                                {{scope.row.elevatorNumber}} 梯 {{scope.row.elevatorRoomNumber}} 户
                                            </template>
                                        </el-table-column>
                                        <el-table-column prop="completeYear" label="竣工年代"></el-table-column>
                                        <el-table-column prop="stairTypeName" label="楼梯类型"></el-table-column>
                                        <el-table-column prop="airConditioningOpenTime" label="空调开放时间"></el-table-column>
                                        <el-table-column prop="airFeeDesc" label="空调加班费"></el-table-column>
                                        <el-table-column prop="roomNumber" label="房间"></el-table-column>
                                        <el-table-column label="对口学校">
                                            <template slot-scope="scope">
                                                <div v-for="(val,index) in scope.row.buildingSchools" :key="index">
                                                    <div>{{val.schoolName+'\n'}}</div>
                                                </div>
                                            </template>
                                        </el-table-column>
                                        <el-table-column fixed="right" label="操作" width="100">
                                            <template slot-scope="scope">
                                                <el-button type="text" size="mini" @click="editBuildingInfo(scope.row.buildingID)">编辑</el-button>
                                            </template>
                                        </el-table-column>
                                    </el-table>
                                    <el-footer style="text-align: center;margin-top: 10px">
                                        <!-- 分页 -->
                                        <el-pagination
                                                background
                                                @size-change="handleSizeBuildingChange"
                                                @current-change="handleCurrentBuildingChange"
                                                :current-page="currentPage"
                                                :page-sizes="[5, 10]"
                                                :page-size="pageSize"
                                                layout="total, sizes, prev, pager, next, jumper"
                                                :total="buildingPoTotal">
                                        </el-pagination>
                                    </el-footer>
                                </el-tab-pane>
                                <el-tab-pane label="周边配套" name="zbpt">周边配套</el-tab-pane>
                                <el-tab-pane label="学校信息" name="school">
                                    <user-list v-if="activeName === 'school'" />
                                    <el-button size="mini" @click="estateSchoolVisible = true">新增对口学校</el-button>
                                    <el-descriptions v-for="school in schoolData" :key="school.schoolID" :title=school.schoolTypeName direction="vertical" :column="8" border size="mini" style="margin-top: 15px">
                                        <el-descriptions-item label="学校名称">{{ school.schoolName }}</el-descriptions-item>
                                        <el-descriptions-item label="学校等级">{{ school.schoolGradeName }}</el-descriptions-item>
                                        <el-descriptions-item label="公/私">{{ school.schoolPropertyName }}</el-descriptions-item>
                                        <el-descriptions-item label="特色标签">{{ school.featureLabel }}</el-descriptions-item>
                                        <el-descriptions-item label="入学积分">{{ school.enrollmentScore }}</el-descriptions-item>
                                        <el-descriptions-item label="招生简章">查看</el-descriptions-item>
                                        <el-descriptions-item label="学校地址">{{ school.schoolAddress }}</el-descriptions-item>
                                        <el-descriptions-item label="操作">
                                            <el-button type="text" size="mini" @click="deleteEstateSchool(school.schoolID)">删除</el-button>
                                        </el-descriptions-item>
                                    </el-descriptions>
                                </el-tab-pane>
                                <el-tab-pane label="楼盘图片" name="lptp">
                                    <el-row type="flex">
                                        <el-col :span="20">
                                            <el-button size="mini" type="danger" plain @click="searchEstateImgApi">小区图</el-button>
                                            <el-button size="mini" type="danger" plain @click="searchHouseTypeImgApi">户型图</el-button>
                                        </el-col>
                                        <el-col :span="2">
                                            <el-upload
                                                    action
                                                    multiple
                                                    :http-request="httpImageRequest"
                                                    :before-upload="beforeImageUpload">
                                                <el-button size="mini">上传户型图</el-button>
                                            </el-upload>
                                        </el-col>
                                        <el-col :span="2">
                                            <el-upload
                                                    action
                                                    multiple
                                                    :http-request="httpImageRequest1"
                                                    :before-upload="beforeImageUpload">
                                                <el-button size="mini">上传小区图</el-button>
                                            </el-upload>
                                        </el-col>
                                    </el-row>
                                    <el-row class="indexListBoxRow">
                                        <el-col class="indexList_box" v-for="(item,index) in estateImages"
                                                :key="item.estateImgID"
                                                :class="{ lastLine: (index + 1) % 5 == 0 }">
                                        <div>
                                            <el-image style="width: 100px; height: 100px"
                                                      :src="item.imgPath"
                                                      :preview-src-list="srcList">
                                            </el-image>
                                        </div>
                                        </el-col>
                                    </el-row>
                                </el-tab-pane>
                                <el-tab-pane label="楼书" name="ls">
                                    <el-upload
                                            action
                                            :http-request="httpRequest"
                                            :before-upload="beforeFileUpload"
                                            accept="application/pdf">
                                        <el-button slot="trigger" size="small" type="primary">上传文件</el-button>
                                        <span style="font-size: 12px;color: #F56C6C">（说明：只能上传pdf文件，不超过6M）</span>
                                    </el-upload>
                                    <div style="margin-top: 15px">
                                        <el-table fit :data="tableEstateFileData" style="width: 100%">
                                            <el-table-column prop="EstateFileID" label="楼盘文书编号" width="180"></el-table-column>
                                            <el-table-column prop="fileTitle" label="文件名称" width="180"></el-table-column>
                                            <el-table-column prop="filePath" label="文件地址"></el-table-column>
                                            <el-table-column fixed="right" label="操作" width="100">
                                                <template slot-scope="scope">
                                                    <el-button @click="deleteEstateFile(scope.row.EstateFileID)" type="text" size="small">删除</el-button>
                                                </template>
                                            </el-table-column>
                                        </el-table>
                                    </div>
                                </el-tab-pane>
                                <el-tab-pane label="楼盘优势" name="lpys">楼盘优势</el-tab-pane>
                            </el-tabs>
                        </div>
                        <el-dialog :title="buildingForm.buildingName" :visible.sync="buildingInfoVisible">
                            <el-form :model="buildingForm" :ref="buildingForm">
                                <el-form-item label="栋座产证名" :label-width="formLabelWidth">
                                    <el-input v-model="buildingForm.certName"></el-input>
                                </el-form-item>
                                <el-form-item label="楼梯类型" :label-width="formLabelWidth">
                                    <el-select v-model="buildingForm.stairType" placeholder="请选择">
                                        <el-option
                                                v-for="item in stairTypes"
                                                :key="item.itemID"
                                                :label="item.itemName"
                                                :value="item.itemID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>
                                <el-form-item label="建筑类型" :label-width="formLabelWidth">
                                    <el-select v-model="buildingForm.architectureType" placeholder="请选择">
                                        <el-option
                                                v-for="item in architectureTypes"
                                                :key="item.itemID"
                                                :label="item.itemName"
                                                :value="item.itemID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>
                                <el-form-item label="经度" :label-width="formLabelWidth">
                                    <el-input v-model="buildingForm.longitudes"></el-input>
                                </el-form-item>
                                <el-form-item label="纬度" :label-width="formLabelWidth">
                                    <el-input v-model="buildingForm.latitudes"></el-input>
                                    <el-link type="danger" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取坐标</el-link>
                                </el-form-item>
                                <el-form-item label="对口学校" :label-width="formLabelWidth">
                                    <el-select
                                            v-model="buildingForm.buildingSchoolIds"
                                            multiple
                                            filterable
                                            remote
                                            reserve-keyword
                                            placeholder="请输入对口学校"
                                            :remote-method="remoteBuildingSchoolMethod"
                                            :loading="buildingLoading">
                                        <el-option
                                                v-for="buildingSchool in buildingSchoolOptions"
                                                :key="buildingSchool.schoolID"
                                                :label="buildingSchool.schoolName"
                                                :value="buildingSchool.schoolID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>
                            </el-form>
                            <div slot="footer" style="text-align: center">
                                <el-button @click="buildingInfoVisible = false">取消</el-button>
                                <el-button type="danger" @click="updateBuilding(buildingForm)">确定</el-button>
                            </div>
                        </el-dialog>
                        <el-dialog :title="buildingForm.buildingName" :visible.sync="buildingDetailInfoVisible" width="70%">
                            <el-table :data="tableBuildingDetailData" stripe style="width: 100%" size="mini">
                                <el-table-column prop="floorName" label="楼层"></el-table-column>
                                <el-table-column prop="PropertyUsageStr" label="物业用途"></el-table-column>
                                <el-table-column prop="floorDESC" label="描述"></el-table-column>
                                <el-table-column label="梯/户">
                                    <template slot-scope="scope">
                                        {{scope.row.elevatorNumber}} 梯 {{scope.row.elevatorRoomNumber}} 户
                                    </template>
                                </el-table-column>
                                <el-table-column prop="propertyManagementFeeDesc" label="管理费"></el-table-column>
                                <el-table-column prop="floorHight" label="层高"></el-table-column>
                                <el-table-column prop="propertyRightYears" label="产权年限"></el-table-column>
                                <el-table-column prop="waterType" label="用水类型"></el-table-column>
                                <el-table-column prop="electricityType" label="用电类型"></el-table-column>
                                <el-table-column prop="airConditioningOpenTimeStr" label="空调开放时间"></el-table-column>
                                <el-table-column prop="airFeeDescStr" label="空调加班费"></el-table-column>
                                <el-table-column fixed="right" label="操作" width="100">
                                    <template slot-scope="scope">
                                        <el-button type="text" size="mini" @click="editBuildingFloor(scope.row.floorID)">编辑</el-button>
<%--                                        <el-button type="text" size="mini" @click="deleteBuildingFloor(scope.row.buildingID,scope.row.floorID)">删除</el-button>--%>
                                    </template>
                                </el-table-column>
                            </el-table>
                        </el-dialog>
                        <el-dialog :title='buildingFloorForm.floorName + "层"' :visible.sync="buildingFloorInfoVisible">
                            <el-form :model="buildingFloorForm" :ref="buildingFloorForm" label-position="top">
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="产权年限" label-width="formLabelWidth">
                                            <el-input v-model="buildingFloorForm.propertyRightYears" style="width: 70%"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="层高" label-width="formLabelWidth">
                                            <el-input v-model="buildingFloorForm.floorHight" style="width: 70%"></el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="用水类型" label-width="formLabelWidth">
                                            <el-select v-model="buildingFloorForm.waterType" placeholder="请选择">
                                                <el-option label="民水" value="民水"></el-option>
                                                <el-option label="商水" value="商水"></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="用电类型" label-width="formLabelWidth">
                                            <el-select v-model="buildingFloorForm.electricityType" placeholder="请选择">
                                                <el-option label="民电" value="民电"></el-option>
                                                <el-option label="商电" value="商电"></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="管理费" label-width="formLabelWidth">
                                            <el-input v-model="buildingFloorForm.propertyManagementFeeDesc" style="width: 70%"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="梯户数" label-width="formLabelWidth">
                                            <el-input v-model="buildingFloorForm.elevatorNumber" style="width: 35%">
                                                <template slot="append">梯</template>
                                            </el-input>
                                            <el-input v-model="buildingFloorForm.elevatorRoomNumber" style="width: 35%">
                                                <template slot="append">户</template>
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="空调开放时间" label-width="formLabelWidth">
                                            <el-input v-model="buildingFloorForm.airConditioningOpenTime" style="width: 70%"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="空调加班费" label-width="formLabelWidth">
                                            <el-input v-model="buildingFloorForm.airFeeDesc" style="width: 70%"></el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                            </el-form>
                            <div slot="footer" style="text-align: center">
                                <el-button @click="buildingFloorInfoVisible = false">取消</el-button>
                                <el-button type="danger" @click="updateBuildingFloor(buildingFloorForm)">确定</el-button>
                            </div>
                        </el-dialog>
                        <el-dialog title="绑定对口学校" :visible.sync="estateSchoolVisible">
                            <el-form :model="schoolForm">
                                <el-form-item label="学校信息" :label-width="formLabelWidth">
                                    <el-select
                                            v-model="schoolForm.schoolID"
                                            multiple
                                            filterable
                                            remote
                                            reserve-keyword
                                            placeholder="请输入对口学校"
                                            :remote-method="remoteSchoolMethod"
                                            :loading="loading" style="width: 300px">
                                        <el-option
                                                v-for="school in estateSchools"
                                                :key="school.schoolID"
                                                :label="school.schoolName"
                                                :value="school.schoolID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>
                            </el-form>
                            <div slot="footer" class="dialog-footer">
                                <el-button @click="estateSchoolVisible = false" size="mini">取 消</el-button>
                                <el-button type="danger" @click="addEstateSchool(schoolForm.schoolID)" size="mini">确 定</el-button>
                            </div>
                        </el-dialog>
                    </div>
                </el-main>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<script>
    new Vue({
        el: '#estateDetail',
        data() {
            return {
                buildingLoading: false,
                loading: false,
                estateId: 0,
                formLabelWidth: '100px',
                buildingInfoVisible: false,
                buildingDetailInfoVisible: false,
                buildingFloorInfoVisible: false,
                estateSchoolVisible: false,
                currentPage: 1,  // 当前页码
                pageSize: 5,  // 每页显示的行数
                buildingPoTotal: 0,
                activeName: 'first',
                pickedIndex: 1,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '操作日志', '回收站'],
                estateImages: [],
                architectureTypes: [], // 建筑类型
                stairTypes: [],
                estateSchools: [],
                buildingSchoolOptions: [],
                estateFileFrom: {
                    estateFileID: '',
                    estateID: '',
                    fileDesc: '',
                    filePath: '',
                    fileTitle: ''
                },
                houseTypeImgFrom: {
                    houseTypeImgID: '',
                    estateID: '',
                    houseTypeName: '',
                    imgPath: ''
                },
                estateImgFrom: {
                    estateImgID: '',
                    estateID: '',
                    imgTitle: '',
                    imgPath: ''
                },
                schoolForm: {
                    schoolID: '',
                    schoolName: '',
                },
                buildingForm: {
                    architecturalStructure:'',
                    architectureType: '',
                    basementFloor: '',
                    buildingArea: '',
                    buildingID: '',
                    buildingName: '',
                    buildingNameFirstPY: '',
                    buildingNameFullPY: '',
                    buildingPeerCompanyEstates: '',
                    buildingSchools: [],
                    buildingSchoolIds: [],
                    buildingType: '',
                    certName: '',
                    certNameFirstPY: '',
                    completeYear: '',
                    dataSource: '',
                    denyAdd:'',
                    denyDelete: '',
                    denyUpdate: '',
                    denyUpdateFloor: '',
                    electricityType: '',
                    elevatorNumber: '',
                    elevatorRoomNumber: '',
                    estateBusinessType: '',
                    estateID: '',
                    floorHeightType: '',
                    heatingType: '',
                    isDelete: '',
                    isInheritUpdate: '',
                    isPublicHouse: '',
                    isRecycleBin: '',
                    latitudes: '',
                    longitudes: '',
                    ownHouseType: '',
                    propertyManagementFee: '',
                    propertyManagementFeeDesc: '',
                    propertyRightYears: '',
                    propertyUsages: '',
                    roomNoRule: '',
                    roomNumber: '',
                    schoolIds: '',
                    sequence: '',
                    stairType: '',
                    startFloor: '',
                    totalFloors: '',
                    unitNumber: '',
                    uplinkInfo: '',
                    waterType: ''
                },
                buildingFloorForm: {
                    floorID: '',
                    buildingID: '',
                    floorName: '',
                    noPublic: '',
                    isOnlyRent: '',
                    propertyUsage: '',
                    roomNoRule: '',
                    floorArea: '',
                    floorDESC: '',
                    propertyRightYears: '',
                    estateBusinessType: '',
                    floorHight: '',
                    mappingFloorID: '',
                    waterType: '',
                    electricityType: '',
                    propertyManagementFeeDesc: '',
                    elevatorNumber: '',
                    elevatorRoomNumber: '',
                    airConditioningOpenTime: '',
                    airFeeDesc: ''
                },
                tableEstateFileData: [],
                tableBuildingData: [],
                tableBuildingDetailData: [],
                schoolData: [],
                srcList: [],
                fileList: [],
            }
        },

        mounted() {
            this.searchArchitectureType();
            this.searchStairType();
        },

        methods: {
            // 根据楼盘id获取小区图 栋座图
            searchEstateImgApi() {
                let datas = {
                    estateId: this.estateId ,
                }
                const url = '/estateManage/getEstateImg';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                           this.estateImages = data.result;
                           if(data.result.length > 0) {
                               data.result.forEach((item,index) =>{
                                   this.srcList.push(item.imgPath);
                               })
                           }
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            searchHouseTypeImgApi() {
                let datas = {
                    estateId: this.estateId ,
                }
                const url = '/estateManage/getHouseTypeImg';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.estateImages = data.result;
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            httpImageRequest(param) {
                this.uploadImage(param)
            },
            httpImageRequest1(param) {
                this.uploadImage1(param)
            },
            httpRequest(param) {
                this.uploadFile(param)
            },

            uploadChange() { // 选取了图片就进行上传
                this.$refs.upload.submit()
            },
            uploadImage(data) {
                let params = new FormData()
                params.append('file', data.file)
                this.houseTypeImgFrom.houseTypeName = data.file.name;
                axios.post('/common/uploadImg', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.estateId = this.$refs.estateID.value;
                            this.houseTypeImgFrom.estateID = this.estateId;
                            this.houseTypeImgFrom.imgPath = data.result.fileUrl;
                            this.addSingleHouseTypeImg(this.houseTypeImgFrom);
                        }
                    }
                ).catch(
                    response => {
                        alert('接口请求失败');
                    },
                )
            },
            uploadImage1(data) {
                let params = new FormData()
                params.append('file', data.file)
                this.estateImgFrom.imgTitle = data.file.name;
                axios.post('/common/uploadImg', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.estateId = this.$refs.estateID.value;
                            this.estateImgFrom.estateID = this.estateId;
                            this.estateImgFrom.imgPath = data.result.fileUrl;
                            this.addEstateImg(this.estateImgFrom);
                        }
                    }
                ).catch(
                    response => {
                        alert('接口请求失败');
                    },
                )
            },
            // 上传文件异步方法
            uploadFile(data) {
                let params = new FormData()
                params.append('file', data.file)
                this.estateFileFrom.fileTitle = data.file.name;
                axios.post('/common/uploadFile', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.estateId = this.$refs.estateID.value;
                            this.estateFileFrom.estateID = this.estateId;
                            this.estateFileFrom.filePath = data.result.fileUrl;
                            this.addEstateFile(this.estateFileFrom);
                        }
                    }
                ).catch(
                    response => {
                        alert('接口请求失败');
                    },
                )
            },
            addSingleHouseTypeImg(formName) {
                let datas = {
                    houseTypeImg:{
                        estateID: formName.estateID,
                        imgPath: formName.imgPath,
                        houseTypeName: formName.houseTypeName
                    }
                }
                const url = '/estateManage/addSingleHouseTypeImg';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        if (result) {
                            this.$message({
                                message: '上传成功',
                                type: 'success',
                                duration: 800,
                                onClose:()=> {
                                    this.searchHouseTypeImgApi();
                                }
                            });
                        } else {
                            this.$message.error(result.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            addSingleHouseTypeImg(formName) {
                let datas = {
                    houseTypeImg:{
                        estateID: formName.estateID,
                        imgPath: formName.imgPath,
                        houseTypeName: formName.houseTypeName
                    }
                }
                const url = '/estateManage/addSingleHouseTypeImg';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        if (result) {
                            this.$message({
                                message: '上传成功',
                                type: 'success',
                                duration: 800,
                                onClose:()=> {
                                    this.searchHouseTypeImgApi();
                                }
                            });
                        } else {
                            this.$message.error(result.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            addEstateImg(formName) {
                let datas = {
                    estateId: formName.estateID,
                    estateImgs: [
                        {
                            imgTitle: formName.imgTitle,
                            imgPath: formName.imgPath,
                            estateID: formName.estateID,
                        }
                    ]
                }
                const url = '/estateManage/addEstateImg';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        if (result) {
                            this.$message({
                                message: '上传成功',
                                type: 'success',
                                duration: 800,
                                onClose:()=> {
                                    this.searchEstateImgApi();
                                }
                            });
                        } else {
                            this.$message.error(result.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            // 保存上次楼书文件接口
            addEstateFile(formName) {
                let datas = {
                    estateFilePo:{
                        estateID: formName.estateID,
                        filePath: formName.filePath,
                        fileTitle: formName.fileTitle
                    }
                }
                const url = '/estateManage/addEstateFile';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        if (result) {
                            this.$message({
                                message: '上传成功',
                                type: 'success',
                                duration: 800,
                                onClose:()=> {
                                    this.searchLsApi();
                                }
                            });
                        } else {
                            this.$message.error(result.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            deleteEstateFile(estateFileID) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        estateFileID: estateFileID
                    }
                    const url = '/estateManage/deleteEstateFile';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result) {
                                this.$message({
                                    message: '删除成功',
                                    type: 'success',
                                    duration: 800,
                                    onClose:()=> {
                                        this.searchLsApi();
                                    }
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },

            beforeImageUpload(file) {
                // 上传了图片前的校验
                const isLt1M = file.size / 1024 / 1024 < 1
                if (!isLt1M) {
                    this.$message.error('上传的图片大小不能超过 1MB!')
                }
                // const isSize = new Promise(function(resolve, reject) {
                //     const width = 800
                //     const height = 800
                //     const _URL = window.URL || window.webkitURL
                //     const img = new Image()
                //     img.onload = function() {
                //         const valid = img.width >= width && img.height >= height
                //         valid ? resolve() : reject()
                //     }
                //     img.src = _URL.createObjectURL(file)
                // }).then(() => {
                //     this.hideUpload = false
                //     if (this.$refs.upload.uploadFiles.length > 1) this.$refs.upload.uploadFiles.splice(0, 1)
                //     return file
                // }, () => {
                //     this.$message.error('上传的图片尺寸应不小于800*800px')
                //     return Promise.reject()
                // })
                return isLt1M // && isSize
            },

            updateBuilding:function (formName) {
                let datas = {
                    model: {
                        architecturalStructure: formName.architecturalStructure,
                        architectureType: formName.architectureType,
                        basementFloor: formName.basementFloor,
                        buildingArea: formName.buildingArea,
                        buildingID: formName.buildingID,
                        buildingName: formName.buildingName,
                        buildingNameFirstPY: formName.buildingNameFirstPY,
                        buildingNameFullPY: formName.buildingNameFullPY,
                        buildingPeerCompanyEstates: formName.buildingPeerCompanyEstates,
                        buildingSchools: formName.buildingSchools,
                        buildingType: formName.buildingType,
                        certName: formName.certName,
                        certNameFirstPY: formName.certNameFirstPY,
                        completeYear: formName.completeYear,
                        dataSource: formName.dataSource,
                        denyAdd: formName.denyAdd,
                        denyDelete: formName.denyDelete,
                        denyUpdate: formName.denyUpdate,
                        denyUpdateFloor: formName.denyUpdateFloor,
                        electricityType: formName.electricityType,
                        elevatorNumber: formName.elevatorNumber,
                        elevatorRoomNumber: formName.elevatorRoomNumber,
                        estateBusinessType: formName.estateBusinessType,
                        estateID: formName.estateID,
                        floorHeightType: formName.floorHeightType,
                        heatingType: formName.heatingType,
                        isDelete: formName.isDelete,
                        isInheritUpdate: formName.isInheritUpdate,
                        isPublicHouse: formName.isPublicHouse,
                        isRecycleBin: formName.isRecycleBin,
                        latitudes: formName.latitudes,
                        longitudes: formName.longitudes,
                        ownHouseType: formName.ownHouseType,
                        propertyManagementFee: formName.propertyManagementFee,
                        propertyManagementFeeDesc: formName.propertyManagementFeeDesc,
                        propertyRightYears: formName.propertyRightYears,
                        propertyUsages: formName.propertyUsages,
                        roomNoRule: formName.roomNoRule,
                        roomNumber: formName.roomNumber,
                        schoolIds: formName.buildingSchoolIds,
                        sequence: formName.sequence,
                        stairType: formName.stairType,
                        startFloor: formName.startFloor,
                        totalFloors: formName.totalFloors,
                        unitNumber: formName.unitNumber,
                        uplinkInfo: formName.uplinkInfo,
                        waterType: formName.waterType
                    }
                }
                const url = '/estateManage/editBuilding';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        if (result == 1) {
                            this.$message({
                                type: 'success',
                                message: '修改成功!',
                                duration: 800,
                                onClose:()=> {
                                    this.buildingInfoVisible = false;
                                    this.searchBuildingApi();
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
            },
            editBuildingFloor:function (floorId) {
                this.buildingFloorInfoVisible = true;
                let datas = {
                    floorId: floorId
                }
                const url = '/estateframe/building/floor/detail';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.buildingFloorForm = result;
                    }
                ).catch(
                    response => {
                        alert('接口请求失败');
                    },
                );
            },
            updateBuildingFloor:function (formName) {
                let datas = {
                    model: {
                        floorID: formName.floorID,
                        buildingID: formName.buildingID,
                        floorName: formName.floorName,
                        propertyRightYears: formName.propertyRightYears,
                        estateBusinessType: formName.estateBusinessType,
                        floorHight: formName.floorHight,
                        mappingFloorID: formName.mappingFloorID,
                        waterType: formName.waterType,
                        electricityType: formName.electricityType,
                        propertyManagementFeeDesc: formName.propertyManagementFeeDesc,
                        elevatorNumber: formName.elevatorNumber,
                        elevatorRoomNumber: formName.elevatorRoomNumber,
                        airConditioningOpenTime: formName.airConditioningOpenTime,
                        airFeeDesc: formName.airFeeDesc,
                        noPublic: formName.noPublic,
                        isOnlyRent: formName.isOnlyRent,
                        propertyUsage: formName.propertyUsage,
                        roomNoRule: formName.roomNoRule,
                        floorArea: formName.floorArea,
                        floorDESC: formName.floorDESC,
                    }
                }
                const url = '/estateframe/building/floor/detail/edit';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        if (result == 1) {
                            this.$message({
                                type: 'success',
                                message: '修改成功!',
                                duration: 800,
                                onClose:()=> {
                                    this.buildingFloorInfoVisible = false;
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
            },
            deleteBuildingFloor: function (buildingId, floorId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        buildingID: buildingId,
                        floorIds: [floorId]
                    }
                    const url = '/estateframe/building/floor/delete';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == 1) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=> {
                                        this.buildingDetailInfoVisible = false;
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
            editBuildingInfo: function (buildingId) {
                this.buildingInfoVisible = true;
                let datas = {
                    buildingId: buildingId
                }
                const url = '/estateManage/getBuildingById';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data;
                        this.buildingForm = result.result;
                        let buildingSchools = result.result.buildingSchools;
                        let buildingSchoolIds = [];
                        if (buildingSchools.length > 0) {
                            this.buildingSchoolOptions = buildingSchools;
                            buildingSchools.forEach((item,index) =>{
                                buildingSchoolIds.push(item.schoolID);
                            })
                            this.buildingForm.buildingSchoolIds = buildingSchoolIds;
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            searchBuildingFloor: function (buildingId, buildingName) {
                this.buildingDetailInfoVisible = true;
                let datas = {
                    buildingId: buildingId
                }
                const url = '/estateManage/getBuildingFloorByBuildingId';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.tableBuildingDetailData = result;
                        this.buildingForm.buildingName = buildingName;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            deleteEstateSchool: function (schoolId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        estateId:  this.estateId,
                        schoolIds: [schoolId]
                    }
                    const url = '/estateManage/deleteEstateSchool';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == 1) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=> {
                                        this.buildingDetailInfoVisible = false;
                                        this.searchEstateSchoolApi();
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
            handleClick(tab, event) {
                this.activeName = tab.name;
                switch (this.activeName) {
                    case 'dzxx':
                        this.estateId = this.$refs.estateID.value;
                        this.searchBuildingApi();
                        break;
                    case 'school':
                        this.estateId = this.$refs.estateID.value;
                        this.searchEstateSchoolApi();
                        break;
                    case 'ls':
                        this.estateId = this.$refs.estateID.value;
                        this.searchLsApi();
                        break;
                    case 'lptp':
                        this.estateId = this.$refs.estateID.value;
                        break;
                }
            },

            searchBuildingApi() {
                let datas = {
                    estateID: this.estateId,
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,

                }
                const url = '/estateManage/searchBuilding';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.tableBuildingData = result.list;
                        this.buildingPoTotal = result.total;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            searchEstateSchoolApi() {
                let datas = {
                    estateId: this.estateId ,
                }
                const url = '/estateManage/getEstateSchoolByEstateId';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.schoolData = result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            searchLsApi() {
                let datas = {
                    estateID: this.estateId ,
                }
                const url = '/estateManage/getEstateFileByEstateId';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.tableEstateFileData = result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            //建筑类型
            searchArchitectureType() {
                let datas = {
                    enumId: 17,
                    isShow: true
                }
                const url = '/dictionaryManage/enum/searchEnumItem';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        this.architectureTypes = data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            //楼梯类型
            searchStairType() {
                let datas = {
                    enumId: 15,
                    isShow: true
                }
                const url = '/dictionaryManage/enum/searchEnumItem';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        this.stairTypes = data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            addEstateSchool: function(schoolId) {
                let datas = {
                    estateId: this.estateId,
                    schoolIds: schoolId
                }
                const url = '/estateManage/addEstateSchool';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        if (result) {
                            this.$message({
                                type: 'success',
                                message: '新增成功!',
                                duration: 800,
                                onClose:()=> {
                                    this.estateSchoolVisible = false;
                                    this.searchEstateSchoolApi();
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
                        this.$message.error('请求失败');
                    },
                );
            },
            //学校信息 下拉使用，只显示20条
            remoteSchoolMethod(query) {
                if (query !== '') {
                    this.loading = true;
                    setTimeout(() => {
                        this.loading = false;
                        let datas = {
                            schoolNameMatch: query,
                            pageIndex: 1,
                            pageSize: 20
                        }
                        const url = '/estateManage/searchSchool';
                        axios.post(url, datas).then(
                            response => {
                                const data = response.data;
                                this.estateSchools = data.result.list;
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            },
                        );
                    }, 200);
                } else {
                    this.estateSchools = [];
                }
            },
            remoteBuildingSchoolMethod(query) {
                if (query !== '') {
                    this.buildingLoading = true;
                    setTimeout(() => {
                        this.buildingLoading = false;
                        let datas = {
                            schoolNameMatch: query,
                            pageIndex: 1,
                            pageSize: 20
                        }
                        const url = '/estateManage/searchSchool';
                        axios.post(url, datas).then(
                            response => {
                                const data = response.data;
                                this.buildingSchoolOptions = data.result.list;
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            },
                        );
                    }, 200);
                } else {
                    this.buildingSchoolOptions = [];
                }
            },
            handleSizeBuildingChange: function (size) {
                this.pageSize = size
                console.log(this.pageSize) // 每页下拉显示数据
                this.searchBuildingApi();
            },
            handleCurrentBuildingChange: function (currentPage) {
                this.currentPage = currentPage
                console.log(this.currentPage) // 点击第几页
                this.searchBuildingApi();
            },
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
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

            beforeFileUpload(file) {
                const isLt6M = file.size / 1024 / 1024 <= 6
                if (!isLt6M) {
                    this.$message.error('上传文件大小不能超过 6MB!');
                }
                return isLt6M
            },
            handleRemove(file, fileList) {
                console.log(file, fileList);
            },
        },
    })
</script>

</html>