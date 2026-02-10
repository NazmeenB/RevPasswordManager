package com.revpassword.ui;

import com.revpassword.dao.SecurityQuestionDAO;

import com.revpassword.model.PasswordEntry;
import com.revpassword.model.User;
import com.revpassword.service.PasswordService;
import com.revpassword.service.AuthService;


import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AfterLoginMenu {

    public static void show(User user) {

        Scanner sc = new Scanner(System.in);
        PasswordService service = new PasswordService();
        AuthService authService = new AuthService(); 

        while (true) {
        	System.out.println("1. Add Password");
        	System.out.println("2. List Passwords");
        	System.out.println("3. Update Password");
        	System.out.println("4. Logout");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Account Name: ");
                    String account = sc.nextLine();

                    System.out.print("Username: ");
                    String username = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine(); // plain for now

                    PasswordEntry pe = new PasswordEntry(
                            user.getUserId(),
                            account,
                            username,
                            password,
                            ""
                    );

                    if (service.addPassword(pe)) {
                        System.out.println("Password saved ✅");
                    } else {
                        System.out.println("Failed ❌");
                    }
                    break;

                case 2:
                    List<PasswordEntry> list =
                            service.listPasswords(user.getUserId());

                    System.out.println("Your saved accounts:");
                    for (PasswordEntry p : list) {
                        System.out.println("- " + p.getAccountName()
                                + " (" + p.getUsername() + ")");
                    }
                    break;
                    
                case 3:
                    // 1. List user passwords
                    List<PasswordEntry> entries =
                        service.listPasswords(user.getUserId());

                    System.out.println("Your saved accounts:");
                    for (PasswordEntry p : entries) {
                        System.out.println(
                            p.getEntryId() + ". " + p.getAccountName()
                            + " (" + p.getUsername() + ")"
                        );
                    }

                    // 2. Select entry to update
                    System.out.print("Enter entry ID to update: ");
                    int entryId = sc.nextInt();
                    sc.nextLine(); // consume newline

                    // 3. Fetch USER'S security question (only one)
                    SecurityQuestionDAO qdao = new SecurityQuestionDAO();
                    Map<Integer, String> questions =
                        qdao.getUserSecurityQuestions(user.getUserId());

                    if (questions.isEmpty()) {
                        System.out.println("No security question set. Cannot update password ❌");
                        break;
                    }

                    // get the single question
                    int qid = questions.keySet().iterator().next();
                    String questionText = questions.get(qid);

                    // 4. Ask ONLY the answer
                    System.out.println("\nAnswer security question to proceed:");
                    System.out.println(questionText);

                    System.out.print("Enter your answer: ");
                    String ans = sc.nextLine();

                    // 5. Verify answer
                    boolean verified =
                        authService.verifySecurityAnswer(user.getUserId(), qid, ans);

                    if (!verified) {
                        System.out.println("Security verification failed ❌");
                        break;
                    }

                    // 6. Update password
                    System.out.print("Enter new password: ");
                    String newPassword = sc.nextLine();

                    System.out.print("Confirm new password: ");
                    String confirmPassword = sc.nextLine();

                    if (!newPassword.equals(confirmPassword)) {
                        System.out.println("Passwords do not match ❌");
                        break;
                    }

                    if (service.updatePassword(entryId, newPassword)) {
                        System.out.println("Password updated successfully ✅");
                    } else {
                        System.out.println("Update failed ❌");
                    }




                case 4:
                    return;

                default:
                    System.out.println("Invalid option ❌");
            }
        }
    }
}
