package com.revpassword.ui;

import com.revpassword.model.User;
import com.revpassword.service.AuthService;

import java.util.Scanner;

public class LoginUI {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();

        System.out.println("=== User Login ===");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Master Password: ");
        String password = sc.nextLine();

        User user = authService.login(email, password);

        if (user != null) {
            System.out.println("Login Successful ✅");
            if (user != null) {
                System.out.println("Login Successful ✅");
                AfterLoginMenu.show(user);
            }
        } else {
            System.out.println("Invalid Email or Password ❌");
        }
    }
}
