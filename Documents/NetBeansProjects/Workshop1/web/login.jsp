<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html><head><title>Login</title><link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body style="max-width:380px">
<h2>Mobile Management - Login</h2>
<c:if test="${not empty ERROR}"><div class="err"><c:out value="${ERROR}"/></div></c:if>
<c:if test="${not empty param.error}"><div class="err"><c:out value="${param.error}"/></div></c:if>
<form action="LoginServlet" method="post">
  User ID<br><input name="userId" value="<c:out value='${param.userId}'/>" style="width:100%"><br>
  Password<br><input type="password" name="password" style="width:100%"><br><br>
  <button type="submit">Login</button>
</form>
</body></html>
