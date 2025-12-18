<%@page import="java.time.format.DateTimeFormatter" %>
<%@page import="POJO.OrderFood" %>
<%@page import="java.util.List" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>
<jsp:include page="Header.jsp"></jsp:include>
<table class="table table-success" style="text-align:center">
<tr>
<th>Order Id</th>
<th>Order Date</th>
<th>Total Bill</th>
<th>Order Status</th>
<th>Action</th>
</tr>
<%
List<OrderFood> olist=(List<OrderFood>)session.getAttribute("olist");
for(OrderFood o:olist){
%>
<tr>
<th><%=o.getOrderId()%></th>
<th>
<%= o.getOrderDate().format(DateTimeFormatter.ofPattern("dd-LLL-yyyy HH:mm:ss")) %>

</th>
<th><%=o.getTotalBill() %></th>
<th><%=o.getOrderStatus() %></th>
<th><a href="OrderServlet?process=getDetails&orderId=<%=o.getOrderId() %>">Details</a></th>
<%} %>
</table>
<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>