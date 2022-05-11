<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>楼盘字典概况</title>
    <!-- 1. 引入vue -->
    <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/vue/dist/vue.js"></script>
    <!-- 2. 引入样式 -->
    <link rel="stylesheet" href="https://unpkg.com/element-ui/lib/theme-chalk/index.css">
    <!-- 3. 引入组件库 -->
    <script src="https://unpkg.com/element-ui/lib/index.js"></script>
    <link rel="stylesheet" type="text/css" href="/static/resource/layui/css/1-2 楼盘字段-概况.css" />
    <link rel="stylesheet" type="text/css" href="/static/resource/layui/css/layui.css" />
    <link rel="stylesheet" href="https://unpkg.com/swiper/swiper-bundle.min.css">
</head>

<body>
<div id="app">
    <el-container>
        <el-header style="height: 30px;">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container style="border: 1px solid #eee">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
               <div class="main">
                   <div class="main-top">
                       <div class="main-title">
                           <div class="font-one"><p>${estatePo.estateName}</p></div>
                           <div class="font-two"><p>【${estatePo.estateName}】</p></div>
                           <!-- 图标 -->
                           <div class="lockBox">
                               <div class="lock">
                                   <img src="/static/img/lock.png">
                               </div>
                           </div>
                           <!-- 优选 -->
                           <div class="YouXuan">
                               优选
                           </div>
                       </div>

                       <div class="title">
                           <div class="one-font">
                               <span>${estatePo.districtName}-${estatePo.gscopeName} / ${estatePo.detailAddress}</span>
                               <span class="loupanNo">楼盘编号：${estatePo.estateCode}</span>
                           </div>
                       </div>
                   </div>
                   <!-- 内容框卡片部分 -->
                   <div class="main-middle">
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
                           <div class="btns">
                               <button>官网显示</button>
                               <button>只租不售</button>
                               <button>禁止放盘</button>
                               <button>小区图锁定</button>
                               <button>小区图锁定</button>
                           </div>
                       </div>
                   </div>
                   <!-- 内容tabs栏部分 -->
                   <div class="main-bottom">
                       <div class="layui-tab layui-tab-brief" lay-filter="docDemoTabBrief">
                           <ul class="layui-tab-title">
                               <li class="layui-this">概况信息</li>
                               <li>基础设施</li>
                               <li>栋座信息</li>
                               <li>周边配套</li>
                               <li>学校信息</li>
                               <li>楼盘图片</li>
                               <li>楼书</li>
                               <li>楼盘优势</li>
                           </ul>
                           <!-- tabs栏下面文字部分 -->
                           <!-- 概况信息 -->
                           <div class="layui-tab-content">
                               <div class="layui-tab-item layui-show">
                                   <div class="fonts">
                                       <div class="fonts-one">
                                           <div>建筑类型：${estatePo.architectureType}</div>
                                           <div>产证地址：${estatePo.certAddress}</div>
                                           <div>开发商：${estatePo.developer}</div>
                                           <div>物业公司：${estatePo.propertyCompany}</div>
                                           <div>用水类型：${estatePo.waterType}</div>
                                       </div>

                                       <div class="fonts-two">
                                           <div>建筑结构：${estatePo.architecturalStructure}</div>
                                           <div>产权年限：${estatePo.propertyRightYears}</div>
                                           <div>绿化率：${estatePo.greeningRate}</div>
                                           <div>物业电话：${estatePo.propertyCompanyTel}</div>
                                           <div>用电类型：${estatePo.electricityType}</div>
                                       </div>

                                       <div class="fonts-three">
                                           <div>建筑面积：${estatePo.buildingArea}平</div>
                                           <div>车位数量：5197</div>
                                           <div>容积率：${estatePo.floorRate}</div>
                                           <div>管理费：${estatePo.propertyManagementFeeDesc}</div>
                                           <div>燃气：${estatePo.gasType}</div>
                                       </div>

                                       <div class="fonts-four">
                                           <div>占地面积：${estatePo.coverArea}平</div>
                                           <div>停车费：${estatePo.parkingFee}元/月</div>
                                           <div>经纬度：114.137165 , 22.6131</div>
                                           <div>供暖类型：${estatePo.heatingType}</div>
                                       </div>
                                       <div class="editButton">
                                           <a href="" target="view_window">编辑</a>
                                       </div>

                                   </div>
                                   <div class="general">
                                       <p>楼盘概况：${estatePo.estateDESC}</p>
                                   </div>
                               </div>
                               <!-- 基础设施 -->
                               <div class="layui-tab-item">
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
                               </div>
                               <!-- 栋座信息 -->
                               <div class="layui-tab-item">
                                   <form class="layui-form" action="">
                                       <div class="batchBtn">
                                           <span class="batchEdit">批量编辑</span>
                                       </div>
                                   </form>
                                   <div class="tableList">
                                       <table class="layui-table" lay-even lay-skin="nob">
                                           <colgroup>
                                               <col width="10">
                                               <col width="130">
                                               <col>
                                           </colgroup>
                                           <thead>
                                           <tr>
                                               <th>
                                                   <input type="checkbox" name="vehicle" value="Bike" />
                                               </th>
                                               <th>栋座名称</th>
                                               <th>物业用途</th>
                                               <th>总层数</th>
                                               <th>梯/户</th>
                                               <th>竣工年代</th>
                                               <th>楼梯类型</th>
                                               <th>禁增</th>
                                               <th>禁删</th>
                                               <th>空调开放时间</th>
                                               <th>空调加班费</th>
                                               <th>房间</th>
                                               <th>对口学校</th>
                                           </tr>
                                           </thead>
                                           <tbody>
                                           <tr>
                                               <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                                               <form class="layui-form" action="">
                                                   <td class="editFloor">15号楼1单元</td>
                                               </form>
                                               <td>住宅、写字楼、底商</td>
                                               <form class="layui-form" action="">
                                                   <td class="sumFloorTwo">20</td>
                                               </form>
                                               <td>2梯/4户</td>
                                               <td>2001</td>
                                               <td>电梯</td>
                                               <td>是</td>
                                               <td>是</td>
                                               <td>9:30-22:00</td>
                                               <td>10</td>
                                               <td>800</td>
                                               <td>某某幼儿园</td>
                                           </tr>
                                           <tr>
                                               <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                                               <form class="layui-form" action="">
                                                   <td class="editFloor">15号楼1单元</td>
                                               </form>
                                               <td>住宅、写字楼、底商</td>
                                               <form class="layui-form" action="">
                                                   <td class="sumFloorTwo">20</td>
                                               </form>
                                               <td>2梯/4户</td>
                                               <td>2001</td>
                                               <td>电梯</td>
                                               <td>是</td>
                                               <td>是</td>
                                               <td>9:30-22:00</td>
                                               <td>10</td>
                                               <td>800</td>
                                               <td>某某幼儿园</td>
                                           </tr>
                                           <tr>
                                               <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                                               <form class="layui-form" action="">
                                                   <td class="editFloor">15号楼1单元</td>
                                               </form>
                                               <td>住宅、写字楼、底商</td>
                                               <form class="layui-form" action="">
                                                   <td class="sumFloorTwo">20</td>
                                               </form>
                                               <td>2梯/4户</td>
                                               <td>2001</td>
                                               <td>电梯</td>
                                               <td>是</td>
                                               <td>是</td>
                                               <td>9:30-22:00</td>
                                               <td>10</td>
                                               <td>800</td>
                                               <td>某某幼儿园</td>
                                           </tr>
                                           <tr>
                                               <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                                               <form class="layui-form" action="">
                                                   <td class="editFloor">15号楼1单元</td>
                                               </form>
                                               <td>住宅、写字楼、底商</td>
                                               <form class="layui-form" action="">
                                                   <td class="sumFloorTwo">20</td>
                                               </form>
                                               <td>2梯/4户</td>
                                               <td>2001</td>
                                               <td>电梯</td>
                                               <td>是</td>
                                               <td>是</td>
                                               <td>9:30-22:00</td>
                                               <td>10</td>
                                               <td>800</td>
                                               <td>某某幼儿园</td>
                                           </tr>
                                           <tr>
                                               <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                                               <form class="layui-form" action="">
                                                   <td class="editFloor">15号楼1单元</td>
                                               </form>
                                               <td>住宅、写字楼、底商</td>
                                               <form class="layui-form" action="">
                                                   <td class="sumFloorTwo">20</td>
                                               </form>
                                               <td>2梯/4户</td>
                                               <td>2001</td>
                                               <td>电梯</td>
                                               <td>是</td>
                                               <td>是</td>
                                               <td>9:30-22:00</td>
                                               <td>10</td>
                                               <td>800</td>
                                               <td>某某幼儿园</td>
                                           </tr>
                                           <tr>
                                               <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                                               <form class="layui-form" action="">
                                                   <td class="editFloor">15号楼1单元</td>
                                               </form>
                                               <td>住宅、写字楼、底商</td>
                                               <form class="layui-form" action="">
                                                   <td class="sumFloorTwo">20</td>
                                               </form>
                                               <td>2梯/4户</td>
                                               <td>2001</td>
                                               <td>电梯</td>
                                               <td>是</td>
                                               <td>是</td>
                                               <td>9:30-22:00</td>
                                               <td>10</td>
                                               <td>800</td>
                                               <td>某某幼儿园</td>
                                           </tr>
                                           <tr>
                                               <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                                               <form class="layui-form" action="">
                                                   <td class="editFloor">15号楼1单元</td>
                                               </form>
                                               <td>住宅、写字楼、底商</td>
                                               <form class="layui-form" action="">
                                                   <td class="sumFloorTwo">20</td>
                                               </form>
                                               <td>2梯/4户</td>
                                               <td>2001</td>
                                               <td>电梯</td>
                                               <td>是</td>
                                               <td>是</td>
                                               <td>9:30-22:00</td>
                                               <td>10</td>
                                               <td>800</td>
                                               <td>某某幼儿园</td>
                                           </tr>
                                           </tbody>
                                       </table>
                                   </div>
                                   <!-- 分页 -->
                                   <div class="laypage">
                                       <div id="page">

                                       </div>
                                   </div>
                               </div>
                               <!-- 周边配套 -->
                               <div class="layui-tab-item">周边配套内容

                               </div>
                               <!-- 学校信息 -->
                               <div class="layui-tab-item">
                                   <div class="addSchool">
                                       <p>新增对口学校</p>
                                   </div>
                                   <div class="schoolInfo">
                                       <div class="schoolInfo-one">
                                           <p>对口幼儿园</p>
                                           <table class="layui-table" lay-even lay-skin="nob">
                                               <colgroup>
                                                   <col width="200">
                                                   <col width="300">
                                                   <col>
                                               </colgroup>
                                               <thead>
                                               <tr>
                                                   <th>学校名称</th>
                                                   <th>公/私</th>
                                                   <th>更新时间</th>
                                                   <th>学校地址</th>
                                               </tr>
                                               </thead>
                                               <tbody>
                                               <td>石岩湖学校（幼儿园）</td>
                                               <td>公立</td>
                                               <td>2022-2-16 15：17</td>
                                               <td>深圳市宝安区石岩街道青年西路96号</td>
                                               </tr>
                                               <tr>
                                                   <td>石岩湖学校（幼儿园）</td>
                                                   <td>公立</td>
                                                   <td>2022-2-16 15：17</td>
                                                   <td>深圳市宝安区石岩街道青年西路96号</td>
                                               </tr>
                                               </tbody>
                                           </table>
                                       </div>
                                       <div class="schoolInfo-two">
                                           <p>对口小学</p>
                                           <table class="layui-table" lay-even lay-skin="nob">
                                               <colgroup>
                                                   <col width="200">
                                                   <col width="300">
                                                   <col>
                                               </colgroup>
                                               <thead>
                                               <tr>
                                                   <th>学校名称</th>
                                                   <th>学校等级</th>
                                                   <th>特色标签</th>
                                                   <th>入学积分</th>
                                                   <th>招生简介</th>
                                                   <th>学校地址</th>
                                                   <th>操作</th>
                                               </tr>
                                               </thead>
                                               <tbody>
                                               <td>石岩湖学校（幼儿园）</td>
                                               <td>区一级</td>
                                               <td>9年一贯</td>
                                               <td>2021年73.5</td>
                                               <td>查看</td>
                                               <td>深圳市宝安区石岩街道青年西路96号</td>
                                               <td>删除</td>
                                               </tr>
                                               <td>石岩湖学校（幼儿园）</td>
                                               <td>区一级</td>
                                               <td>9年一贯</td>
                                               <td>2021年73.5</td>
                                               <td>查看</td>
                                               <td>深圳市宝安区石岩街道青年西路96号</td>
                                               <td>删除</td>
                                               </tbody>
                                           </table>
                                       </div>
                                       <div class="schoolInfo-three">
                                           <p>对口中学</p>
                                           <table class="layui-table" lay-even lay-skin="nob">
                                               <colgroup>
                                                   <col width="200">
                                                   <col width="300">
                                                   <col>
                                               </colgroup>
                                               <thead>
                                               <tr>
                                               <tr>
                                                   <th>学校名称</th>
                                                   <th>学校等级</th>
                                                   <th>特色标签</th>
                                                   <th>入学积分</th>
                                                   <th>招生简介</th>
                                                   <th>学校地址</th>
                                                   <th>操作</th>
                                               </tr>
                                               </tr>
                                               </thead>
                                               <tbody>
                                               <td>石岩湖学校（幼儿园）</td>
                                               <td>区一级</td>
                                               <td>9年一贯</td>
                                               <td>2021年73.5</td>
                                               <td>查看</td>
                                               <td>深圳市宝安区石岩街道青年西路96号</td>
                                               <td>删除</td>
                                               </tr>
                                               <td>石岩湖学校（幼儿园）</td>
                                               <td>区一级</td>
                                               <td>9年一贯</td>
                                               <td>2021年73.5</td>
                                               <td>查看</td>
                                               <td>深圳市宝安区石岩街道青年西路96号</td>
                                               <td>删除</td>
                                               </tbody>
                                           </table>
                                       </div>
                                   </div>
                               </div>
                               <!-- 楼盘图片 -->
                               <div class="layui-tab-item">
                                   <div class="EstateImg">
                                       <div class="EstateImg-btn">
                                           <div>平面图</div>
                                           <div>户型图</div>
                                           <div>小区图</div>
                                           <div>上传图片</div>
                                           <div id="download">下载图片</div>
                                       </div>
                                       <!-- 户型图 -->
                                       <div class="layoutImg">
                                           <div id="layout-one">
                                               <form class="layui-form" action="">
                                                   <div class="housePic">
                                                       <img src="./image/housePic.jpg">
                                                   </div>
                                               </form>

                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-two">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-three">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-four">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-five">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>
                                       </div>
                                       <div class="layoutImg">
                                           <div id="layout-one">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-two">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-three">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-four">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>

                                           <div id="layout-five">
                                               <div class="housePic">
                                                   <img src="./image/housePic.jpg">
                                               </div>
                                               <div class="houseDetail">
                                                   <p id="fontOne">户型图</p>
                                                   <div class="fontBox">
                                                       <p id="fontTwo">王津</p>
                                                       <p id="fontThree">2022-1-10 15:22</p>
                                                   </div>
                                               </div>
                                           </div>
                                       </div>

                                   </div>
                               </div>
                               <!-- 楼书 -->
                               <div class="layui-tab-item">楼书内容</div>
                               <!-- 楼盘优势 -->
                               <div class="layui-tab-item">楼盘优势内容</div>
                           </div>
                           <!-- 分页 -->
                       </div>
                   </div>
               </div>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<script>
    new Vue({
        el: '#app',
        data() {
            return {
                districtID: '',
                lineID: '',
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                tableData: ''
            }
        },

        mounted() {

        },
        methods: {

        },
    })
</script>

</html>