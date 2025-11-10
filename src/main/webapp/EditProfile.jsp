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

%>


<form action="update" method="post">
FirstName : <input type="text" name="f_name" value="<%= ub.getU_fname() %>"><br/><br/>
lastName : <input type="text" name="l_name" value="<%= ub.getU_lname() %>"><br/><br/>
FirstName : <input type="text" name="mail_id" value="<%= ub.getU_mail() %>"><br/><br/>
FirstName : <input type="text" name="phone" value="<%= ub.getU_phone() %>"><br/><br/>
<input type="submit" value="Update">



</form>

</body>
</html>