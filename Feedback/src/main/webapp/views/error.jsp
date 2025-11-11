<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Message</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/assets/css/global.css">
</head>
<body>
    <div class="container centered">
        <div class="message">
            <%= request.getAttribute("message") %>
        </div>
        <div class="text-center mt-20">
            <a href="<%= request.getContextPath() %>/viewFeedback" class="btn btn-primary">Back to Feedback List</a>
        </div>
    </div>
</body>
</html>
