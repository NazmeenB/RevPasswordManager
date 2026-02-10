package com.revpassword.ui;

import com.revpassword.dao.SecurityQuestionDAO;

import com.revpassword.dao.UserDAO;
import com.revpassword.model.User;
import com.revpassword.service.AuthService;

import java.util.Map;
import java.util.Scanner;

public class ForgotPasswordUI {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        SecurityQuestionDAO qdao = new SecurityQuestionDAO();
        AuthService authService = new AuthService();

        System.out.println("\n=== Forgot Master Password ===");

        System.out.print("Enter registered email: ");
        String email = sc.nextLine();

        User user = userDAO.findByEmail(email);
        if (user == null) {
            System.out.println("User not found ❌");
            return;
        }

        Map<Integer, String> questions =
            qdao.getUserSecurityQuestions(user.getUserId());

        if (questions.isEmpty()) {
            System.out.println("Security question not set ❌");
            return;
        }

        int qid = questions.keySet().iterator().next();
        String question = questions.get(qid);

        System.out.println("\nAnswer security question:");
        System.out.println(question);

        System.out.print("Enter your answer: ");
        String ans = sc.nextLine();

        System.out.print("Enter new master password: ");
        String newPass = sc.nextLine();

        System.out.print("Confirm new master password: ");
        String confirm = sc.nextLine();

        if (!newPass.equals(confirm)) {
            System.out.println("Passwords do not match ❌");
            return;
        }

        boolean reset =
            authService.resetPassword(user, ans, newPass);

        if (reset) {
            System.out.println("Master password reset successfully ✅");
        } else {
            System.out.println("Security verification failed ❌");
        }
    }
}
