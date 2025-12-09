package com.codecraft.contactmanager;

import com.codecraft.contactmanager.controller.ContactController;
import com.codecraft.contactmanager.dao.ContactDao;
import com.codecraft.contactmanager.dao.impl.ContactDaoImpl;
import com.codecraft.contactmanager.service.ContactService;
import com.codecraft.contactmanager.service.impl.ContactServiceImpl;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize DAO
        ContactDao dao = new ContactDaoImpl();
        
        // 2. Initialize Service with DAO
        ContactService service = new ContactServiceImpl(dao);
        
        // 3. Initialize Controller with Service
        ContactController controller = new ContactController(service);
        
        // 4. Start App
        controller.start();
    }
}