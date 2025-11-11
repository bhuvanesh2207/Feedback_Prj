<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.feedback.model.Feedback" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Panel - Feedback List</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/assets/css/global.css">
</head>
<body>
<%
    List<Feedback> feedbackList = (List<Feedback>) request.getAttribute("feedbackList");
    if (feedbackList == null || feedbackList.isEmpty()) {
        response.sendRedirect(request.getContextPath() + "/viewFeedback");
        return;
    }
%>

<div class="feedback-container">
    <div class="container">
        <h2>All Feedbacks</h2>

        <form action="<%= request.getContextPath() %>/logout" method="get" class="text-center mb-20">
            <input type="submit" value="Logout" class="btn btn-danger logout-btn">
        </form>

        <%
            for (Feedback fb : feedbackList) {
        %>
        <div class="feedback-item">
            <p><strong>ID:</strong> <%= fb.getId() %></p>
            <p><strong>Name:</strong> <%= fb.getName() %></p>
            <p><strong>Email:</strong> <%= fb.getEmail() %></p>
            <p><strong>Department:</strong> <%= fb.getDepartment() %></p>
            <p><strong>Category:</strong> <%= fb.getCategory() %></p>
            <p><strong>Feedback:</strong> <%= fb.getFeedbackText() %></p>

            <!-- Update Status -->
            <form action="<%= request.getContextPath() %>/updateFeedback" method="post" class="mt-20">
                <input type="hidden" name="id" value="<%= fb.getId() %>">
                <label><input type="radio" name="status" value="Pending" <%= "Pending".equals(fb.getStatus()) ? "checked" : "" %>> Pending</label>
                <label><input type="radio" name="status" value="In Progress" <%= "In Progress".equals(fb.getStatus()) ? "checked" : "" %>> In Progress</label>
                <label><input type="radio" name="status" value="Resolved" <%= "Resolved".equals(fb.getStatus()) ? "checked" : "" %>> Resolved</label>
                <input type="submit" value="Update" class="btn btn-primary">
            </form>

            <!-- Delete Feedback -->
            <form action="<%= request.getContextPath() %>/deleteFeedback" method="post" class="mt-20">
                <input type="hidden" name="id" value="<%= fb.getId() %>">
                <input type="submit" value="Delete" class="btn btn-danger">
            </form>

            <p><strong>Created At:</strong> <%= fb.getCreatedAt() %></p>
        </div>
        <%
            }
        %>
    </div>
</div>
</body>
</html>
