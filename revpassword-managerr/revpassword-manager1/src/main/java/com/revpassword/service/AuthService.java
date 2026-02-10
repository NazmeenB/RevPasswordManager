package com.revpassword.service;

import com.revpassword.dao.UserDAO;
import com.revpassword.model.User;
import com.revpassword.util.PasswordUtil;

import java.util.Map;

import com.revpassword.dao.SecurityQuestionDAO;

public class AuthService {

    private UserDAO userDAO = new UserDAO();

    public User register(String name, String email, String password) {

        String hash = PasswordUtil.hashPassword(password);
        User user = new User(name, email, hash);

        boolean created = userDAO.createUser(user);

        if (created) {
            // fetch user again to get user_id
            return userDAO.findByEmail(email);
        }
        return null;
    }
    
    
    public User login(String email, String password) {

        User user = userDAO.findByEmail(email);

        if (user == null) {
            return null; // user not found
        }

        String inputHash = PasswordUtil.hashPassword(password);

        if (inputHash.equals(user.getMasterPasswordHash())) {
            return user; // login success
        }

        return null; // password mismatch
    }
    
    public void saveSecurityAnswer(int userId, int questionId, String answer) {
        SecurityQuestionDAO dao = new SecurityQuestionDAO();
        String hash = PasswordUtil.hashPassword(answer);
        dao.saveAnswer(userId, questionId, hash);
    }
    
    public boolean verifySecurityAnswer(int userId, int questionId, String answer) {

        SecurityQuestionDAO dao = new SecurityQuestionDAO();
        String hash = PasswordUtil.hashPassword(answer);

        return dao.verifyAnswer(userId, questionId, hash);
    }

    public boolean resetPassword(
            User user,
            String answer,
            String newPassword) {

        SecurityQuestionDAO qdao = new SecurityQuestionDAO();
        Map<Integer, String> questions =
            qdao.getUserSecurityQuestions(user.getUserId());

        if (questions.isEmpty()) return false;

        int qid = questions.keySet().iterator().next();

        String answerHash = PasswordUtil.hashPassword(answer);
        boolean verified =
            qdao.verifyAnswer(user.getUserId(), qid, answerHash);

        if (!verified) return false;

        String newHash = PasswordUtil.hashPassword(newPassword);
        return userDAO.updateMasterPassword(user.getUserId(), newHash);
    }


}


