<%--
  Created by IntelliJ IDEA.
  User: upekhansaja
  Date: 2026-12-24
  Time: 10:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login — ${initParam.bankName}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
</head>
<body class="login-page">
<div class="login-card">
    <h1>${initParam.bankName}</h1>
    <p class="muted">Sign in to your account</p>

    <c:if test="${not empty requestScope.error}">
        <div class="alert alert-error"><c:out value="${requestScope.error}"/></div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/login">
        <label for="username">Username</label>
        <input id="username" name="username" type="text"
               value="<c:out value='${requestScope.lastUsername}'/>" required>

        <label for="password">Password</label>
        <input id="password" name="password" type="password" required>

        <button type="submit">Sign in</button>
    </form>

    <p class="hint">
        Demo accounts: <code>buddhima / 1234</code> &nbsp;·&nbsp;
        <code>hiruka / xyz</code> &nbsp;·&nbsp;
        <code>kehan / abcd</code> &nbsp;·&nbsp;
        <code>admin / admin</code>
    </p>
</div>
</body>
</html>