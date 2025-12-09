package com.codecraft.contactmanager.dao.impl;

import com.codecraft.contactmanager.dao.ContactDao;
import com.codecraft.contactmanager.model.Contact;
import java.util.ArrayList;
import java.util.List;

public class ContactDaoImpl implements ContactDao {
    
    // In-memory storage
    private List<Contact> contactList = new ArrayList<>();

    @Override
    public void addContact(Contact contact) {
        contactList.add(contact);
    }

    @Override
    public List<Contact> getAllContacts() {
        return contactList;
    }

    @Override
    public Contact getContactById(int id) {
        for (Contact c : contactList) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    @Override
    public void updateContact(Contact contact) {
        // Since we are referencing the object in memory, 
        // updating the fields in the Service layer is sufficient.
        // This method is here for architectural completeness.
    }

    @Override
    public boolean deleteContact(int id) {
        Contact contact = getContactById(id);
        if (contact != null) {
            contactList.remove(contact);
            return true;
        }
        return false;
    }
}