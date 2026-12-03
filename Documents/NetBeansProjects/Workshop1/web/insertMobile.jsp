<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${sessionScope.USER.role != 2}"><c:redirect url="login.jsp"/></c:if>
<!DOCTYPE html>
<html><head><title>Insert Mobile</title><link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body style="max-width:520px">
<div class="bar"><h2>Add New Mobile</h2><a href="SearchMobileServlet">Back to list</a></div>
<c:forEach var="e" items="${ERRORS}"><div class="err"><c:out value="${e}"/></div></c:forEach>
<form action="InsertMobileServlet" method="post">
  Mobile ID<br><input name="mobileId" maxlength="10" value="<c:out value='${param.mobileId}'/>"><br>
  Mobile name<br><input name="mobileName" maxlength="20" value="<c:out value='${param.mobileName}'/>"><br>
  Description<br><input name="description" maxlength="250" style="width:100%" value="<c:out value='${param.description}'/>"><br>
  Price<br><input name="price" value="<c:out value='${param.price}'/>"><br>
  Year of production<br><input name="yearOfProduction" value="<c:out value='${param.yearOfProduction}'/>"><br>
  Quantity<br><input name="quantity" value="<c:out value='${param.quantity}'/>"><br>
  Not sale<br><select name="notSale">
    <option value="0" ${param.notSale == '1' ? '' : 'selected'}>0 - Sale</option>
    <option value="1" ${param.notSale == '1' ? 'selected' : ''}>1 - Not sale</option></select><br><br>
  <button type="submit">Insert</button>
</form>
</body></html>
