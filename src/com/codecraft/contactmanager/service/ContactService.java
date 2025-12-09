package com.codecraft.contactmanager.service;

public interface ContactService {
    void createContact(String name, String phone, String email);
    String getAllContactsAsString();
    boolean updateContact(int id, String newName, String newPhone, String newEmail);
    boolean deleteContact(int id);
}