package com.codecraft.contactmanager.controller;

import com.codecraft.contactmanager.service.ContactService;
import com.codecraft.contactmanager.view.GUI;

public class ContactController {

    private ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    public void start() {
        boolean running = true;
        while (running) {
            String menu = "Contact Management System\n" +
                          "1. Add Contact\n" +
                          "2. View Contacts\n" +
                          "3. Edit Contact\n" +
                          "4. Delete Contact\n" +
                          "5. Exit";
            
            int choice = GUI.acceptNumber(menu);

            switch (choice) {
                case 1: // Add
                    String name = GUI.acceptString("Enter Name:");
                    String phone = GUI.acceptString("Enter Phone:");
                    String email = GUI.acceptString("Enter Email:");
                    if(name != null && phone != null) {
                        contactService.createContact(name, phone, email);
                        GUI.display("Contact Added Successfully!");
                    }
                    break;
                case 2: // View
                    String allContacts = contactService.getAllContactsAsString();
                    GUI.display(allContacts);
                    break;
                case 3: // Edit
                    int editId = GUI.acceptNumber("Enter Contact ID to Edit:");
                    // Passing empty strings if user cancels just to keep flow simple, 
                    // or you can add specific logic to skip fields.
                    String newName = GUI.acceptString("Enter New Name (or leave same):");
                    String newPhone = GUI.acceptString("Enter New Phone (or leave same):");
                    String newEmail = GUI.acceptString("Enter New Email (or leave same):");
                    
                    boolean updated = contactService.updateContact(editId, newName, newPhone, newEmail);
                    if (updated) GUI.display("Contact Updated!");
                    else GUI.display("Contact ID not found.");
                    break;
                case 4: // Delete
                    int deleteId = GUI.acceptNumber("Enter Contact ID to Delete:");
                    boolean deleted = contactService.deleteContact(deleteId);
                    if (deleted) GUI.display("Contact Deleted!");
                    else GUI.display("Contact ID not found.");
                    break;
                case 5: // Exit
                    running = false;
                    GUI.display("Goodbye!");
                    break;
                case -1: // Cancel button on menu
                    running = false;
                    break;
                default:
                    GUI.display("Invalid Option.");
            }
        }
    }
}