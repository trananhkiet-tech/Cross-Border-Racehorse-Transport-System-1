<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${sessionScope.USER.role != 0}"><c:redirect url="login.jsp"/></c:if>
<!DOCTYPE html>
<html><head><title>User</title><link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<div class="bar"><h2>Search Mobile by Price</h2>
  <div>Welcome, <b><c:out value="${sessionScope.USER.fullName}"/></b> |
  <a href="ViewCartServlet">Cart (${empty sessionScope.CART ? 0 : sessionScope.CART.size()})</a> | <a href="LogoutServlet">Logout</a></div></div>
<c:if test="${not empty ERROR}"><div class="err"><c:out value="${ERROR}"/></div></c:if>
<c:if test="${not empty param.msg}"><div class="msg"><c:out value="${param.msg}"/></div></c:if>
<form action="SearchByPriceServlet" method="get">
  Min price <input name="minPrice" size="8" value="<c:out value='${param.minPrice}'/>">
  Max price <input name="maxPrice" size="8" value="<c:out value='${param.maxPrice}'/>">
  <button type="submit">Search</button>
</form>
<c:if test="${not empty LIST}">
<table>
  <tr><th>ID</th><th>Name</th><th>Description</th><th>Year</th><th>Price</th><th>Stock</th><th>Add to cart</th></tr>
  <c:forEach var="m" items="${LIST}">
  <tr>
    <td><c:out value="${m.mobileId}"/></td><td><c:out value="${m.mobileName}"/></td>
    <td><c:out value="${m.description}"/></td><td>${m.yearOfProduction}</td><td>${m.price}</td><td>${m.quantity}</td>
    <td>
      <c:choose>
        <c:when test="${m.notSale}">Not for sale</c:when>
        <c:when test="${m.quantity <= 0}">Out of stock</c:when>
        <c:otherwise>
          <form class="inline" action="AddToCartServlet" method="post">
            <input type="hidden" name="mobileId" value="<c:out value='${m.mobileId}'/>">
            <input type="hidden" name="minPrice" value="<c:out value='${param.minPrice}'/>">
            <input type="hidden" name="maxPrice" value="<c:out value='${param.maxPrice}'/>">
            <input name="quantity" value="1" size="3"><button type="submit">Add</button></form>
        </c:otherwise>
      </c:choose>
    </td>
  </tr>
  </c:forEach>
</table>
</c:if>
<c:if test="${empty LIST and not empty param.minPrice and empty ERROR}"><p>No mobile found in this price range.</p></c:if>
</body></html>
