<%--
  Created by IntelliJ IDEA.
  User: upekhansaja
  Date: 2026-12-24
  Time: 10:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error — ${initParam.bankName}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
</head>
<body>
<main class="container">
    <h1>500 — Something went wrong</h1>
    <p>We have logged the error. Please try again later.</p>
    <a class="btn" href="${pageContext.request.contextPath}/dashboard">
        Back to dashboard
    </a>
</main>
</body>
</html>