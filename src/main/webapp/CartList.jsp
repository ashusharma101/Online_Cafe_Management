<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
<script src="https://code.jquery.com/jquery-3.6.3.js" integrity="sha256-nQLuAZGRRcILA+6dMBOvcRh5Pe310sBpanc6+QBmyVM=" crossorigin="anonymous"></script>
<script type="text/javascript">
$(function(){
	
	var arr=document.getElementsByClassName("totalPrice");
	var total=0;
	
	for(var i=0; i<arr.length; i++){
		
		total+=parseInt(arr[i].value);
	}
	
	$("#totalBill").val(total);
});


function updateQuantity(element){
	
	var cartid=element.previousSibling.value;
	var quantity=element.value;
	
	if(quantity<1){
		
		element.value=1;
		quantity=1;
	}
	$.post("CartServlet", {"cartid": cartid, "quantity":quantity, "process":"updateCartQuantity"}, function(data, message){
		
		element.nextElementSibling.value=data;
		
		var arr=document.getElementsByClassName("totalPrice");
		var total=0;
		
		for(var i=0; i<arr.length; i++){
			
			total+=parseInt(arr[i].value);
		}
		
		$("#totalBill").val(total);
	});
}
</script>


</head>
<body>
<jsp:include page="Header.jsp"></jsp:include>
<form action="OrderServlet" method="post">
<input type="hidden" name="process" value="PlaceOrder">
<table class="table table-success">

<tr >
    <th >Cart ID</th>
    <th >Food Name</th>
    <th >Quantity </th>
    <th>SubTotal</th>
    <th >Action</th>
</tr>



<c:forEach var="cart" items="${clist}">
<tr>
<td><input type="text" readonly value="${cart.cartid}" name="cartid"></td>
<td><input type="text" readonly value="${cart.fname}" name="fname"></td>
<td><input type="hidden" value="${cart.cartid }">
<input type="number" value="${cart.fquantity}" name="fquantity" onchange="updateQuantity(this)">

</td>
<td>
<input type="text" readonly value="${cart.totalPrice}" class="totalPrice" name="totalPrice">
</td>
<td><a class="btn btn-outline-danger" href="CartServlet?process=deleteCartItems&cartid=${cart.cartid}">Delete</a></td>
</tr>
</c:forEach>
<tr>
    <td colspan="4" style="text-align:right;">
        <strong>Total bill:</strong>
        <input id="totalBill" value="" type="text" readonly="readonly" name="totalBill">
    </td>
</tr>


<tr>
<td colspan="2" style="text-align:right;">
    <a class="btn btn-outline-danger" href="CartServlet?process=clearCart">Clear</a>
</td>

<td colspan="2" style="text-align:Left;"><input class="btn btn-outline-warning" type="submit" value="Order"></td>
</tr>
</table>



</form>



<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>