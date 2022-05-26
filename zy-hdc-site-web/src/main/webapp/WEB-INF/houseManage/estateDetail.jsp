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
                        <div class="app-main-head">
                            <el-descriptions title="${estatePo.estateName}">
                                <el-descriptions-item label="楼盘地址">${estatePo.districtName}-${estatePo.gscopeName} / ${estatePo.detailAddress}</el-descriptions-item>
                                <el-descriptions-item label="楼盘编号">${estatePo.estateCode}</el-descriptions-item>
                            </el-descriptions>
                        </div>
                        <div class="app-main-middle">
                            <div class="sampleImg"><img src="/static/img/sampleImg.png"></div>
                            <div class="middle-font">
                                <div class="middle-one">
                                    <div>楼盘产证名：${estatePo.estateName}</div>
                                    <div>首字母缩写：${estatePo.estateNameFirstPY}</div>
                                    <div>总户数：${estatePo.propertyNumber}</div>
                                    <div>房号规则：${estatePo.roomNoRule}</div>
                                    <div>行家对应：中海康城</div>
                                </div>
                                <div class="middle-two">
                                    <div>官网名称：${estatePo.estateWebName}</div>
                                    <div>板块：${estatePo.gscopeName}</div>
                                    <div>宗地号：${estatePo.landNumber}</div>
                                    <div>竣工年代：${estatePo.completedYear}</div>
                                </div>
                                <div class="middle-three">
                                    <div>官网城区：龙岗</div>
                                    <div>所属大盘：${estatePo.estateName}</div>
                                    <div>物业用途：住宅、写字楼、商铺</div>
                                    <div>指导均价：22345元/平</div>
                                </div>
                            </div>
                            <div class="line"></div>
                            <div class="middle-bottom">
                                <div class="title-one">端口房源对应名称</div>
                                <div class="title-two">
                                    <p>新浪：${estatePo.estateName}</p>
                                    <div>搜房：${estatePo.estateName}</div>
                                    <div>安居客：${estatePo.estateName}</div>
                                </div>
                                <!-- 所有的按钮 -->
                                <div>
                                    <el-tag type="info">官网显示</el-tag>
                                    <el-tag type="warning">只租不售</el-tag>
                                    <el-tag type="info">禁止放盘</el-tag>
                                    <el-tag type="info">小区图锁定</el-tag>
                                </div>
                            </div>
                        </div>

                        <div class="app-main-middle">
                            <el-tabs v-model="activeName" @tab-click="handleClick">
                                <el-tab-pane label="概况信息" name="first">
                                    <el-form style="font-size: 12px;">
                                        <el-row :gutter="10" style="float: right"><el-button type="danger" size="mini" @click="">编辑</el-button></el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="建筑类型:">${estatePo.architectureType}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="建筑结构:">${estatePo.architecturalStructure}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="建筑面积:">${estatePo.buildingArea}平</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="占地面积:">${estatePo.coverArea}平</el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="产证地址:">${estatePo.certAddress}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="产权年限:">${estatePo.propertyRightYears}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="车位数量:">5197</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="停车费:">${estatePo.parkingFee}元/月</el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="开发商:">${estatePo.developer}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="绿化率:">${estatePo.greeningRate}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="容积率:">${estatePo.floorRate}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="经纬度:">114.137165,22.6131</el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="物业公司:">${estatePo.propertyCompany}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="物业电话:">${estatePo.propertyCompanyTel}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="管理费:">${estatePo.propertyManagementFeeDesc}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="供暖类型:">${estatePo.heatingType}</el-form-item></el-col>
                                        </el-row>
                                        <el-row :gutter="10">
                                            <el-col :span="4"><el-form-item label="用水类型:">${estatePo.waterType}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="用电类型:">${estatePo.electricityType}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="燃气:">${estatePo.gasType}</el-form-item></el-col>
                                            <el-col :span="4"><el-form-item label="楼盘概况:">${estatePo.estateDESC}</el-form-item></el-col>
                                        </el-row>
                                    </el-form>
                                </el-tab-pane>
                                <el-tab-pane label="基础设施" name="jjsz">
                                    <div class="tabs-select marginTopTwo">
                                        <div class="tabs-select-one">
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">物业等级：</label>
                                                <p>甲级</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">网络：</label>
                                                <p>---</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">开空调加班费：</label>
                                                <p>---</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">商业总层：</label>
                                                <p>10层</p>
                                            </div>
                                        </div>

                                        <div class="tabs-select-two">
                                            <div class="layui-form-item">
                                                <label class="layui-form-label" >土地用途：</label>
                                                <p>综合体</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">外墙：</label>
                                                <p>---</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">空调计费方式：</label>
                                                <p>计电量</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">标准层高：</label>
                                                <p>31.00米</p>
                                            </div>
                                        </div>

                                        <div class="tabs-select-three">
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">电梯品牌：</label>
                                                <p>铃木</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">空调系统：</label>
                                                <p>---</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label" >空调开放时间：</label>
                                                <p>---</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">标准层面积：</label>
                                                <p>1001.00平</p>
                                            </div>
                                        </div>

                                        <div class="tabs-select-four">
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">电梯数量：</label>
                                                <p>2</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">空调类型：</label>
                                                <p>独立空调</p>
                                            </div>
                                            <div class="layui-form-item">
                                                <label class="layui-form-label">可注册公司：</label>
                                                <p>是</p>
                                            </div>
                                        </div>

                                        <div id="EditButton">
                                            <a href="./1-3 楼盘字段-概况-编辑.html" target="view_window">编辑</a>
                                        </div>

                                    </div>
                                    <div class="layui-form-item">
                                        <p class="remarks">备注：2003批地，2005年竣工，70年产权，小区共8栋947户，管理费3.4元/平，封闭式管理，地下停车位，人车分流，主打户型108/122/137三房，157/168四房，部分顶楼大平面，空中花园，人车分流，绿化很 好，小区内配套齐全，会所，游泳池，健身设施应有尽有周边配套周边配套公交站有下沙站、金域蓝湾站、下沙总站、地铁有7.9.号线下沙站，生活配套：京基KK综合体大型商场。岁宝百货、下沙市场、下沙博 物馆、下沙幼儿园、KFC、麦当劳、博雅幼儿园。</p>
                                    </div>
                                </el-tab-pane>
                                <el-tab-pane label="栋座信息" name="dzxx">栋座信息</el-tab-pane>
                                <el-tab-pane label="周边配套" name="zbpt">周边配套</el-tab-pane>
                                <el-tab-pane label="学校信息" name="school">学校信息</el-tab-pane>
                                <el-tab-pane label="楼盘图片" name="lptp">楼盘图片</el-tab-pane>
                                <el-tab-pane label="楼书" name="ls">楼书</el-tab-pane>
                                <el-tab-pane label="楼盘优势" name="lpys">楼盘优势</el-tab-pane>
                            </el-tabs>
                        </div>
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
                districtID: '',
                lineID: '',
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                tableData: '',
                activeName: 'first',
                pickedIndex: 1,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '回收站'],
            }
        },
        mounted() {

        },
        methods: {
            handleClick(tab, event) {
                console.log(tab, event);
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
                        window.location.href = '/OpearteLog/index'
                        break;
                }
            },
        },
    })
</script>

</html>