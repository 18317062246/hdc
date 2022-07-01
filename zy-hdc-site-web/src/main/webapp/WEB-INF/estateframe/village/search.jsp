<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../../include/headNew.jsp"/>
    <jsp:include page="../../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/village/search.css" />
    <script type="text/javascript" src="/static/js/estateframe/village/search.js"></script>

</head>
<body>
<%--<jsp:include page="../include/topNew.jsp"/>--%>
<div id="estateFrame">
    <el-container>
        <jsp:include page="../../include/header.jsp"/>
        <el-container>
            <jsp:include page="../../include/aside.jsp"/>
            <el-container>
                <div class="layui-body layui-form" style="left: 0px">


                    <div class="font-one">选择房源</div>
                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline">
                            楼盘名称：
                        </div>
                        <div class="layui-inline selects-div">
                            <input type="text"  placeholder="楼盘名称"  placeholder="" id="name" class="layui-input input-height" />
                        </div>

                        <!-- 2个按钮 -->
                        <div class="layui-inline">
                            <input type="button" class="search-middle" id="btnSearch"  value="搜索"/>
                        </div>
                    </div>

                    <!-- 下方表格 -->
                    <div class="main-bottom">

                        <table class="layui-table" lay-even="" lay-skin="nob">
                            <thead>
                            <tr>
                                <th>磐石小区id</th>
                                <th>磐石小区名称</th>
                                <th>小区地址</th>
                                <th>主商圈名称</th>
                                <th>主商圈区域名称</th>
                            </tr>
                            </thead>
                            <tbody id="tdVillage">
                            </tbody>
                        </table>
                    </div>
                    <!-- 分页 -->
<%--                    <div class="laypage">
                        <div id="page">

                        </div>
                    </div>--%>

                </div>
            </el-container>
        </el-container>
    </el-container>
</div>

</body>
<script>
    new Vue({
        el: '#estateFrame',
        data() {
            return {
                pickedIndex: 2,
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
                        window.location.href = ''
                        break
                    case 6:
                        //小区图管理
                        window.location.href = ''
                        break;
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

<script type="text/x-jquery-tmpl" id="tdVillageTmpl" length="5">
            <tr>
                <td>{{= communityId}}</td>
                <td>{{= communityName}}</td>
                <td>{{= address}}</td>
                <td>{{= mianShangquanName}}</td>
                <td>{{= mainShangquanDistrictName}}</td>
            </tr>
</script>


</html>