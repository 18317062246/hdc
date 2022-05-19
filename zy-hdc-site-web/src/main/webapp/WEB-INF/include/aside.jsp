<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<el-aside style="width: 64px;">
    <div>
        <ul style="width: 64px;">
            <li class="el-menu-item">
                <el-popover visible-arrow="false" placement="right-start" :width="200" trigger="hover">
                    <div class="test">
                        <ul>
                            <li :class="{hoverStyle: pickedIndex == index}" v-for="(item, index) in listData" :key="index"
                                @click="jumpUrl(index)" @mouseenter="hoverEven(index)">{{item}}</li>
                        </ul>
                    </div>
                    <div slot="reference">
                        <div class="el-icon-collection"></div>
                        <div style="width: 34px;white-space: normal;font-size: 12px;margin-top: 4px;line-height: 16px;font-weight: 700;">楼盘字典</div>
                    </div>
                </el-popover>
            </li>
        </ul>

        <div>
            <a href="/dictionaryManage/index">
                <li class="el-menu-item">
                    <i class="el-icon-date"></i>
                    <div style="width: 34px;white-space: normal;font-size: 12px;margin-top: 4px;line-height: 16px;font-weight: 700;">字典参数</div>
                </li>
            </a>
        </div>
        <div class="menu-wrapper">
            <a href="/bigestate/manage/list">
                <li class="el-menu-item">
                    <div class="el-icon-office-building"></div>
                    <div style="width: 34px;white-space: normal;font-size: 12px;margin-top: 4px;line-height: 16px;font-weight: 700;">大盘列表</div>
                </li>
            </a>
        </div>
        <div class="menu-wrapper">
            <a href="/estateframe/manage/list">
                <li class="el-menu-item">
                    <div class="el-icon-box"></div>
                    <div style="width: 34px;white-space: normal;font-size: 12px;margin-top: 4px;line-height: 16px;font-weight: 700;">楼盘框架</div>
                </li>
            </a>
        </div>
    </div>
</el-aside>