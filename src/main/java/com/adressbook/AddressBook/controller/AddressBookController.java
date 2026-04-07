package com.adressbook.AddressBook.controller;

import com.adressbook.AddressBook.model.Contact;
import com.adressbook.AddressBook.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    AddressBookService service;
    
    @GetMapping
    public String getMessage() {
    	return "Welcome to Address Book App";
    }

    @PostMapping("/contact")
    public Contact createContact(@RequestBody Contact contact) {
        return service.createContact(contact);
    }

    @GetMapping("/contacts")
    public List<Contact> getContacts() {
        return service.getContacts();
    }
    
    @PutMapping("/contact/{name}")
    public Contact editContact(@PathVariable String name, @RequestBody Contact contact) {
        return service.editContact(name, contact);
    }
    @DeleteMapping("/contact/{name}")
    public String deleteContact(@PathVariable String name) {
        boolean deleted = service.deleteContact(name);
        if (deleted) {
            return "Contact deleted successfully!";
        } else {
            return "Contact not found!";
        }
    }
}