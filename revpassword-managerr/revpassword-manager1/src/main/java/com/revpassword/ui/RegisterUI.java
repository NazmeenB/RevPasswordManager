package com.revpassword.ui;

import com.revpassword.service.AuthService;
import java.util.Scanner;
import com.revpassword.dao.SecurityQuestionDAO;
import java.util.Map;
import com.revpassword.model.User;

public class RegisterUI {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Master Password: ");
        String password = sc.nextLine();

        User user = authService.register(name, email, password);

        if (user != null) {

            int userId = user.getUserId();

            SecurityQuestionDAO qdao = new SecurityQuestionDAO();
            Map<Integer, String> questions = qdao.getAllQuestions();

            System.out.println("\nSet security questions:");

            for (Map.Entry<Integer, String> q : questions.entrySet()) {
                System.out.println(q.getKey() + ". " + q.getValue());
            }

            for (int i = 1; i <= 1; i++) {
                System.out.print("Enter question id " + i + ": ");
                int qid = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter your answer: ");
                String ans = sc.nextLine();

                authService.saveSecurityAnswer(userId, qid, ans);
            }

            System.out.println("Security questions saved ✅");
        }

    }
}


