
<%@include file="taglib.jsp"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<%@include file="head.jsp"%>

<body>
<%@include file="header.jsp"%>

<div class="container mt-5 text-center">
    <h1 class="display-1">403</h1>
    <h2>That's not your skein!</h2>

    <p>You do not have permission to access this item.</p>

    <a href="${pageContext.request.contextPath}/dashboard"
       class="btn btn-primary">Back to Dashboard</a>
</div>