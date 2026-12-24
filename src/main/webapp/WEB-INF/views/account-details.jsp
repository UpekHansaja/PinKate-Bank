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
<%@ taglib prefix="simpleBank" uri="http:/wcd.jiat.lk/simple-bank" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Account Details — ${initParam.bankName}</title>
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

    <h1>${requestScope.account.accType}
        <span class="muted">(${requestScope.account.accNo})</span>
    </h1>
    <p class="big-balance">
        <bank:Money value="${requestScope.account.accBalance}"/>
    </p>

    <div class="actions">
        <a class="btn"
           href="${pageContext.request.contextPath}/accounts/deposit?account=${requestScope.account.accNo}">
            Deposit
        </a>
        <a class="btn"
           href="${pageContext.request.contextPath}/accounts/withdraw?account=${requestScope.account.accNo}">
            Withdraw
        </a>
        <a class="btn"
           href="${pageContext.request.contextPath}/dashboard">Back</a>
    </div>

    <h2>Transaction history</h2>
    <c:choose>
        <c:when test="${empty requestScope.transactions}">
            <p class="muted">No transactions.</p>
        </c:when>
        <c:otherwise>
            <table class="tx-table">
                <thead>
                <tr>
                    <th>When</th>
                    <th>Type</th>
                    <th>Remark</th>
                    <th class="num">Amount</th>
                    <th class="num">Balance after</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="tx" items="${requestScope.transactions}">
                    <tr>
                        <td>${tx.timestamp}</td>
                        <td><simpleBank:txBadge transaction="${tx}"/></td>
                        <td><c:out value="${tx.remark}"/></td>
                        <td class="num"><bank:Money value="${tx.amount}"/></td>
                        <td class="num"><bank:Money value="${tx.balanceAfter}"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

</main>

<footer class="footer">
    &copy; ${initParam.bankName} — Web Component Development teaching project
</footer>

</body>
</html>
