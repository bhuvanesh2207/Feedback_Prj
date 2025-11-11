package com.feedback.controller;

import java.io.IOException;

import com.feedback.dao.FeedbackDAO;
import com.feedback.model.Feedback;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addFeedback")
public class FeedbackServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String department = request.getParameter("department");
        String category = request.getParameter("category");
        String feedbackText = request.getParameter("feedbackText");

        Feedback feedback = new Feedback(name, email, department, category, feedbackText);

        boolean isSaved = FeedbackDAO.addFeedback(feedback);

        if (isSaved) {
            response.sendRedirect(request.getContextPath() + "/views/feedbackSuccess.jsp");
        } else {
            response.sendRedirect(request.getContextPath() + "/views/error.jsp");
        }
    }
}
