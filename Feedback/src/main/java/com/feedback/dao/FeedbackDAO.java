package com.feedback.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.feedback.model.Feedback;

public class FeedbackDAO {

    public static boolean addFeedback(Feedback feedback) {
        boolean isInserted = false;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO feedback (name, email, department, category, feedback_text) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, feedback.getName());
            ps.setString(2, feedback.getEmail());
            ps.setString(3, feedback.getDepartment());
            ps.setString(4, feedback.getCategory());
            ps.setString(5, feedback.getFeedbackText());

            isInserted = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isInserted;
    }

    public static List<Feedback> getAllFeedback() {
        List<Feedback> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM feedback ORDER BY created_at DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            
            while (rs.next()) {
                Feedback fb = new Feedback();
                fb.setId(rs.getInt("id"));
                fb.setName(rs.getString("name"));
                fb.setEmail(rs.getString("email"));
                fb.setDepartment(rs.getString("department"));
                fb.setCategory(rs.getString("category"));
                fb.setFeedbackText(rs.getString("feedback_text"));
                fb.setStatus(rs.getString("status"));
                fb.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(fb);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static boolean updateStatus(int id, String status) {
        boolean updated = false;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE feedback SET status=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, id);
            updated = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return updated;
    }

    public static boolean deleteFeedback(int id) {
        boolean deleted = false;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM feedback WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            deleted = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return deleted;
    }
}
