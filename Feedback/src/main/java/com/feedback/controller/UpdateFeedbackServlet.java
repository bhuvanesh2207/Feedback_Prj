package com.feedback.controller;

import java.io.IOException;

import com.feedback.dao.FeedbackDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateFeedback")
public class UpdateFeedbackServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String status = request.getParameter("status");

        boolean updated = FeedbackDAO.updateStatus(id, status);

        if (updated) {
            request.setAttribute("message", "Feedback updated successfully!");
            request.getRequestDispatcher("/views/successful_update.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/views/error.jsp");
        }
    }
}
