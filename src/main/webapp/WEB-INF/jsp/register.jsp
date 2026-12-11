```jsp
<%@ page language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>

<head>
    <title>Register</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <jsp:include page="navbar.jsp"/>

    <div class="container mt-5">

        <div class="row justify-content-center">

            <div class="col-md-5">

                <div class="card shadow">

                    <div class="card-body">

                        <h3 class="text-center mb-3">Register</h3>

                        <form action="/register" method="post">

                            <!-- Username -->
                            <div class="mb-3">

                                <label>Username</label>

                                <input type="text"
                                       name="username"
                                       class="form-control"
                                       value="${user.username}"
                                       maxlength="30"
                                       required>

                                <c:if test="${not empty usernameError}">
                                    <small class="text-danger">
                                        ${usernameError}
                                    </small>
                                </c:if>

                                <c:forEach items="${errors}" var="err">
                                    <c:if test="${err.field == 'username'}">
                                        <small class="text-danger">
                                            ${err.defaultMessage}
                                        </small>
                                    </c:if>
                                </c:forEach>

                            </div>

                            <!-- Email -->
                            <div class="mb-3">

                                <label>Email</label>

                                <input type="email"
                                       name="email"
                                       class="form-control"
                                       value="${user.email}"
                                       required>

                                <c:if test="${not empty emailError}">
                                    <small class="text-danger">
                                        ${emailError}
                                    </small>
                                </c:if>

                                <c:forEach items="${errors}" var="err">
                                    <c:if test="${err.field == 'email'}">
                                        <small class="text-danger">
                                            ${err.defaultMessage}
                                        </small>
                                    </c:if>
                                </c:forEach>

                            </div>

                            <!-- Password -->
                            <div class="mb-3">

                                <label>Password</label>

                                <input type="password"
                                       name="password"
                                       class="form-control"
                                       maxlength="50"
                                       required>

                                <c:forEach items="${errors}" var="err">
                                    <c:if test="${err.field == 'password'}">
                                        <small class="text-danger">
                                            ${err.defaultMessage}
                                        </small>
                                    </c:if>
                                </c:forEach>

                            </div>

                            <button type="submit"
                                    class="btn btn-primary w-100">
                                Register
                            </button>

                        </form>

                        <p class="text-center mt-3">
                            Already have an account?
                            <a href="/login">Login</a>
                        </p>

                    </div>

                </div>

            </div>

        </div>

    </div>

</body>

</html>
```