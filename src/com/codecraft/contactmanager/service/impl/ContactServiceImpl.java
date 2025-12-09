package com.codecraft.contactmanager.service.impl;

import com.codecraft.contactmanager.dao.ContactDao;
import com.codecraft.contactmanager.model.Contact;
import com.codecraft.contactmanager.service.ContactService;
import java.util.List;

public class ContactServiceImpl implements ContactService {

    private ContactDao contactDao;
    private int currentIdCounter = 1; // Simple Auto-increment ID

    public ContactServiceImpl(ContactDao contactDao) {
        this.contactDao = contactDao;
    }

    @Override
    public void createContact(String name, String phone, String email) {
        Contact newContact = new Contact(currentIdCounter++, name, phone, email);
        contactDao.addContact(newContact);
    }

    @Override
    public String getAllContactsAsString() {
        List<Contact> contacts = contactDao.getAllContacts();
        if (contacts.isEmpty()) {
            return "No contacts found.";
        }
        StringBuilder sb = new StringBuilder();
        for (Contact c : contacts) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean updateContact(int id, String newName, String newPhone, String newEmail) {
        Contact c = contactDao.getContactById(id);
        if (c != null) {
            if (!newName.isEmpty()) c.setName(newName);
            if (!newPhone.isEmpty()) c.setPhoneNumber(newPhone);
            if (!newEmail.isEmpty()) c.setEmail(newEmail);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteContact(int id) {
        return contactDao.deleteContact(id);
    }
}