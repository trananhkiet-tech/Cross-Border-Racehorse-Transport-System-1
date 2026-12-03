<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${sessionScope.USER.role != 0}"><c:redirect url="login.jsp"/></c:if>
<!DOCTYPE html>
<html><head><title>Cart</title><link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<div class="bar"><h2>Shopping Cart</h2>
  <div><a href="user.jsp">Continue shopping</a> | <a href="LogoutServlet">Logout</a></div></div>
<c:if test="${not empty param.msg}"><div class="msg"><c:out value="${param.msg}"/></div></c:if>
<c:if test="${empty ITEMS}"><p>Your cart is empty.</p></c:if>
<c:if test="${not empty ITEMS}">
<table>
  <tr><th>ID</th><th>Name</th><th>Price</th><th>Quantity</th><th>Subtotal</th><th>Remove</th></tr>
  <c:forEach var="i" items="${ITEMS}">
  <tr>
    <td><c:out value="${i.mobileId}"/></td><td><c:out value="${i.mobileName}"/></td>
    <td>${i.price}</td><td>${i.quantity}</td><td>${i.subtotal}</td>
    <td><form class="inline" action="RemoveFromCartServlet" method="post">
        <input type="hidden" name="mobileId" value="<c:out value='${i.mobileId}'/>"><button type="submit">Remove</button></form></td>
  </tr>
  </c:forEach>
  <tr><td colspan="4"><b>Total</b></td><td colspan="2"><b>${TOTAL}</b></td></tr>
</table>
<form action="CheckoutServlet" method="post" style="margin-top:12px"><button type="submit">Checkout / Store to DB</button></form>
</c:if>
</body></html>
