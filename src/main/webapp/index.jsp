<%@include file="taglib.jsp"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<%@include file="head.jsp"%>

<body>

<main class="landing-page">

    <div class="landing-card">

        <div class="landing-brand">
            <h1>Yarn Stash</h1>
            <p>STASH · CREATE · INSPIRE</p>
        </div>

        <div class="landing-welcome">
            <h2>Welcome, Creators!</h2>

            <p class="landing-tagline">
                More creating. Less searching.
            </p>

            <p class="landing-description">
                A cozy little space for all things yarn.
            </p>
        </div>

        <div class="landing-features">

            <div class="landing-feature">
                <i class="bi bi-basket" aria-hidden="true"></i>
                <span>Organize your yarn collection</span>
            </div>

            <div class="landing-feature">
                <i class="bi bi-journal-bookmark" aria-hidden="true"></i>
                <span>Track your creative projects</span>
            </div>

            <div class="landing-feature">
                <i class="bi bi-search" aria-hidden="true"></i>
                <span>Discover new crochet patterns</span>
            </div>

        </div>

        <c:choose>
            <c:when test="${empty sessionScope.userName}">
                <a href="logIn" class="btn btn-primary landing-button">
                    Log In / Register
                </a>
            </c:when>
            <c:otherwise>
                <a href="dashboard" class="btn btn-primary landing-button">
                    Go to Dashboard
                </a>
            </c:otherwise>
        </c:choose>

        <p class="landing-message">
            Your next creation starts here.
        </p>

    </div>

    <p class="dashboard-footer">
        Life is better with a little more yarn.
    </p>

</main>

</body>
</html>