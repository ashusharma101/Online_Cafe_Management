<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<%
String msg=(String)request.getAttribute("msg");
String errmsg=(String)request.getAttribute("errmsg");
%>
</head>
<body>
<% if(msg!=null){ %>
<h3><%=msg %></h3>

<% }else if(errmsg!=null) {%>
<h3><%=errmsg %></h3>
<%} %>
</body>
</html>