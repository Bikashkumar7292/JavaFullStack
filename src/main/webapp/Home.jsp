<%@page import="com.nit.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%

UserBean ub=(UserBean)application.getAttribute("UserBean");
out.println("Welcome  "+ub.getU_fname()+"   !!!! <br><br>");

%>
<a href="view">View profile</a><br><br>
<a href="edit">Edit profile</a><br><br>
<a href="logout"> LogOut</a><br><br>

</body>
</html>