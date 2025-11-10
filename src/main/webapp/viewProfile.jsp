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
String fn=(String)request.getAttribute("fname");
out.println("This session beloeg to "+ fn);
String pwd=ub.getU_pass();
String conf=pwd.substring(0,1)+"*****"+pwd.substring(pwd.length()-1);
out.println(ub.getU_name()+" "+conf+ " "+ ub.getU_fname()+" "+ub.getU_lname()+" "+ub.getU_mail()+" "+ub.getU_phone());


%>


<br><br><a href="edit">Edit profile</a><br><br>
<a href="logout"> LogOut</a><br><br>
</body>
</html>