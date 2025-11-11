<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Submit Feedback</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/assets/css/global.css">
</head>
<body>
<div class="container">
    <h2>Submit Your Feedback</h2>

    <div class="text-center mb-20">
        <form action="<%= request.getContextPath() %>/adminLogin" method="post">
            <input type="submit" value="Admin Login" class="btn btn-primary mt-20">
        </form>
    </div>

    <form action="<%= request.getContextPath() %>/addFeedback" method="post">
        <div class="form-group">
            <label for="name">Name:</label>
            <input type="text" name="name" id="name" required>
        </div>

        <div class="form-group">
            <label for="email">Email:</label>
            <input type="email" name="email" id="email">
        </div>

        <div class="form-group">
            <label for="department">Department:</label>
            <input type="text" name="department" id="department">
        </div>

        <div class="form-group">
            <label for="category">Category:</label>
            <select name="category" id="category" required>
                <option value="General">General</option>
                <option value="Complaint">Complaint</option>
                <option value="Suggestion">Suggestion</option>
                <option value="Technical">Technical</option>
                <option value="Support">Others</option>
            </select>
        </div>

        <div class="form-group">
            <label for="feedbackText">Feedback:</label>
            <textarea name="feedbackText" id="feedbackText" rows="5" required></textarea>
        </div>

        <input type="submit" value="Submit Feedback" class="btn btn-primary mt-20">
    </form>
</div>
</body>
</html>
