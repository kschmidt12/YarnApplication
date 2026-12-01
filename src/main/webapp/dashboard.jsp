<%@include file="taglib.jsp"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<%@include file="head.jsp"%>

<body>

<%@include file="header.jsp"%>

<div class="container dashboard">

    <div class="dashboard-welcome">
        <h1>Welcome, <c:out value="${empty name ? sessionScope.userName : name}"/>!</h1>
        <p>A cozy little home for all your creative adventures.</p>
        <p>What would you like to create today?</p>
    </div>

    <div class="row g-4">

        <div class="col-md-4">
            <div class="dashboard-card">
                <div class="dashboard-icon">
                    <i class="bi bi-basket" aria-hidden="true"></i>
                </div>
                <h2>My Stash</h2>
                <p>Organize your yarn and keep track of what you have.</p>
                <a href="viewYarn" class="btn btn-primary">
                    View Stash
                </a>
            </div>
        </div>

        <div class="col-md-4">
            <div class="dashboard-card">
                <div class="dashboard-icon">
                    <i class="bi bi-journal-bookmark" aria-hidden="true"></i>
                </div>
                <h2>My Projects</h2>
                <p>Keep track of your works in progress and finished creations.</p>
                <a href="viewProject" class="btn btn-primary">
                    View Projects
                </a>
            </div>
        </div>

        <div class="col-md-4">
            <div class="dashboard-card">
                <div class="dashboard-icon">
                    <i class="bi bi-search" aria-hidden="true"></i>
                </div>
                <h2>Find Patterns</h2>
                <p>Discover something new to make with the yarn you already own.</p>
                <a href="findProjects" class="btn btn-primary">
                    Find Patterns
                </a>
            </div>
        </div>

    </div>

    <p class="dashboard-footer">
        Life is better with a little more yarn.
    </p>

</div>

</body>
</html>