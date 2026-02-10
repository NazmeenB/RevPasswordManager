package com.revpassword.dao;

import com.revpassword.model.PasswordEntry;
import com.revpassword.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PasswordEntryDAO {

    public boolean addPassword(PasswordEntry entry) {

        String sql = "INSERT INTO password_entry " +
                     "(user_id, account_name, username, encrypted_password, notes) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, entry.getUserId());
            ps.setString(2, entry.getAccountName());
            ps.setString(3, entry.getUsername());
            ps.setString(4, entry.getEncryptedPassword());
            ps.setString(5, entry.getNotes());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<PasswordEntry> getPasswordsByUser(int userId) {

        List<PasswordEntry> list = new ArrayList<>();

        String sql = "SELECT entry_id, account_name, username " +
                     "FROM password_entry WHERE user_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PasswordEntry pe = new PasswordEntry();
                pe.setEntryId(rs.getInt("entry_id"));
                pe.setAccountName(rs.getString("account_name"));
                pe.setUsername(rs.getString("username"));
                list.add(pe);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public boolean updatePassword(int entryId, String newEncryptedPassword) {

        String sql =
            "UPDATE password_entry SET encrypted_password = ? WHERE entry_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newEncryptedPassword);
            ps.setInt(2, entryId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
