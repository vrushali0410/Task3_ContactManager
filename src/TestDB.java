import java.util.List;

import dao.ContactDAOImpl;
import model.Contact;

public class TestDB {
    public static void main(String[] args) {

        ContactDAOImpl dao = new ContactDAOImpl();

        // Fetch all contacts from database
        List<Contact> list = dao.getAllContacts();

        System.out.println("----- Contact List -----");
        for (Contact c : list) {
            System.out.println(
                c.getId() + " | " +
                c.getName() + " | " +
                c.getEmail() + " | " +
                c.getPhone()
            );
        }
    }
}