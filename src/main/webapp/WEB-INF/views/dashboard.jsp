<%--
  Created by IntelliJ IDEA.
  User: upekhansaja
  Date: 2026-12-24
  Time: 10:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="bank" uri="http:/wcd.jiat.lk/bank" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Dashboard — ${initParam.bankName}</title>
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

    <c:if test="${not empty sessionScope.flash}">
        <div class="alert alert-success">
            <c:out value="${sessionScope.flash}"/>
        </div>
        <c:remove var="flash" scope="session"/>
    </c:if>

    <c:if test="${not empty requestScope.error}">
        <div class="alert alert-error">
            <c:out value="${requestScope.error}"/>
        </div>
    </c:if>

    <h1>Welcome, <c:out value="${sessionScope.user.username}"/></h1>
    <p class="muted">You have ${accounts.size()} account(s).</p>

    <div class="account-grid">
        <c:forEach var="acc" items="${requestScope.accounts}">
            <div class="account-card">
                <div class="account-head">
                    <h3>${acc.accType}</h3>
                    <span class="muted">${acc.accNo}</span>
                </div>
                <div class="account-balance">
                    <bank:Money value="${acc.accBalance}"/>
                </div>
                <div class="account-actions">
                    <a class="btn"
                       href="${pageContext.request.contextPath}/accounts/details?account=${acc.accNo}">
                        View activity
                    </a>
                    <a class="btn"
                       href="${pageContext.request.contextPath}/accounts/deposit?account=${acc.accNo}">
                        Deposit
                    </a>
                    <a class="btn"
                       href="${pageContext.request.contextPath}/accounts/withdraw?account=${acc.accNo}">
                        Withdraw
                    </a>
                </div>
            </div>
        </c:forEach>
    </div>

    <c:if test="${empty requestScope.accounts}">
        <p class="muted">No accounts yet.</p>
    </c:if>

</main>

<footer class="footer">
    &copy; ${initParam.bankName} — Web Component Development teaching project
</footer>

</body>
</html>