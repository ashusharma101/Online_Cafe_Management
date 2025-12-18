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
<%
String login=(String)session.getAttribute("login");
if(login==null){
	request.setAttribute("errmsg", "please login to have a better experience");
}

%>
<jsp:include page="Header.jsp"></jsp:include>
<jsp:include page="Message.jsp"></jsp:include>
<table class ="table table-success">
<tr>
<th>Food Id</th>
<th>Food Name</th>
<th>Food Type</th>
<th>Food Category</th>
<th>Food Description</th>
<th>Food Price</th>
<th>Image</th>
<%if (login!=null){ %>
<th colspan="3">Action</th>
<%} %>
</tr>

<c:forEach var="f" items="${list}">
<tr>

<td>${f.foodId}</td>
<td>${f.foodName}</td>
<td>${f.foodType }</td>
<td>${f.foodCategory}</td>
<td>${f.foodDesc}</td>
<td>${f.foodPrice}</td>
<td><img src="images/${f.image}" height="100px" width="100px"></td>
<%if(login!=null && login.equals("admin")) {%>
<td><a class="btn btn-warning" href="FoodServlet?process=updateFood&foodId=${f.foodId }">Update</a></td>
<td><a class="btn btn-danger"href="FoodServlet?process=deleteFood&foodId=${f.foodId }">Delete</a></td>

<%} else if(login!=null && login.equals("customer")){ %>
<td><a class="btn btn-success"href="CartServlet?process=addToCart&foodId=${f.foodId }" >Add to Cart</a></td>
<%} %>
</tr>
</c:forEach>
</table>
<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>