<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<el-aside style="width: 64px;background-color: #FFFFFF">
    <div>
        <ul>
            <li class="el-menu-item" v-for="(item, index) in menus" :key="index">
                <el-popover visible-arrow="false" placement="right-start" :width="200" trigger="hover">
                    <div class="test">
                        <ul>
                            <li :class="{hoverStyle: pickedIndex == index}"
                                v-for="(m, index) in item.menus" :key="index"
                                @click="jumpUrl(m.menuUrl)"
                                @mouseenter="hoverEven(index)">
                                <div class="menuItem">{{m.menuName}}</div>
                            </li>
                        </ul>
                    </div>
                    <div slot="reference">
                        <div class="el-icon-collection"></div>
                        <div style="width: 34px;white-space: normal;font-size: 12px;margin-top: 4px;line-height: 16px;font-weight: 700;">{{item.navigationName}}</div>
                    </div>
                </el-popover>
            </li>
        </ul>
    </div>
</el-aside>