<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/managelist.css" />
    <script type="text/javascript" src="/static/js/estateframe/managelist.js"></script>
</head>
<body>
<div class="header">
    <!-- max logo -->
    <div class="maxPic">
        <img src="/static/img/maxPic.png">
    </div>
    <!-- message logo 和 bubble -->
    <div class="messagePic">
        <img src="/static/img/messagePic.png">
        <div class="bubble">
            99+
        </div>
    </div>

    <div class="toolPic">
        <img src="/static/img/toolPic.png">
    </div>

    <div class="head">
        <div class="pic"></div>
    </div>

    <div class="CentaFont">Centa</div>

    <div class="shu">
        |
    </div>

    <!-- 退出按钮 -->
    <div class="quitBtn">退出</div>
</div>
<!-- left side-->
<div class="c-center">
    <div class="c-left">
        <ul class="layui-nav layui-nav-tree" lay-filter="test">
            <li class="layui-nav-item">
                <div><img src="/static/img/home.png"></div>
                <div><a href="">首页</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/img/住宅.png"></div>
                <div><a href="">住宅</a></div>
            </li>

            <li class="layui-nav-item">
                <div><img src="/static/img/写字楼.png"></div>
                <div><a href="">写字楼</a></div>
            </li>
            <li class="layui-nav-item ">
                <div><img src="/static/img/商铺.png"></div>
                <div><a href="">商铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/云端刷新.png"></div>
                <div><a href="">云铺</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/营销.png"></div>
                <div><a href="">营销</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/406报表-线性.png"></div>
                <div><a href="">报表</a></div>
            </li>
            <li class="layui-nav-item">
                <div><img src="/static/img/安全.png"></div>
                <div><a href="">安全</a></div>
            </li>
        </ul>
    </div>
    <!-- main 楼盘字典中间部分 -->
    <div class="main">
        <div class="layui-tab">
            <ul class="layui-tab-title">
                <li class="layui-this">首页</li>
                <li>通盘房源</li>
                <li>房源详情</li>
            </ul>
            <!-- 内容展开部分 需要再打开注释-->
            <!-- <div class="layui-tab-content">
              <div class="layui-tab-item layui-show">内容1</div>
              <div class="layui-tab-item">内容2</div>
              <div class="layui-tab-item">内容3</div>
            </div> -->
        </div>

        <div class="font-one">楼盘框架</div>
        <!-- 各种表单选择框 -->
        <div class="main-top">
            <select class="selects" name="city" lay-verify="" style="width: 120px; height: 26px;">
                <option value="">全部城区</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects" name="city" lay-verify="" style="width: 120px; height: 26px;">
                <option value="">全部城区类型</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects-three" name="city" lay-verify="" style="width: 120px; height: 26px;">
                <option value="">全部地理片区</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects-four" name="city" lay-verify="" style="width: 120px; height: 26px;">
                <option value="">全部锁定</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects" name="city" lay-verify="">
                <option value="">全部物业类型</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>
            <select class="selects" name="city" lay-verify="" style="width: 270px; height: 26px;">
                <option value="">大盘名</option>
                <option value="010">北京</option>
                <option value="021">上海</option>
                <option value="0571">杭州</option>
            </select>

            <!-- 2个按钮 -->
            <div class="btns">
                <button class="search">搜索</button>
                <button class="reset">重置</button>
            </div>
        </div>

        <!-- 下方表格 -->
        <div class="main-bottom">
            <div class="main-bottom-btns">
                <div>导入</div>
                <div>全部导出</div>
                <div id="addFramework">新增一手框架</div>
                <div id="addFramework">新增二手框架</div>
            </div>
            <table class="layui-table" lay-even="" lay-skin="nob">
                <thead>
                <tr>
                    <th>楼盘名称</th>
                    <th>城区</th>
                    <th>片区</th>
                    <th>板块</th>
                    <th>地址</th>
                    <th>栋座数</th>
                    <th>房间数</th>
                    <th>锁定</th>
                    <th>楼盘图/户型图</th>
                    <th>竣工年代</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
                </tr>
                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
                </tr>
                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
                </tr>
                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
                </tr>


                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
                </tr>
                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
                </tr>

                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
                </tr>
                <tr>
                    <td>万峰嘉苑</td>
                    <td>宝安区</td>
                    <td>凉城江湾片区</td>
                    <td>福田</td>
                    <td>福荣路与滨河路交汇</td>
                    <td>8</td>
                    <td>1000</td>
                    <td>是</td>
                    <td>10/20</td>
                    <td>1990</td>
                    <td class="nowarp">
                        <div>图片</div>
                        <div>栋座</div>
                        <div>转移区域</div>
                        <div>删除</div>
                    </td>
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
</div>
</body>
</html>