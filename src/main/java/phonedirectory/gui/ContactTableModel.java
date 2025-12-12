package phonedirectory.gui;

import phonedirectory.model.Contact;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContactTableModel extends AbstractTableModel {
    private final String[] columnNames = {"Фамилия", "Имя", "Отчество", "Телефоны"};
    private List<Contact> contacts;

    public ContactTableModel() {
        this.contacts = new ArrayList<>();
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = new ArrayList<>(contacts);
        Collections.sort(this.contacts);
        fireTableDataChanged();
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
        Collections.sort(contacts);
        fireTableDataChanged();
    }

    public void updateContact(Contact contact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getId().equals(contact.getId())) {
                contacts.set(i, contact);
                Collections.sort(contacts);
                fireTableDataChanged();
                return;
            }
        }
    }

    public void removeContact(Contact contact) {
        contacts.remove(contact);
        fireTableDataChanged();
    }

    public Contact getContactAt(int row) {
        if (row >= 0 && row < contacts.size()) {
            return contacts.get(row);
        }
        return null;
    }

    @Override
    public int getRowCount() {
        return contacts.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Contact contact = contacts.get(rowIndex);

        switch (columnIndex) {
            case 0: return contact.getLastName();
            case 1: return contact.getFirstName();
            case 2: return contact.getMiddleName();
            case 3: return contact.getPhoneNumbersAsString();
            default: return "";
        }
    }
}