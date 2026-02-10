package com.revpassword.ui;

import com.revpassword.util.DBUtil;

public class DBTest {
    public static void main(String[] args) {
        try {
            DBUtil.getConnection();
            System.out.println("Oracle DB Connected ✅");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
