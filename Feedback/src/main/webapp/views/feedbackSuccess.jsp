<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Feedback Submitted</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/assets/css/global.css">
</head>
<body>
    <div class="container centered">
        <h2>✓ Thank you! Your feedback has been submitted successfully.</h2>
        <div class="text-center mt-20">
            <a href="<%= request.getContextPath() %>/views/feedbackForm.jsp" class="btn btn-primary">Submit Another Feedback</a>
        </div>
    </div>
</body>
</html>
