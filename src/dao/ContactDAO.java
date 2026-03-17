package dao;

import model.Contact;
import java.util.List;

public interface ContactDAO {
    void addContact(Contact contact);
    List<Contact> getAllContacts();
}