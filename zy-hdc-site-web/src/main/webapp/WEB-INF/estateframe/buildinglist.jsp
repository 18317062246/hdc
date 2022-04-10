<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>3-3 楼盘框架-栋座-列表</title>
    <jsp:include page="../include/common.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/buildinglist.css" />
    <script type="text/javascript" src="/static/js/estateframe/buildinglist.js"></script>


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
        <div class="BuildingP">
            <p>栋座</p>
        </div>
        <div class="main-top">
            <div class="main-title">
                <p><div id="estateName" class="font-one">中海康城花园</div></p>
                <p><div id="certName" class="font-two">楼盘产证名：中海康城花园一期</div></p>
            </div>

            <div class="title">
                <div class="one-font">
                    <span>城区：<span id="">福田南区</span></span>
                    <span class="loupanNo">地理片区：福荣路海景片区</span>
                    <span class="loupanNo" >楼盘编号：L200911161711000005716</span>
                </div>
            </div>
        </div>

        <!-- 内容框卡片部分 -->
        <div class="main-middle">
            <div class="main-bottom-btns">

                <form class="layui-form" action="">
                    <div class="main-bottom-btns-add">新增栋座</div>
                </form>

                <div id="main-bottom-btns-edit">批量编辑</div>

                <div id="main-bottom-btns-del">转移</div>
                <div id="main-bottom-btns-del">合并</div>
                <div id="main-bottom-btns-del">删除</div>
            </div>

            <!-- 列表部分 -->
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
                        <th>起始层</th>
                        <th>总层数</th>
                        <th>梯/户</th>
                        <th>竣工年代</th>
                        <th>楼梯类型</th>
                        <th>禁增</th>
                        <th>禁删</th>
                        <th>房间</th>
                    </tr>
                    </thead>
                    <tbody id="tdEstateFrameBuildingInfo">

                    </tbody>
                </table>
            </div>
            <!-- 分页 -->
            <div class="laypage">
                <div id="page">

                </div>
            </div>
        </div>

        <!-- 第一个新增弹出层 -->
        <div class="addBuildingHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="popHeader">
                    <div class="addSomeBuild">
                        <p>批量新增栋座</p>
                    </div>
                    <div class="addPic">
                        <p>十</p>
                    </div>
                </div>
                <div class="contentTop">
                    <div class="contentTop-one">
                        <div class="layui-form-item">
                            <label class="layui-form-label borderNone">物业用途</label>
                            <input type="radio" name="sex" value="住宅" title="住宅">
                            <input type="radio" name="sex" value="写字楼" title="写字楼">
                            <input type="radio" name="sex" value="商铺" title="商铺">
                            <input type="radio" name="sex" value="车位" title="车位">
                        </div>

                        <div class="jianhao">
                            <p>一</p>
                        </div>
                    </div>

                    <div class="contentTop-two">
                        <div class="layui-inline">
                            <p>栋座名称</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>栋座产证名</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>起始层</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>总层数</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>

                    <div class="contentTop-three">
                        <div class="layui-inline">
                            <p>楼梯类型</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>竣工年代</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>梯户数</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p class="opacity">——————</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>

                    <div class="contentTop-four">
                        <div class="layui-inline">
                            <p>栋座地址</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>
                </div>

                <div class="contentBottom">
                    <div class="contentTop-one">
                        <div class="layui-form-item">
                            <label class="layui-form-label borderNone">物业用途</label>
                            <input type="radio" name="sex" value="住宅" title="住宅">
                            <input type="radio" name="sex" value="写字楼" title="写字楼">
                            <input type="radio" name="sex" value="商铺" title="商铺">
                            <input type="radio" name="sex" value="车位" title="车位">
                        </div>

                        <div class="jianhao">
                            <p>一</p>
                        </div>
                    </div>

                    <div class="contentTop-two">
                        <div class="layui-inline">
                            <p>栋座名称</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>栋座产证名</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>起始层</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>总层数</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>

                    <div class="contentTop-three">
                        <div class="layui-inline">
                            <p>楼梯类型</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>竣工年代</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p>梯户数</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                        <div class="layui-inline">
                            <p class="opacity">——————</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>

                    </div>

                    <div class="contentTop-four">
                        <div class="layui-inline">
                            <p>栋座地址</p>
                            <input type="text" placeholder="" class="layui-input inputWidth" />
                        </div>
                    </div>

                </div>
                <div class="twoBtn">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div id="save">保存</div>
                </div>
            </form>
        </div>
        <!-- 第二个批量编辑 3-5 弹出层 -->
        <div class="batchEditHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">禁增新增</label>
                    </div>

                    <div class="CheckBox-two">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">禁增删除</label>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-one">
                        <div class="layui-inline">
                            <p>栋座名称</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                        <div class="layui-inline">
                            <p>栋座产证名</p>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline">
                            <p>起始层</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>

                        <div class="layui-inline">
                            <p>总层数</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                    </div>
                    <div class="inputBox-three">
                        <div class="layui-inline">
                            <p>竣工年代</p>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                        <div class="layui-inline">
                            <p>房号规则</p>
                            <span>（必填）</span>
                            <input type="text" placeholder="" id="inputSize" class="layui-input" />
                        </div>
                    </div>
                    <div class="buildingAdress">
                        <p>栋座地址</p>
                        <input type="text" placeholder="" id="inputSize-two" class="layui-input" />
                    </div>
                </div>
                <div class="TwoBtn-three">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div id="save">保存</div>
                </div>
            </form>
        </div>

        <!-- 第三个楼栋编辑楼层 3-6 弹出层 -->
        <div class="editFloorHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="editBtns">
                    <div class="addFloor">新增楼层</div>
                    <div class="batchEdit">批量编辑</div>
                    <div class="batchDel">批量删除</div>
                </div>

                <div class="tableList">
                    <table class="layui-table" lay-even="" lay-skin="nob" lay-size="sm">
                        <colgroup>
                            <col width="50">
                            <col width="100">
                            <col>
                        </colgroup>
                        <thead>
                        <tr>
                            <th>
                                <input id="inpueCheckBoxSize" />
                            </th>
                            <th>楼层</th>
                            <th>物业用途</th>
                            <th>描述</th>
                            <th>禁止放盘</th>
                            <th>只租不售</th>
                            <th>房号规则</th>
                            <th>操作</th>
                        </tr>
                        </thead>
                        <tbody>
                        <tr>
                            <th>
                                <input id="inpueCheckBoxSize" />
                            </th>
                            <td>1</td>
                            <td>底商</td>
                            <td>凉城江湾片区</td>
                            <td>是</td>
                            <td>是</td>
                            <td>字母、数字、字符任意组合</td>
                            <td class="nowarp">
                                <div class="tableEdit1">编辑</div>
                                <div>删除</div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>

                <div class="popEditBtns">
                    <div class="cancelAdd">取消</div>
                    <div class="popSave">保存</div>
                </div>
            </form>
        </div>

        <!-- 第四个3-7表格中操作中的编辑楼层 弹出层 -->
        <div class="tableEditHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">禁止放盘</label>
                    </div>

                    <div class="CheckBox-two">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">只租不售</label>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-one">
                        <div class="layui-inline inputWidth">
                            <p>描述</p>
                            <input type="text" placeholder="请输入" class="layui-input inputWidth" />
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>物业用途</p>
                            <input type="text" placeholder="住宅" class="layui-input inputWidth" />
                        </div>
                    </div>
                    <div class="inputBox-three">
                        <div class="layui-inline inputWidth">
                            <p>房号规则</p>
                            <input type="text" placeholder="楼层+房间号（1位字母）" class="layui-input inputWidth" />
                        </div>
                    </div>
                </div>
                <div class="TwoBtn">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div id="save">保存</div>
                </div>
            </form>
        </div>

        <!-- 3-6弹层中的3.7批量编辑 弹出层 -->
        <div class="batchEditTwoHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">禁止放盘</label>
                    </div>

                    <div class="CheckBox-two">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">只租不售</label>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-one">
                        <div class="layui-form-item electricityStyle">
                            <label class="layui-form-label selectStyle">用电类型</label>
                            <select  name="interest" lay-filter="aihao">
                                <option value="0">请选择</option>
                            </select>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>物业用途</p>
                            <input type="text" placeholder="住宅" class="layui-input inputWidth" />
                        </div>
                    </div>
                    <div class="inputBox-three">
                        <div class="layui-inline inputWidth">
                            <p>房号规则</p>
                            <input type="text" placeholder="楼层+房间号（1位字母）" class="layui-input inputWidth" />
                        </div>
                    </div>
                </div>
                <div class="TwoBtn">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div id="save">保存</div>
                </div>
            </form>
        </div>

        <!-- 3-6弹层中的3.8新增 弹出层 -->
        <div class="addEstateHtml">
            <form class="layui-form layui-form-pane" action="" style="width: 100%;margin: auto;margin-top: 35px;">
                <div class="CheckBox">
                    <div class="CheckBox-one">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">禁止放盘</label>
                    </div>

                    <div class="CheckBox-two">
                        <input id="inpueCheckBoxSize-two"/>
                        <label class="layui-form-label borderNone">只租不售</label>
                    </div>
                </div>
                <div class="inputBox">
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>生成楼层</p>
                            <span>（必填）</span>
                            <div class="inputBoxTwo">
                                <input type="text" placeholder="" class="layui-input" id="inputStyle" />
                                <p class="square">层</p>
                            </div>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>物业用途</p>
                            <span>（必填）</span>
                            <div class="inputBoxTwo">
                                <input type="text" placeholder="住宅" class="layui-input" id="inputStyleTwo"/>
                            </div>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>层高</p>
                            <div class="inputBoxTwo">
                                <input type="text" placeholder="住宅" class="layui-input" id="inputStyle" />
                                <p class="square">米</p>
                            </div>
                        </div>
                    </div>
                    <div class="inputBox-two">
                        <div class="layui-inline inputWidth">
                            <p>房号规则</p>
                            <span>（必填）</span>
                            <div class="inputBoxTwo">
                                <input type="text" placeholder="楼层+房间号（1位字母）" class="layui-input" id="inputStyleTwo" />
                            </div>
                        </div>
                    </div>
                </div>
                <div class="TwoBtn">
                    <div id="cancel" class="cancelAdd">取消</div>
                    <div id="save">保存</div>
                </div>
            </form>
        </div>

    </div>
</div>
</div>




</body>
    <script type="text/x-jquery-tmpl" id="tdEstateFrameBuildingInfoTmpl" length="9">
                    <tr>
                        <td><input type="checkbox" name="vehicle" value="Bike" /></td>
                        <form class="layui-form" action="">
                            <td class="editFloor">{{= buildingName}}</td>
                        </form>
                        <td>车位</td>
                        <td>1</td>
                        <form class="layui-form" action="">
                            <td class="sumFloor">20</td>
                        </form>
                        <td>2/6</td>
                        <td>2001</td>
                        <td>电梯</td>
                        <td>是</td>
                        <td>是</td>
                        <td>99<a href="./3-8 楼盘框架-栋座-列表-房间.html" target="view_window"><img src="/static/img/展开箭头.png"></a></td>
                    </tr>
    </script>
</html>