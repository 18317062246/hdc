<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>

<html>

<head>
    <meta charset="utf-8" />
    <title></title>
    <style>
        .layui-table td, .layui-table th {
            font-size: 12px !important
        }
    </style>
</head>

<body class="mainBody">
<div class="bodyMain">
    <jsp:include page="../include/top.jsp"/>
    <jsp:include page="../include/head.jsp"/>
    <div class="bodyMain">
        <div class="c-right" style="width:1070px">
            <div class="container" style=" margin-right: 27px;">
                <fieldset class="layui-elem-field" style="text-align: left;">
                    <legend>楼盘管理</legend>
                    <div class="layui-field-box">
                        <form class="layui-form" action="" id="estateSearch" style="width: 907px;">
                            <div class="layui-inline" style="width: 120px;">
                                <select name="DistrictID" lay-filter="searchDistrict">
                                    <option value="all">全部城区</option>
                                    @foreach (var item in XZQ)
                                    {
                                    <option value="@item.DistrictID">@item.DistrictName</option>
                                    }
                                </select>
                            </div>
                            <div class="layui-inline" style="width: 120px;">
                                <select name="TypeCode" lay-filter="searchTypeCode">
                                    <option value="1">地理片区</option>
                                    <option value="2">板块</option>
                                </select>
                            </div>
                            <div class="layui-inline" style="width: 200px;">
                                <select name="TypeCodeItem" lay-filter="TypeCodeItem">
                                    <option value="all">全部地理片区</option>
                                </select>
                            </div>
                            <div class="layui-inline" style="width: 120px;">
                                <select name="LineId" lay-filter="searchLineId">
                                    <option value="all">地铁线路</option>
                                    @foreach (var item in XianLu)
                                    {
                                    <option value="@item.LineID">@item.LineName</option>
                                    }
                                </select>
                            </div>
                            <div class="layui-inline" style="width: 120px;">
                                <select name="StationId">
                                    <option value="all">全部站点</option>
                                </select>
                            </div>
                            <div class="layui-inline" style="width: 120px;">
                                <select name="IsHouseTypeImgLock">
                                    <option value="all">户型图锁定</option>
                                    <option value="true">锁定</option>
                                    <option value="false">未锁定</option>
                                </select>
                            </div>
                            <div class="layui-inline" style="width: 120px;">
                                <select name="MarketLevel" lay-filter="MLevelId">
                                    <option value="all">全部</option>
                                    @if (Config.Instance.BizUnit.DefControl.DisNewProp)
                                    {
                                    <option value="2">一手代理楼盘</option>
                                    }
                                    <option value="3">二手楼盘</option>
                                </select>
                            </div>
                            <div class="layui-inline" style="width: 120px;">
                                <select name="StrTypeCode" lay-filter="searchStrTypeCode">
                                    <option value="1">楼盘名</option>
                                    <option value="2">楼盘产证名</option>
                                    <option value="3">地址</option>
                                </select>
                            </div>

                            <div class="layui-inline" style="width: 200px;">
                                <input type="text" placeholder="请输入楼盘名称" class="layui-input lpName" name="SearchTypeText" />
                            </div>
                            <div class="layui-inline" style="width: 200px;">
                                <input name="SchoolID" value="" type="hidden" class="SchoolID">
                                <input type="text" placeholder="请输入学校名称" class="layui-input schoolName" name="SearchSchoolText" />
                            </div>
                            <div class="layui-inline">
                                <span class=" layui-btn-danger btn_lpSearch" id="btn_lpSearch">搜索</span>
                                <span class=" layui-btn-danger btn_lpReset">重置</span>
                            </div>
                        </form>

                    </div>

                </fieldset>

                <div class="layui-form" action="">

                    <div class="menuButton">
                        @if (Config.Instance.BizUnit.DefControl.DisNewProp)
                        {
                        <a href="/EstateManage/estate-addnew" target="_blank" class="layui-btn layui-btn-danger AddData" style="background-color: #BC0000;">新增一手代理楼盘</a>
                        }
                        <a href="/EstateManage/estate-add" target="_blank" class="layui-btn layui-btn-danger AddData" style="background-color: #BC0000;">新增二手楼盘</a>
                        <div id="ImportEstate" style="float:left;margin-left:20px;">
                            <!--用来存放item-->
                            <div class="filePicker">导入楼盘数据</div>
                            <div id="fileList" class="uploader-list"></div>
                        </div>
                        @*<button class="layui-btn layui-btn-danger EditData" style="background-color: #A0A0A0;">导入楼盘数据</button>
                        <input type="file" class="insertData" />*@
                    </div>
                    <hr>
                    <div style="text-align: left;">
                        @if (Config.Instance.BizUnit.DefControl.DisIsPublic)
                        {
                        <span class="layui-btn layui-btn-danger f_r_red setIsPublic" style="margin:auto 10px;">设置公共盘</span>
                        }

                        <span class="layui-btn layui-btn-danger MoveData">转移区域</span>
                        <span class="lockType">
                                <input type="radio" name="IsLock" value="all" title="全部" checked="" lay-filter="IsLockType" />
                                <input type="radio" name="IsLock" value="true" title="已锁定" lay-filter="IsLockType" />
                                <input type="radio" name="IsLock" value="false" title="未锁定" lay-filter="IsLockType" />
                            </span>
                        @if (Config.Instance.BizUnit.DefControl.DisIsPublic)
                        {
                        <span class="chkSeltBox">
                                    <input type="checkbox" name="IsPublic" value="true" title="公共盘" lay-filter="IsPublic" />
                                </span>
                        }
                        @if (Config.Instance.BizUnit.DefControl.DisNewProp)
                        {
                        <button class="btn_red onechange" lay-filter="OneChangeTwo" style="float:right;margin-right:8px;">转为二手楼盘</button>
                        }
                    </div>
                </div>

                <div class="c-table" id="lp_table">
                    <div class="layui-form">
                        <table class="layui-table estate_list_table" lay-even="" lay-skin="nob">
                            <thead>
                            <tr>
                                <th>
                                    <input type="checkbox" name="" class="estateItemAll" lay-skin="primary" lay-filter="estateChooseAll">
                                </th>
                                <th>楼盘编号</th>
                                <th>楼盘名称</th>
                                <th>城区</th>
                                <th>地理片区</th>
                                <th>板块</th>
                                <th>详细地址</th>
                                <th>竣工年代</th>
                                <th>照片</th>
                                <th>住宅户数</th>
                                <th>栋座数量</th>
                                <th>户型图锁定</th>
                                <th>状态</th>
                                @if (Config.Instance.BizUnit.DefControl.DisIsPublic)
                                {
                                <th>公共盘</th>
                                }
                                <th>操作</th>
                            </tr>
                            </thead>
                            <tbody></tbody>
                        </table>

                    </div>
                </div>
                <div id="page">
                </div>
            </div>
            <div class="MoveDataHtml" style="display:none;">
                <form class="layui-form layui-form-pane" action="" style="width: 90%; margin: auto; margin-top: 35px;">
                    <blockquote class="layui-elem-quote">注意：只能够在所属的当前行政区下变更。</blockquote>
                    <div class="layui-form-item">
                        <label class="layui-form-label"><span class="icon-must">*</span>地理片区</label>
                        <div class="layui-input-block">
                            <select name="ZoneID" lay-verify="required">
                                <option value="all">-请选择-</option>
                            </select>
                        </div>
                    </div>
                    <div class="layui-form-item">
                        <label class="layui-form-label"><span class="icon-must">*</span>所属板块</label>
                        <div class="layui-input-block">
                            <select name="GscopeID" lay-verify="required">
                                <option value="all">-请选择-</option>
                            </select>
                        </div>
                    </div>
                    <div class="btnGroup_opData">
                        <button class="layui-btn layui-btn-danger " lay-submit_ext="" lay-filter="movesubmit" style="background-color: #BC0000;">提 交 </button>
                        <div class="layui-btn  cancelAdd moveCancel" style="background-color: #E5E5E5; color: black;">取 消 </div>
                    </div>
                </form>
            </div>
            @if (Config.Instance.BizUnit.DefControl.DisIsPublic)
            {
            <div class="setIsPublicHtml" style="display:none;">
                <div class="layui-form layui-form-pane" style="width: 90%; margin: auto; margin-top: 35px;">
                    <input type="checkbox" name="IsPublic" lay-skin="primary" value="true" title="是否设置公共盘">
                    <div class="layui-unselect layui-form-checkbox checkbox">
                        <i class="layui-icon"></i>
                    </div>
                    <div class="btnGroup_opData" style="margin:30px 15px 0px 5px;">
                        <button class="layui-btn layui-btn-danger " lay-submit_ext="" lay-filter="isPublicsubmit" style="background-color: #BC0000;">确&nbsp; &nbsp;定 </button>
                        <div class="layui-btn  isPublicCancel" style="background-color: #E5E5E5; color: black;">取&nbsp; &nbsp;消</div>
                    </div>
                </div>
            </div>
            }
        </div>

        <script>

            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form();
            });


            //切换选项卡
            $(".look-1").show();
            $(".rdo_look").change(function () {
                var itemID = $(this).attr("itemid");
                $(".look-1,.look-2,.look-3").hide();
                $("." + itemID).show();
            });

        </script>

    </div>

</div>
</body>

<script src="/static/js/Estate/EstateMgrHome.js"></script>
<script type="text/x-jquery-tmpl" id="ImportEstateTableTD">
        <table class="layui-table UpErrorTb" lay-even="" lay-skin="nob">
            <thead>
                <tr>
                    <th>excel行号</th>
                    <th>楼盘编号</th>
                    <th>楼盘名称</th>
                    <th>栋座名称</th>
                    <th>房号</th>
                    <th>楼层</th>
                    <th>总楼层</th>
                    <th>面积</th>
                    <th>套内面积</th>
                    <th>错误类型</th>
                </tr>
            </thead>
            <tbody></tbody>
        </table>
    </script>
<script type="text/x-jquery-tmpl" id="ImportEstateItemTD">
        <tr>
            <td>${LineNo}</td>
            <td>${EstateCode}</td>
            <td>${EstateName}</td>
            <td>${BuildingName}</td>
            <td>${HouseNo}</td>
            <td>${Floor}</td>
            <td>${FloorAll}</td>
            <td>${Square}</td>
            <td>${InsideSquare}</td>
            <td>${ImportEstateErrorType}</td>
        </tr>
    </script>
<script type="text/x-jquery-tmpl" id="EstateMgrHomeTD" length="13">
        <tr>
            <td style="width:10px">
                <input type="checkbox" name="" lay-skin="primary" class="btnValue estateItem" estateid="${EstateID}" districtid="${DistrictID}" marketleave="${MarketLevel}" lay-filter="estateItemSelt">
                <div class="layui-unselect layui-form-checkbox checkbox e_seltChecked" estateid="${EstateID}" lay-skin="primary">
                    <i class="layui-icon"></i>
                </div>
            </td>
            <td style="width:110px">${EstateCode}</td>
            <td style="min-width:105px"><a href="@(Url.Action("estate-details") + "/${EstateID}")" target="_blank" class="LookDetails">${EstateName}</a></td>
            <td style="white-space: nowrap;width:20px">${DistrictName}</td>
            <td style=" ">${ZoneName}</td>
            <td style="">${GscopeName}</td>
            <td style="min-width:180px; max-width:300px">${DetailAddress}</td>
            <td style="white-space: nowrap; width: 20px">${CompletedYear}</td>
            <td style="white-space: nowrap; width: 20px">${ImgNum}</td>
            <td style="white-space: nowrap; width: 20px; padding:6px 0px;">${HouseNum}</td>
            <td style="white-space: nowrap; width: 20px; padding: 6px 0px;">${BuildingNum}</td>

            <td style="white-space: nowrap; width: 20px">
                {{if IsHouseTypeImgLock }}
                是
                {{else}}
                否
                {{/if}}
            </td>
            <td style="white-space: nowrap; width: 20px">${IsLock}</td>

                <td>
                    {{if IsPublic }}
                    是
                    {{else}}
                    否
                    {{/if}}
                </td>
            <td style="white-space: nowrap; width: 20px" class="nowarp">
                {{if MarketLevel==@((int)MarketLevel.XinFang)}}
                <a target="_blank" href="@(Url.Action("estate-edit-basenew", "EstateManage") + "/${EstateID}")">
                    <span class="layui-btn layui-btn-primary layui-btn-small op-edit">编辑</span>
                </a>
                {{else}}
                <a target="_blank" href="@(Url.Action("estate-edit-base", "EstateManage") + "/${EstateID}")">
                    <span class="layui-btn layui-btn-primary layui-btn-small op-edit">编辑</span>
                </a>
                {{/if}}
                <button class="layui-btn layui-btn-primary  layui-btn-small op-del" estateid="${EstateID}">删除</button>
            </td>
        </tr>
    </script>
</html>