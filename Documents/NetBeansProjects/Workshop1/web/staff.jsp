<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${sessionScope.USER.role != 2}"><c:redirect url="login.jsp"/></c:if>
<!DOCTYPE html>
<html><head><title>Staff</title><link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<div class="bar"><h2>Staff - Mobile Management</h2>
  <div>Welcome, <b><c:out value="${sessionScope.USER.fullName}"/></b> | <a href="LogoutServlet">Logout</a></div></div>
<c:if test="${not empty ERROR}"><div class="err"><c:out value="${ERROR}"/></div></c:if>
<c:if test="${not empty param.msg}"><div class="msg"><c:out value="${param.msg}"/></div></c:if>
<form action="SearchMobileServlet" method="get">
  <input name="txtSearch" placeholder="Mobile ID or name" value="<c:out value='${param.txtSearch}'/>">
  <button type="submit">Search</button>
  <a href="insertMobile.jsp">+ Add New Mobile</a>
</form>
<c:if test="${empty LIST}"><p>No mobile found.</p></c:if>
<c:if test="${not empty LIST}">
<table>
  <tr><th>Mobile ID</th><th>Name</th><th>Year</th><th>Price</th><th>Description</th><th>Quantity</th><th>Not Sale</th><th>Action</th></tr>
  <c:forEach var="m" items="${LIST}">
  <tr>
    <td><c:out value="${m.mobileId}"/></td>
    <td><c:out value="${m.mobileName}"/></td>
    <td>${m.yearOfProduction}</td>
    <td><input form="u_${m.mobileId}" name="price" value="${m.price}" size="7"></td>
    <td><input form="u_${m.mobileId}" name="description" value="<c:out value='${m.description}'/>" size="24"></td>
    <td><input form="u_${m.mobileId}" name="quantity" value="${m.quantity}" size="4"></td>
    <td><select form="u_${m.mobileId}" name="notSale">
        <option value="0" ${m.notSale ? '' : 'selected'}>0 - Sale</option>
        <option value="1" ${m.notSale ? 'selected' : ''}>1 - Not sale</option></select></td>
    <td>
      <form id="u_${m.mobileId}" class="inline" action="UpdateMobileServlet" method="post">
        <input type="hidden" name="mobileId" value="<c:out value='${m.mobileId}'/>">
        <input type="hidden" name="txtSearch" value="<c:out value='${param.txtSearch}'/>">
        <button type="submit">Update</button></form>
      <form class="inline" action="DeleteMobileServlet" method="post" onsubmit="return confirm('Delete this mobile?')">
        <input type="hidden" name="mobileId" value="<c:out value='${m.mobileId}'/>">
        <input type="hidden" name="txtSearch" value="<c:out value='${param.txtSearch}'/>">
        <button type="submit">Delete</button></form>
    </td>
  </tr>
  </c:forEach>
</table>
</c:if>
</body></html>
