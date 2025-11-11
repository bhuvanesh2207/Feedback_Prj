<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/assets/css/global.css">
</head>
<body>
<div class="container centered">
    <h2>Admin Login</h2>

    <form action="<%= request.getContextPath() %>/adminLogin" method="post">
        <div class="form-group">
            <label for="username">Username:</label>
            <input type="text" name="username" id="username" required>
        </div>

        <div class="form-group">
            <label for="password">Password:</label>
            <input type="password" name="password" id="password" required>
        </div>

        <input type="submit" value="Login" class="btn btn-primary mt-20">
    </form>

    <div class="text-center mt-20">
        <a href="<%= request.getContextPath() %>/feedback" class="btn btn-secondary">Back to Home</a>
    </div>
</div>
</body>
</html>
