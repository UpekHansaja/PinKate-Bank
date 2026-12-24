<%--
  Created by IntelliJ IDEA.
  User: upekhansaja
  Date: 2026-12-24
  Time: 10:17
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="bank" uri="http:/wcd.jiat.lk/bank" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Transfer — ${initParam.bankName}</title>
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

    <h1>Transfer funds</h1>

    <form method="post"
          action="${pageContext.request.contextPath}/transfer"
          class="form">

        <label for="fromAccount">From</label>
        <select id="fromAccount" name="fromAccount" required>
            <c:forEach var="acc" items="${requestScope.accounts}">
                <option value="${acc.accNo}">
                        ${acc.accNo} — ${acc.accType}
                    (<bank:Money value="${acc.accBalance}"/>)
                </option>
            </c:forEach>
        </select>

        <label for="toAccount">To (account number)</label>
        <input id="toAccount" name="toAccount" type="text" required
               placeholder="AC-100002">

        <label for="amount">Amount (LKR)</label>
        <input id="amount" name="amount" type="number"
               step="0.01" min="0.01" required>

        <label for="remark">Remark (optional)</label>
        <input id="remark" name="remark" type="text" maxlength="120">

        <button type="submit">Send transfer</button>
        <a class="btn btn-secondary"
           href="${pageContext.request.contextPath}/dashboard">Cancel</a>
    </form>

</main>

<footer class="footer">
    &copy; ${initParam.bankName} — Web Component Development teaching project
</footer>

</body>
</html>