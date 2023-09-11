<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<div class="layui-inline urbanRow">
    <div class="flexStyle widthLeft" >
        <p id="lableTop" >城区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="webDistrictID" id="webDistrictID" lay-verify="required"
            lay-filter="webDistrictID">
        <option value="">城区</option>
    </select>
    <div class="flexStyle widthRight" >
        <p id="lableTop-two" >片区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="zoneID" id="zoneID" lay-verify="required"
            lay-filter="zoneID">
        <option value="">片区</option>
    </select>
</div>