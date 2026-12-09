<%@include file="taglib.jsp"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<%@include file="head.jsp"%>

<body>
<%@include file="header.jsp"%>

<div class="container mt-5 text-center">
    <h1 class="display-1">404</h1>
    <h2>We've lost the thread!</h2>

    <p>The page or item you are looking for could not be found.</p>

    <a href="${pageContext.request.contextPath}/dashboard"
       class="btn btn-primary">Back to Dashboard</a>
</div>

</body>
</html>
