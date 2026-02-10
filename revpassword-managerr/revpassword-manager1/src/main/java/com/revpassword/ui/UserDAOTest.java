package com.revpassword.ui;

import com.revpassword.dao.UserDAO;
import com.revpassword.model.User;

public class UserDAOTest {

    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        User user = new User(
            "Pooja",
            "pooja@gmail.com",
            "testhash123"
        );

        boolean created = dao.createUser(user);
        System.out.println("User created: " + created);

        User fetched = dao.findByEmail("pooja@gmail.com");
        System.out.println("Fetched User: " + fetched.getName());
    }
}
