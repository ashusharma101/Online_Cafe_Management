<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>

<jsp:include page="Header.jsp"></jsp:include>

<form action="LoginServlet" method="post">

<table class="table table-success">

<tr>

<td>Email:</td>
<td><input type="email" name="email" class="form-control"></td>
</tr>

<tr>
<td>Password:</td>
<td><input type="password" name="password" class="form-control"></td>
</tr>


<tr>
<td><input type="submit" value="Login" class="btn btn-success"></td>
<td><input type="reset"  value="Clear" class="btn btn-warning"></td>
</tr>

</table>

</form>


<jsp:include page="Footer.jsp"></jsp:include>

</body>
</html>