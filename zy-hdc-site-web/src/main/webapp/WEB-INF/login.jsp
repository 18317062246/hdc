<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>用户登录</title>
    <script src="/static/lib/jquery.min.js"></script>
    <link href="/static/lib/layui/css/layui.css" rel="stylesheet" />
    <script src="/static/lib/layui/layui.js"></script>
    <script src="/static/lib/layui/layui.js"></script>
    <script src="/static/js/Login/UserLogin.js"></script>

    <style>
        body, html {
            width: 100%;
            height: 100%;
            overflow: hidden;
            padding: 0px;
            margin: 0px;
        }

        .Bg {
            height: 100%;
            width: 100%;
        }

        .LoginPanel {
            width: 410px;
            height: 470px;
            background-color: white;
            position: absolute;
            top: 15%;
            right: 20%;
            text-align: center;
            box-shadow: 2px 2px 15px gray;
            border-radius: 5px;
        }

        .HdcLogo {
            width: 350px;
            margin: 38px;
        }

        .UserName, .PassWord {
            background-color: #F4F7F9;
            border: none;
            width: 290px;
            height: 42px;
            margin: auto;
            font-family: "微软雅黑";
            font-size: 16px;
            line-height:42px
        }

        .UserName {
            margin-top: 15px;
            margin-bottom: 20px;
        }

        .LoginBtn {
            cursor: pointer;
            position: absolute;
            bottom: 86px;
            left: 114px;
        }

        .LoginBtn:hover {
            filter: saturate(2);
            -webkit-filter: saturate(2);
        }

        .icon_user, .icon_pwd {
            width: 44px;
            height: 42px;
            background: #F4F7F9;
            position: relative;
            top: 26px;
            top:-3px\0;
            *border: solid 1px #E4E4E4;
        }

        :root .icon_user {
            position: relative;
            top: -2px;
        }

        :root .icon_pwd {
            position: relative;
            top: -2px;
        }

        .PassWord:focus, .UserName:focus {
            border: solid 0px;
            outline: none;
        }
        .ErrorText {
            border: solid 1px #FCCF74;
            width: 340px;
            height: 35px;
            margin: auto;
            line-height: 35px;
            margin-top: 11px;
            background-color: #FFF6E4;
            color: #FD8000;
            font-size: 14px;
            display:none
        }

    </style>
</head>
<body>
<div class="bodyMain">
    <img src="/static/img/LoginBG.jpg" class="Bg" />
    <div class="LoginPanel">
        <img src="/static/img/hdc.png" class="HdcLogo" />
        <img src="/static/img/icon_user.png" class="icon_user" /><input class="UserName" type="text" placeholder="请输入员工号" /> <br><br>
        <img src="/static/img/icon_pwd.png" class="icon_pwd" /><input class="PassWord" type="password" placeholder="请输入密码" />
        <div class="ErrorText">登录失败！</div>
        <img src="/static/img/LoginBtn.png" class="LoginBtn" />
    </div>
</div>
</body>
</html>