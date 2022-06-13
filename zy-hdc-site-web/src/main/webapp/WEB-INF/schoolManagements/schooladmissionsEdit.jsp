<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/ueditor.config.js"></script>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/ueditor.all.js"></script>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/lang/zh-cn/zh-cn.js"></script>
    <title>学校管理</title>
    <jsp:include page="../include/headNew.jsp"/>
    <style>
        .app-main-btns .el-button:hover{
            color:#606266;
            border-color:#EE6B6B;
            background-color:#EE6B6B;
            !important;
        }
        .el-select .el-input {
            width: 130px;
        }
        #adclass .el-form-item{
            margin-top: 10px;
            margin-bottom:0;!important;
        }
    </style>
</head>
<body>
<div id="app">
    <el-container>
        <el-header style="height: 30px;">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container class="el-container">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main class="app-main">
                    <div>
                        <div class="app-main-top"><span class="header-search-left">编辑${name}学校招生简章</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <span style="color: red; font-size: 12px;">*</span>
                            <span style="font-size: 12px;">简章年份</span>
                            <div class="container">
                                <div class="block">
                                    <el-date-picker
                                            v-model="guideYear"
                                            type="year"
                                            placeholder="选择年"
                                            size="mini"
                                            value-format="yyyy">
                                    </el-date-picker>
                                </div>
                            </div>
                        </div>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <script id="editor" type="text/plain" style="width:1024px;height:500px;">
                            </script>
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
        el: '#app',
        data() {
            return {
                guideYear:'${data.guideYear}',
                pickedIndex: 7,
                listData: ['大盘管理', '楼盘管理', '楼盘框架', '字典参数', '学校管理', '小区图管理', '户型图管理', '操作日志', '回收站'],
            }
        },
        mounted() {
            this.initUeditor()
        },

        methods: {

            initUeditor(){
                var ue = UE.getEditor('editor',{
                    autoFloatEnabled:false,//是否保持toolbar位置不懂
                    elementPathEnabled : false,　　//是否启用元素路径，默认是true显示
                    initialFrameWidth:900,
                    toolbars:[[
                        'source', //源代码
                        'undo', //撤销
                        'redo', //重做
                        'indent', //首行缩进
                        'underline', //下划线
                        'formatmatch', //格式刷
                        'selectall', //全选
                        'preview', //预览
                        'horizontal', //分隔线
                        'removeformat', //清除格式
                        'fontsize', //字号
                        'paragraph', //段落格式
                        'justifyleft', //居左对齐
                        'justifyright', //居右对齐
                        'justifycenter', //居中对齐
                        'justifyjustify', //两端对齐
                        'forecolor', //字体颜色
                        'backcolor', //背景色
                        'insertorderedlist', //有序列表
                        'imageleft', //左浮动
                        'imageright', //右浮动
                        'imagecenter', //居中
                        'lineheight', //行间距
                        'inserttable', //插入表格
                        'mergeright', //右合并单元格
                        'mergedown', //下合并单元格
                        'deleterow', //删除行
                        'deletecol', //删除列
                        'splittorows', //拆分成行
                        'splittocols', //拆分成列
                        'splittocells', //完全拆分单元格
                        'deletecaption', //删除表格标题
                        'inserttitle', //插入标题
                        'mergecells', //合并多个单元格
                        'deletetable', //删除表格
                        'insertparagraphbeforetable', //"表格前插入行"
                        'edittable', //表格属性
                        'edittd', //单元格属性
                        'link', //超链接
                        'simpleupload', //图片上传
                        'insertvideo',//视频上传
                        'anchor'
                    ]]
                });
                UE.getEditor('editor').execCommand('insertHtml','<p>1234</p>')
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