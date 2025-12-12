package phonedirectory.dao;

import phonedirectory.model.Contact;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BinaryFileDAO implements ContactDAO {
    private static final String DATA_FILE = "data/phonebook.dat";
    private List<Contact> contacts;

    public BinaryFileDAO() {
        contacts = new ArrayList<>();
        loadFromFile();
    }

    @Override
    public void addContact(Contact contact) {
        contacts.add(contact);
        saveToFile();
    }

    @Override
    public void updateContact(Contact contact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getId().equals(contact.getId())) {
                contacts.set(i, contact);
                saveToFile();
                return;
            }
        }
    }

    @Override
    public void deleteContact(String id) {
        contacts.removeIf(contact -> contact.getId().equals(id));
        saveToFile();
    }

    @Override
    public Contact getContactById(String id) {
        for (Contact contact : contacts) {
            if (contact.getId().equals(id)) {
                return contact;
            }
        }
        return null;
    }

    @Override
    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts);
    }

    @Override
    public List<Contact> searchContacts(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllContacts();
        }

        String search = query.toLowerCase().trim();
        List<Contact> result = new ArrayList<>();

        for (Contact contact : contacts) {
            // Поиск по ФИО
            if (contact.getFullName().toLowerCase().contains(search)) {
                result.add(contact);
                continue;
            }

            // Поиск по номеру телефона
            for (var phone : contact.getPhoneNumbers()) {
                if (phone.getNumber().contains(search)) {
                    result.add(contact);
                    break;
                }
            }
        }

        return result;
    }

    private void saveToFile() {
        try {
            // Создаем директорию data, если не существует
            new File("data").mkdirs();

            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(DATA_FILE))) {
                oos.writeObject(contacts);
            }
        } catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                contacts = (List<Contact>) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка загрузки: " + e.getMessage());
            contacts = new ArrayList<>();
        }
    }
}