package com.revpassword.dao;

import com.revpassword.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class SecurityQuestionDAO {

    public Map<Integer, String> getAllQuestions() {

        Map<Integer, String> map = new LinkedHashMap<>();
        String sql = "SELECT question_id, question_text FROM security_question";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                map.put(
                    rs.getInt("question_id"),
                    rs.getString("question_text")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public void saveAnswer(int userId, int questionId, String answerHash) {

        String sql =
            "INSERT INTO user_security (user_id, question_id, answer_hash) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, questionId);
            ps.setString(3, answerHash);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean verifyAnswer(int userId, int questionId, String answerHash) {

        String sql =
            "SELECT answer_hash FROM user_security WHERE user_id = ? AND question_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, questionId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbHash = rs.getString("answer_hash");
                return dbHash.equals(answerHash);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    
    public Map<Integer, String> getUserSecurityQuestions(int userId) {

        Map<Integer, String> map = new LinkedHashMap<>();

        String sql =
            "SELECT sq.question_id, sq.question_text " +
            "FROM user_security us " +
            "JOIN security_question sq " +
            "ON us.question_id = sq.question_id " +
            "WHERE us.user_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                map.put(
                    rs.getInt("question_id"),
                    rs.getString("question_text")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return map;
    }

}
