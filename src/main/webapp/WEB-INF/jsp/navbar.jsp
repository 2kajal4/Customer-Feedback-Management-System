<%@ taglib uri="jakarta.tags.core" prefix="c" %>


<nav class="navbar navbar-expand-lg navbar-dark bg-dark">

    <div class="container-fluid">

        <a class="navbar-brand" href="#">FeedbackApp</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"

                data-bs-target="#navbarNav">

            <span class="navbar-toggler-icon"></span>

        </button>

        <div class="collapse navbar-collapse" id="navbarNav">

            <ul class="navbar-nav me-auto">



                <!-- User Feedback -->

                <c:if test="${sessionScope.loggedUser.role == 'USER'}">

                    <li class="nav-item">

                        <a class="nav-link" href="/feedback">Submit Feedback</a>

                    </li>

                </c:if>

                <!-- Admin Dashboard -->

                <c:if test="${sessionScope.loggedUser.role == 'ADMIN'}">

                    <li class="nav-item">

                        <a class="nav-link" href="/admin/dashboard">Dashboard</a>

                    </li>

                </c:if>
            </ul>

            <span class="navbar-text text-white me-3">

                👤 ${sessionScope.loggedUser.username}

                (${sessionScope.loggedUser.role})

            </span>

            <a href="/logout" class="btn btn-outline-light btn-sm">Logout</a>

        </div>

    </div>

</nav>