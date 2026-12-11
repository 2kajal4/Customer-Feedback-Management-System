```jsp
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>

<head>
    <title>Admin Dashboard</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <jsp:include page="navbar.jsp"/>

    <div class="container mt-5">

        <h3 class="mb-3">📋 All Feedback</h3>

        <table class="table table-bordered table-striped shadow">

            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Message</th>
                    <th>Date & Time</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>

                <c:forEach items="${feedbacks}" var="f">

                    <tr>

                        <td>${f.id}</td>

                        <td>${f.name}</td>

                        <td>${f.email}</td>

                        <td>${f.message}</td>

                        <!-- Feedback submission date and time -->
                        <td>${f.formattedCreatedAt}</td>

                        <td>

                            <!-- Edit Button -->
                            <a href="/admin/edit/${f.id}"
                               class="btn btn-sm btn-warning">
                                Edit
                            </a>

                            <!-- Delete Button -->
                            <form action="/admin/delete/${f.id}"
                                  method="post"
                                  style="display:inline;">

                                <button type="submit"
                                        class="btn btn-sm btn-danger"
                                        onclick="return confirm('Are you sure you want to delete this feedback?')">
                                    Delete
                                </button>

                            </form>

                        </td>

                    </tr>

                </c:forEach>

            </tbody>

        </table>

    </div>

</body>

</html>
```