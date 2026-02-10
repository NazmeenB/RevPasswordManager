package com.revpassword.ui;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== RevPassword Manager ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    RegisterUI.main(null);
                    break;
                case 2:
                    LoginUI.main(null);
                    break;
                case 3:
                    ForgotPasswordUI.main(null);
                    break;
                case 4:
                    System.out.println("Thank you! 👋");
                    System.exit(0);
                default:
                    System.out.println("Invalid option ❌");
            }
        }
    }
}
