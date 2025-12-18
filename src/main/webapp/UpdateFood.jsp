<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
<form action="FoodServlet" method="post">
<input type="hidden" name="process" value="editFood">
<table class="table table-sucsess">


<tr>
<td>FoodName </td>
<td><input type="text" name="foodName" value="${fobj.foodName}"  class="form-control"></td>
</tr>

<tr>
<td>FoodId </td>
<td><input type="text" name="foodId" value="${fobj.foodId}" readonly="readonly" class="form-control"></td>
</tr>

<tr>
<td>foodType </td>
<td><input type="text" name="foodType" value="${fobj.foodType}"class="form-control"></td>
</tr>
<tr>
<td>foodCategory </td>
<td><input type="text" name="foodCategory" value="${fobj.foodCategory}"class="form-control"></td>
</tr>

<tr>
<td>foodDesc </td>
<td><input type="text" name="foodDesc" value="${fobj.foodDesc}" class="form-control"></td>
</tr>

<tr>
<td>foodPrice </td>
<td><input type="text" name="foodPrice" value="${fobj.foodPrice}" class="form-control"></td>
</tr>

<tr>
<td>image </td>
<td><input type="file" name="image" value="${fobj.image}" class="form-control"></td>
</tr>

<tr>
<td><input type="submit" value="UpdateFood" class="btn btn-success"></td>
<td><input type="reset" value="Clear" class="btn btn-danger"></td>
</tr>

</table>
</form>
<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>