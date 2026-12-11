```jsp
<%@ page language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>

<head>
    <title>Edit Feedback</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <jsp:include page="navbar.jsp"/>

    <div class="container mt-5">

        <div class="row justify-content-center">

            <div class="col-md-6">

                <div class="card shadow">

                    <div class="card-body">

                        <h3 class="text-center mb-3">Edit Feedback</h3>

                        <form action="/admin/update" method="post">

                            <input type="hidden"
                                   name="id"
                                   value="${feedback.id}">

                            <!-- Name -->
                            <div class="mb-3">

                                <label>Name</label>

                                <input type="text"
                                       name="name"
                                       value="${feedback.name}"
                                       class="form-control"
                                       readonly>

                            </div>

                            <!-- Email -->
                            <div class="mb-3">

                                <label>Email</label>

                                <input type="email"
                                       name="email"
                                       value="${feedback.email}"
                                       class="form-control"
                                       readonly>

                            </div>

                            <!-- Message -->
                            <div class="mb-3">

                                <label>Message</label>

                                <textarea name="message"
                                          class="form-control"
                                          rows="4"
                                          required>${feedback.message}</textarea>

                                <c:forEach items="${errors}" var="err">
                                    <c:if test="${err.field == 'message'}">
                                        <small class="text-danger">
                                            ${err.defaultMessage}
                                        </small>
                                    </c:if>
                                </c:forEach>

                            </div>

                            <button type="submit"
                                    class="btn btn-success w-100">
                                Update
                            </button>

                        </form>

                    </div>

                </div>

            </div>

        </div>

    </div>

</body>

</html>
```