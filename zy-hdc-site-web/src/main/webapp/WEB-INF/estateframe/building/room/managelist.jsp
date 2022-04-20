<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../../../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/building/room/managelist.css"/>
    <script type="text/javascript" src="/static/js/estateframe/building/room/managelist.js"></script>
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

        </div>
        <div class="BuildingP">
            <p>框架列表</p>
        </div>
        <div class="main-top">
            <p class="main-top-one">XX区 - 体育中心街 - 271医院宿舍区 - <span id="buildingName">15号楼2门</span></p>
            <p class="main-top-two">共12间房</p>
        </div>

        <!-- 内容框卡片部分 -->
        <div class="main-middle">
            <div class="main-bottom-btns">

                <form class="layui-form" action="">
                    <div class="main-bottom-btns-add">批量编辑</div>
                </form>
                <form class="layui-form" action="">
                    <div class="layoutPic">关联户型图</div>
                </form>
                <!-- <form class="layui-form" action="">
                 <div class="main-bottom-btns-add">新增车位</div>
                </form> -->

                <div class="layoutImgCancel">取消户型图</div>
            </div>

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
                            <input type="checkbox" name="vehicle" value="Bike"/>
                        </th>
                        <th>楼层</th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                        <th><input type="checkbox" name="vehicle" value="Bike"/></th>
                    </tr>
                    </thead>
                    <tbody>
                    <tr>
                        <td><input type="checkbox" name="vehicle" value="Bike"/></td>
                        <td>32</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td><input type="checkbox" name="vehicle" value="Bike"/>3234 123m²</td>
                        <td>999<a href="./3-8 楼盘框架-栋座-列表-房间.html" target="view_window"><img src="./image/展开箭头.png"></a>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
        </div>


        <!-- 第二个弹层 3-11 户型图关联 -->
        <div class="layoutPicHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="selectBox">
                    <div class="layui-form-item">
                        <label class="layui-form-label borderNone">户型类别</label>
                        <div class="layui-input-block">
                            <select name="city" lay-verify="required">
                                <option value=""></option>
                                <option value="0">北京</option>
                                <option value="1">上海</option>
                                <option value="2">广州</option>
                                <option value="3">深圳</option>
                                <option value="4">杭州</option>
                            </select>
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label borderNone">房型</label>
                        <div class="layui-input-block">
                            <select name="city" lay-verify="required">
                                <option value=""></option>
                                <option value="0">北京</option>
                                <option value="1">上海</option>
                                <option value="2">广州</option>
                                <option value="3">深圳</option>
                                <option value="4">杭州</option>
                            </select>
                        </div>
                    </div>
                    <div class="selectBoxBtns">
                        <div id="selectSearch">查询</div>
                        <div id="selectUpload">上传户型图</div>
                    </div>
                </div>

                <div class="layoutSelectImg">
                    <div class="layoutImg-top">
                        <div class="layoutCard-one">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                        </div>
                        <div class="layoutCard-two">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>
                        <div class="layoutCard-three">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>
                        <div class="layoutCard-four">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>
                        <div class="layoutCard-five">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>
                    </div>

                    <div class="layoutImg-bottom">
                        <div class="layoutCard-one">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                        </div>
                        <div class="layoutCard-two">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>

                        <div class="layoutCard-three">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>
                        <div class="layoutCard-four">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>
                        <div class="layoutCard-five">
                            <div class="layoutCardImg">
                                <img src="./image/layoutCardImg.png">
                                <p class="layoutFont">房型：3室1厅1卫1阳台</p>
                            </div>
                            <p class="layoutCardFont"></p>
                        </div>
                    </div>

                    <div class="layoutBtns">
                        <div class="layoutPicCancel">取消</div>
                        <div class="layoutPicSave">保存</div>
                    </div>

                </div>
            </form>
        </div>

    </div>
</div>
</div>


</body>
</html>