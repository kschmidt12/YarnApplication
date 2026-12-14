<header class="site-header">
    <div class="container header-content">

        <a href="${pageContext.request.contextPath}/dashboard"
           class="site-brand">
            <img src="${pageContext.request.contextPath}/images/yarnLogo.svg"
                 alt="Yarn Stash"
                 class="site-logo">
        </a>

        <nav class="site-nav">
            <a href="${pageContext.request.contextPath}/viewYarn">
                <i class="bi bi-basket"></i> My Stash
            </a>

            <a href="${pageContext.request.contextPath}/viewProject">
                <i class="bi bi-journal-bookmark"></i> My Projects
            </a>

            <a href="${pageContext.request.contextPath}/findProjects">
                <i class="bi bi-search"></i> Find Patterns
            </a>

            <a href="${pageContext.request.contextPath}/logOut">
                <i class="bi bi-box-arrow-right"></i> Log Out
            </a>
        </nav>

    </div>
</header>