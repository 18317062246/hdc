<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/bigestate/manageedit.css"/>
    <script type="text/javascript" src="/static/js/bigestate/manageedit.js"></script>

</head>
<body>
<div id="bigEstateEdit">
    <el-container>
        <el-header style="height: 30px;background-color: #FFFFFF">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="layui-body" style="left: 0px">

                    <div id="font-one">新增大盘</div>
                    <form class="layui-form" action="">
                        <!-- 新增&编辑部分 -->
                        <div class="main-content">
                            <span>大盘信息</span>
                            <hr>

                            <div class="layui-field-box">
                                <div class="layui-form block" action="">
                                    <div class="layui-inline">
                                        <p id="lableTop">大盘名称：</p>
                                        <input type="text" name="estateName" id="estateName" placeholder="" lay-verify="required"
                                               lay-reqtext="必填" class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline">
                                        <p id="lableTop">楼盘别名：</p>
                                        <input type="text" name="estateAlias" id="estateAlias" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <p id="lableTop">城市名称：</p>
                                        <select class="selects" name="cityID" id="cityID" lay-verify="required" lay-reqtext="必选"
                                                lay-filter="cityID">
                                            <option value="">城市</option>
                                        </select>
                                        <p id="lableTop-two">城区名称：</p>
                                        <select class="selects" name="districtID" id="districtID" lay-verify="required" lay-reqtext="必选"
                                                lay-filter="districtID">
                                            <option value="">行政区</option>
                                        </select>


                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <p id="lableTop">地理片区：</p>
                                        <select class="selects" name="zoneID" id="zoneID" lay-verify="required" lay-reqtext="必选"
                                                lay-filter="zoneID">
                                            <option value="">地理片区</option>
                                        </select>
                                        <p id="lableTop-two" style="margin-right: 25px">板块：</p>
                                        <select class="selects" name="gscopeID" id="gscopeID" lay-verify="required" lay-reqtext="必选"
                                                lay-filter="gscopeID">
                                            <option value="">板块</option>
                                        </select>

                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <p id="lableTop">官网城区：</p>
                                        <select class="selects" name="webDistrictID" id="webDistrictID" lay-verify="required"
                                                lay-reqtext="必选" lay-filter="webDistrictID">
                                            <option value="">城区</option>
                                        </select>

                                    </div>
                                </div>
                                <!-- 右侧的input框 -->
                                <div class="layui-form  marginLeft block" action="">
                                    <div class="layui-inline">
                                        <p id="lableTop">楼盘地址：</p>
                                        <input type="text" name="detailAddress" id="detailAddress" placeholder=""
                                               class="layui-input block-input"/>

                                    </div>
                                    <div class="layui-inline">
                                        <p id="lableTop">宗地号：</p>
                                        <input type="text" name="landNumber" id="landNumber" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>


                                    <div class="layui-inline urbanRow">

                                        <p id="lableTop">竣工年代：</p>
                                        <input type="text" name="completeYear" id="completeYear" placeholder="" lay-verify="required"
                                               lay-reqtext="必填" class="layui-input urban block-input"/>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <p id="lableTop">物业用途：</p>
                                        <select lay-ignore multiple="multiple" placeholder="请选择" class="propertyUsage">
                                        </select>
                                    </div>
                                </div>

                            </div>
                            <div class="saveBtn2" name="manageEdit" id="manageEdit" lay-submit lay-filter="manageEdit">保存</div>


                        </div>
                        <!-- <div class="saveBtn">
                           保存
                        </div> -->
                    </form>
                </div>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>
<script>
    new Vue({
        el: '#bigEstateEdit',
        data() {
            return {
                pickedIndex: 0,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '小区图管理', '户型图管理', '操作日志', '回收站'],
            }
        },

        mounted() {

        },
        methods: {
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
                        window.location.href = ''
                        break
                    case 5:
                        window.location.href = ''
                        break
                    case 6:
                        window.location.href = ''
                        break;
                    case 7:
                        window.location.href = '/OpearteLog/index'
                        break;
                    case 8:
                        window.location.href = '/recycleBin/estate-recycle-bin'
                        break;
                }
            },
        },
    })
</script>
</html>