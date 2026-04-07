package com.adressbook.AddressBook.service;

import com.adressbook.AddressBook.model.Contact;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    List<Contact> contactList = new ArrayList<>();

    public Contact createContact(Contact contact) {
        contactList.add(contact);
        return contact;
    }

    public List<Contact> getContacts() {
        return contactList;
    }
    
    public Contact editContact(String name, Contact updatedContact) {

        for (Contact contact : contactList) {

            if (contact.getFirstName().equalsIgnoreCase(name)) {

                contact.setLastName(updatedContact.getLastName());
                contact.setAddress(updatedContact.getAddress());
                contact.setCity(updatedContact.getCity());
                contact.setState(updatedContact.getState());
                contact.setZip(updatedContact.getZip());
                contact.setPhoneNumber(updatedContact.getPhoneNumber());
                contact.setEmail(updatedContact.getEmail());

                return contact;
            }
        }

        return null;
    }
    public boolean deleteContact(String name) {
        for (Contact contact : contactList) {
            if (contact.getFirstName().equalsIgnoreCase(name)) {
                contactList.remove(contact);
                return true; // Contact deleted successfully
            }
        }
        return false; // Contact not found
    }
}