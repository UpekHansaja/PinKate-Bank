<%--
  Created by IntelliJ IDEA.
  User: upekhansaja
  Date: 2026-12-24
  Time: 10:17
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Withdraw — ${initParam.bankName}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
</head>
<body>

<header class="topbar">
    <div class="brand">${initParam.bankName}</div>
    <nav>
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/transfer">Transfer</a>
        <span class="who">${sessionScope.user.username}</span>
        <form method="post"
              action="${pageContext.request.contextPath}/logout"
              class="inline">
            <button type="submit" class="link-btn">Logout</button>
        </form>
    </nav>
</header>

<main class="container">

    <c:if test="${not empty requestScope.error}">
        <div class="alert alert-error">
            <c:out value="${requestScope.error}"/>
        </div>
    </c:if>

    <h1>Withdraw from <code>${requestScope.account}</code></h1>

    <form method="post"
          action="${pageContext.request.contextPath}/accounts/withdraw"
          class="form">
        <input type="hidden" name="account" value="${requestScope.account}">

        <label for="amount">Amount (LKR)</label>
        <input id="amount" name="amount" type="number"
               step="0.01" min="0.01" required>

        <label for="remark">Remark (optional)</label>
        <input id="remark" name="remark" type="text" maxlength="120">

        <button type="submit">Withdraw</button>
        <a class="btn btn-secondary"
           href="${pageContext.request.contextPath}/accounts/details?account=${requestScope.account}">
            Cancel
        </a>
    </form>

</main>

<footer class="footer">
    &copy; ${initParam.bankName} — Web Component Development teaching project
</footer>

</body>
</html>
