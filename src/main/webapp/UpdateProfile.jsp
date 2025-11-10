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

 String data=(String)request.getAttribute("msg");
String fname=(String)request.getAttribute("fname");
UserBean ub=(UserBean)application.getAttribute("UserBean");
out.println("This session belongs to "+fname);
out.println(data+"<br>");


%>
<a href="view"> View Profile</a><br>

<a href="logout">LogOut</a>

</body>
</html>