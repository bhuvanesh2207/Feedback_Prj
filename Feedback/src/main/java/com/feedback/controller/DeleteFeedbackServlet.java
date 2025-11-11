package com.feedback.controller;

import java.io.IOException;

import com.feedback.dao.FeedbackDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteFeedback")
public class DeleteFeedbackServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        boolean deleted = FeedbackDAO.deleteFeedback(id);

        if (deleted) {
            request.setAttribute("message", "Feedback deleted successfully!");
            request.getRequestDispatcher("/views/successful_delete.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/views/error.jsp");
        }
    }
}
