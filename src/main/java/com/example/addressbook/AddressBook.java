package com.example.addressbook;

import java.util.ArrayList;
public class AddressBook {
    private ArrayList<Contact> contacts;


    public AddressBook() {
        contacts = new ArrayList<>();
    }


    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        for (Contact contact : contacts) {
            System.out.println(contact);

        }
    }

    public Contact findContact(String nombre) {
        for (Contact contact : contacts) {
            if (contact.getNombre().equalsIgnoreCase(nombre)) {
                return contact;
            }
        }
        return null;
    }

    public boolean removeContact(String nombre) {
        Contact contact = findContact(nombre);
        if (contact != null) {
            contacts.remove(contact);
            return true;
        }

        return false;
    }
}