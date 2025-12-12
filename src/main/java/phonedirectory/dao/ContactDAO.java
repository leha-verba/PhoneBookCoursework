package phonedirectory.dao;

import phonedirectory.model.Contact;
import java.util.List;

public interface ContactDAO {
    void addContact(Contact contact);
    void updateContact(Contact contact);
    void deleteContact(String id);
    Contact getContactById(String id);
    List<Contact> getAllContacts();
    List<Contact> searchContacts(String query);
}