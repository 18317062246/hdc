<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>2-1 大盘管理-列表</title>
    <link href="/static/css/centanet.css" rel="stylesheet" />
    <script src="/static/lib/json2.js"></script>
    <script src="/static/lib/jquery.min.js"></script>
    <script src="/static/lib/jqueryUI/jquery-ui.min.js"></script>
    <script src="/static/lib/jquery.tmpl.min.js"></script>
    <link href="/static/lib/jqueryUI/jquery-ui.min.css" rel="stylesheet" />
    <script type="text/javascript" src="/static/js/common.js"></script>
    <link href="/static/js/swfUpload/webuploader.css" rel="stylesheet" />
    <script src="/static/js/swfUpload/webuploader.min.js"></script>
    <link rel="stylesheet" type="text/css" href="https://unpkg.com/layui@2.6.8/dist/css/layui.css" />
    <script type="text/javascript" src="https://unpkg.com/layui@2.6.8/dist/layui.js"></script>

    <link rel="stylesheet" type="text/css" href="/static/css/community/managelist.css" />
    <script type="text/javascript" src="/static/js/community/managelist.js"></script>


</head>
<body>
<div class="header">
    <!-- max logo -->
    <div class="maxPic">
        <img src="/static/image/maxPic.png">
    </div>
    <!-- message logo 和 bubble -->
    <div class="messagePic">
        <img src="/static/image/messagePic.png">
        <div class="bubble">
            99+
        </div>
    </div>

    <div class="toolPic">
        <img src="/static/image/toolPic.png">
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
<form   action=""   class="layui-form">
    <div class="c-center">
        <div class="c-left">
            <ul class="layui-nav layui-nav-tree" lay-filter="test">
                <li class="layui-nav-item">
                    <div><img src="/static/image/home.png"></div>
                    <div><a href="">首页</a></div>
                </li>

                <li class="layui-nav-item">
                    <div><img src="/static/image/住宅.png"></div>
                    <div><a href="">住宅</a></div>
                </li>

                <li class="layui-nav-item">
                    <div><img src="/static/image/写字楼.png"></div>
                    <div><a href="">写字楼</a></div>
                </li>
                <li class="layui-nav-item ">
                    <div><img src="/static/image/商铺.png"></div>
                    <div><a href="">商铺</a></div>
                </li>
                <li class="layui-nav-item">
                    <div><img src="/static/image/云端刷新.png"></div>
                    <div><a href="">云铺</a></div>
                </li>
                <li class="layui-nav-item">
                    <div><img src="/static/image/营销.png"></div>
                    <div><a href="">营销</a></div>
                </li>
                <li class="layui-nav-item">
                    <div><img src="/static/image/406报表-线性.png"></div>
                    <div><a href="">报表</a></div>
                </li>
                <li class="layui-nav-item">
                    <div><img src="/static/image/安全.png"></div>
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

            <div class="font-one">大盘管理</div>

            <!-- 各种表单选择框 -->
            <div class="main-top">
                <div class="layui-inline" >
                    <select class="selects-three" name="selectCity" lay-verify="" lay-filter="selectCity">
                        <option value="-1">城市</option>
                    </select>
                </div>
                <div class="layui-inline" >
                    <select class="selects" name="selectDistrict" id="selectDistrict" lay-verify="" lay-filter="selectDistrict">
                        <option value="-1">行政区</option>
                    </select>
                </div>
                <div class="layui-inline" >
                    <select class="selects" name="selectRegionSectionChange" id="selectRegionSectionChange" lay-verify="" lay-filter="selectRegionSectionChange">
                        <option value="region">地理片区</option>
                        <option value="section">板块</option>
                    </select>
                </div>
                <div class="layui-inline" >
                    <select class="selects" name="selectRegionSection" id="selectRegionSection" lay-verify="" lay-filter="selectRegionSection">
                        <option value="-1">地理片区</option>
                    </select>
                </div>
                <div class="layui-inline" >
                    <select class="selects" name="businessZone" lay-verify="">
                        <option value="communityName">大盘名</option>
                    </select>
                </div>
                <div class="layui-inline">
                    <input type="text" placeholder="" id="communityName" class="layui-input" />
                </div>

                <div class="layui-inline" >
                <!-- 2个按钮 -->
                <div class="btns">
                    <input type="button" class="search" id="btnSearch"  value="搜索"/>
                    <input type="button" class="reset" id="btnReset"  value="重置"/>
                </div>
                </div>
            </div>

            <!-- 下方表格 -->
            <div class="main-bottom">
                <div class="main-bottom-btns">
                    <a href="./2-2 大盘管理-列表-新增-编辑.html" target="view_window"><div id="main-bottom-btns-add">新增大盘</div> </a>
                    <div id="main-bottom-btns-export">全部导出</div>
                    <div id="main-bottom-btns-del">删除</div>
                </div>
                <table class="layui-table" lay-even lay-skin="nob">
                    <colgroup>
                        <col width="150">
                        <col width="200">
                        <col>
                    </colgroup>
                    <thead>
                    <tr>
                        <th><input type="checkbox" name="" class="cbxChooseAll" lay-skin="primary" lay-filter="cbxChooseAll"></th>
                        <th>楼盘名称</th>
                        <th>城区</th>
                        <th>地理片区</th>
                        <th>地址</th>
                        <th>物业用途</th>
                        <th>栋座数</th>
                        <th>总户数</th>
                        <th>照片</th>
                        <th>对口学校</th>
                        <th>操作</th>
                    </tr>
                    </thead>
                    <tbody id="tdCommunityInfo">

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
</form>

</body>
    <script type="text/x-jquery-tmpl" id="tdCommunityInfoTmpl" length="9">

                <tr>
                    <td>
                        <input type="checkbox" name="cbxChoose" lay-skin="primary" estateid="{{= estateID}}" class="cbxChoose" " lay-filter="cbxChoose">
                        <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                            <i class="layui-icon layui-icon-ok"></i>
                        </div>
                    </td>
                    <td>{{= estateName}}</td>
                    <td>{{= districtName}}</td>
                    <td>{{= businessZoneName}}</td>
                    <td>{{= detailAddress}}</td>
                    <td>{{= propertyUsage}}</td>
                    <td>{{= buildingNum}}</td>
                    <td>{{= propertyNumber}}</td>
                    <td>{{= imgNum}}</td>
                    <td>{{= estateSchoolNum}}</td>
                    <td>
                        <a target="_blank" href="edit?estateID={{= estateID}}">
                        <span class="layui-btn layui-btn-primary layui-btn-small op-edit">编辑</span>
                        </a>
                    </td>
                </tr>
    </script>

</html>