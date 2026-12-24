<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="bank" uri="http:/wcd.jiat.lk/bank" %>
<%@ taglib prefix="simpleBank" uri="http:/wcd.jiat.lk/simple-bank" %>
<html>
<head>
    <title>Custom Bank Tags</title>
</head>
<body>

<h2>Classic Tag — Money</h2>

<bank:Money value="25000.00"/>
<br/>
<bank:Money value="250.50"/>
<br/>
<bank:Money value="400000.00"/>

<hr>

<h2>Simple Tag — TxBadge</h2>

<simpleBank:txBadge transaction="${depositTx}"/>
<simpleBank:txBadge transaction="${withdrawTx}"/>
<simpleBank:txBadge transaction="${transferTx}"/>

</body>
</html>