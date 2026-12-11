<%@ page contentType="text/html;charset=UTF-8" %>

<html>

<head>

    <title>Feedback Submitted</title>

    <style>

        body {

            font-family: Arial;

            background-color: #f4f6f8;

            text-align: center;

            padding-top: 50px;

        }

        .box {

            background: white;

            width: 500px;

            margin: auto;

            padding: 30px;

            border-radius: 8px;

            box-shadow: 0 0 10px rgba(0,0,0,0.1);

        }

        h2 {
            color: green;
        }

    </style>

</head>

<body>

<div class="box">

    <h2> Feedback Submitted Successfully</h2>

    <p>${message}</p>

    <hr>

    <h3>Your Feedback</h3>

    <p><b>Name:</b> ${submittedFeedback.name}</p>

    <p><b>Email:</b> ${submittedFeedback.email}</p>

    <p><b>Message:</b> ${submittedFeedback.message}</p>

    <br>

    <a href="/feedback">Submit Another Feedback</a>

</div>

</body>

</html>