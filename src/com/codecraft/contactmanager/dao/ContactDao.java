package com.codecraft.contactmanager.dao;

import com.codecraft.contactmanager.model.Contact;
import java.util.List;

public interface ContactDao {
    void addContact(Contact contact);
    List<Contact> getAllContacts();
    Contact getContactById(int id);
    void updateContact(Contact contact);
    boolean deleteContact(int id);
}