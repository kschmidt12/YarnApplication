<%@include file="taglib.jsp"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<%@include file="head.jsp"%>

<body>
<%@include file="header.jsp"%>

<div class="container mt-5 text-center">
    <h1 class="display-1">400</h1>
    <h2>Oops! A little tangled up.</h2>

    <p>Some of the information you submitted was invalid.
        Please check your information and try again.</p>

    <a href="${pageContext.request.contextPath}/dashboard"
       class="btn btn-primary">Back to Dashboard</a>
</div>

</body>
</html>