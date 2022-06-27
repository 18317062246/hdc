<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/bigestate/manageedit.css"/>
    <script type="text/javascript" src="/static/js/bigestate/manageedit.js"></script>
    <link href="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/css/select2.min.css" rel="stylesheet" />
    <script src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>
</head>
<body>
<div id="bigEstateEdit">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="layui-body" style="left: 0px">

                    <div id="font-one">新增大盘</div>
                    <form class="layui-form" action="">
                        <!-- 新增&编辑部分 -->
                        <div class="main-content">
                            <span class="bigEstateTitle">大盘信息</span>
                            <hr>

                            <div class="layui-field-box">
                                <div class="layui-form block" action="">
                                    <div class="layui-inline">
                                        <div style="display: flex;"><p id="lableTop" >大盘名称：</p><p id="lableTop" class="required-fields">（必填）</p></div>
                                        <input type="text" name="estateName" id="estateName" placeholder="" lay-verify="required"
                                                class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline">
                                        <p id="lableTop">楼盘别名：</p>
                                        <input type="text" name="estateAlias" id="estateAlias" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div style="display: flex;width: 120px">
                                            <p id="lableTop">城市：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="cityID" id="cityID" lay-verify="required"
                                                lay-filter="cityID">
                                            <option value="">城市</option>
                                        </select>
                                        <div style="display: flex;width: 133px">
                                            <p id="lableTop-two">宗地号：</p>
                                        </div>
                                        <input type="text" name="landNumber" id="landNumber" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div style="display: flex;width: 120px">
                                        <p id="lableTop" >官网行政区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="districtID" id="districtID" lay-verify="required"
                                                lay-filter="districtID">
                                            <option value="">官网行政区</option>
                                        </select>
                                        <div style="display: flex;width: 133px">
                                        <p id="lableTop-two" >板块：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="gscopeID" id="gscopeID" lay-verify="required"
                                                lay-filter="gscopeID">
                                            <option value="">板块</option>
                                        </select>

                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div style="display: flex;width: 120px">
                                        <p id="lableTop" >行政区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="webDistrictID" id="webDistrictID" lay-verify="required"
                                                 lay-filter="webDistrictID">
                                            <option value="">行政区</option>
                                        </select>
                                        <div style="display: flex;">
                                        <p id="lableTop-two" >地理片区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="zoneID" id="zoneID" lay-verify="required"
                                                lay-filter="zoneID">
                                            <option value="">地理片区</option>
                                        </select>
                                    </div>
                                </div>
                                <!-- 右侧的input框 -->
                                <div class="layui-form  marginLeft block" action="">
                                    <div class="layui-inline">
                                        <div style="display: flex;"><p id="lableTop">楼盘地址：</p><p id="lableTop" class="required-fields">（必填）</p></div>
                                        <input type="text" name="detailAddress" id="detailAddress" placeholder="" lay-verify="required"
                                                class="layui-input block-input"/>

                                    </div>
                                    <div class="layui-inline sumoEstateDiv">
                                        <p id="lableTop">关联楼盘：</p>
                                        <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                        </select>
                                    </div>
                                    <select lay-ignore class="estateSumo2" name="states[]" multiple="multiple">
<%--                                        <option value="AL">Alabama</option>
                                        <option value="WY">Wyoming</option>--%>
                                    </select>
<%--                                    <div class="layui-inline">
                                        <p id="lableTop">宗地号：</p>
                                        <input type="text" name="landNumber" id="landNumber" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>--%>


                                    <div class="layui-inline urbanRow">
                                        <div style="display: flex;">
                                        <p id="lableTop">竣工年代：</p>
                                        <p id="lableTop" class="required-fields" >（必填）</p>
                                        </div>
                                        <input type="text" name="completeYear" id="completeYear" placeholder="" lay-verify="required"
                                                class="layui-input  block-input"/>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div style="display: flex;">
                                            <p id="lableTop">物业用途：</p>
                                            <p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select lay-ignore cname="物业用途" multiple="multiple" placeholder="请选择" class="propertyUsage">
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
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '操作日志', '回收站'],
            }
        },

        mounted() {

        },
        methods: {
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
            },
            userLogout(){
                let datas = {
                }
                const url = '/User/logout';
                axios.post(url, datas).then(
                    response => {
                        location.href = "/login";
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            jumpUrl(index) {
                // 跳转
                switch (index) {
                    case 0:
                        window.location.href = '/hdc/bigestate/manage/list'
                        break;
                    case 1:
                        window.location.href = '/hdc/estatemanage/index'
                        break;
                    case 2:
                        window.location.href = '/hdc/estateframe/manage/list'
                        break;
                    case 3:
                        window.location.href = '/hdc/dictionarymanage/index'
                        break;
                    case 4:
                        window.location.href = '/hdc/school/index'
                        break

                    case 5:
                        window.location.href = '/hdc/opeartelog/index'
                        break;
                    case 6:
                        window.location.href = '/hdc/recyclebin/index'
                        break;
                }
            },
        },
    })
</script>
</html>