package com.revpassword.service;

import com.revpassword.dao.PasswordEntryDAO;
import com.revpassword.model.PasswordEntry;

import java.util.List;

public class PasswordService {

    private PasswordEntryDAO dao = new PasswordEntryDAO();

    public boolean addPassword(PasswordEntry entry) {
        return dao.addPassword(entry);
    }

    public List<PasswordEntry> listPasswords(int userId) {
        return dao.getPasswordsByUser(userId);
    }
    
    public boolean updatePassword(int entryId, String newPassword) {
        // for now, store as-is (or encrypt later)
        return dao.updatePassword(entryId, newPassword);
    }

}
