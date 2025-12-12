package phonedirectory.gui;

import phonedirectory.dao.BinaryFileDAO;
import phonedirectory.dao.ContactDAO;
import phonedirectory.model.Contact;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class MainFrame extends JFrame {
    private ContactDAO contactDAO;
    private ContactTableModel tableModel;
    private JTable contactTable;
    private SearchPanel searchPanel;

    public MainFrame() {
        super("Телефонный справочник");
        contactDAO = new BinaryFileDAO();

        initUI();
        loadContacts();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private void initUI() {
        setLayout(new BorderLayout(5, 5));

        // Панель поиска
        searchPanel = new SearchPanel(
                e -> performSearch(),
                e -> {
                    searchPanel.clear();
                    loadContacts();
                }
        );
        add(searchPanel, BorderLayout.NORTH);

        // Таблица контактов
        tableModel = new ContactTableModel();
        contactTable = new JTable(tableModel);
        contactTable.setRowHeight(25);
        contactTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(contactTable);
        add(scrollPane, BorderLayout.CENTER);

        // Панель кнопок
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        JButton addButton = new JButton("Добавить");
        JButton editButton = new JButton("Редактировать");
        JButton deleteButton = new JButton("Удалить");
        JButton sortButton = new JButton("Сортировать");
        JButton refreshButton = new JButton("Обновить");

        addButton.addActionListener(e -> addContact());
        editButton.addActionListener(e -> editContact());
        deleteButton.addActionListener(e -> deleteContact());
        sortButton.addActionListener(e -> {
            // Просто обновляем таблицу для сортировки
            List<Contact> currentContacts = contactDAO.getAllContacts();
            tableModel.setContacts(currentContacts);
        });
        refreshButton.addActionListener(e -> loadContacts());

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(sortButton);
        buttonPanel.add(refreshButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadContacts() {
        List<Contact> contacts = contactDAO.getAllContacts();
        tableModel.setContacts(contacts);
    }

    private void performSearch() {
        String query = searchPanel.getSearchText();
        List<Contact> results = contactDAO.searchContacts(query);
        tableModel.setContacts(results);
    }

    private void addContact() {
        AddEditContactDialog dialog = new AddEditContactDialog(this, null);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            Contact contact = dialog.getContact();
            contactDAO.addContact(contact);
            tableModel.addContact(contact);
            JOptionPane.showMessageDialog(this, "Контакт добавлен", "Успех", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void editContact() {
        int selectedRow = contactTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Выберите контакт для редактирования", "Внимание", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Contact contact = tableModel.getContactAt(selectedRow);
        if (contact == null) return;

        AddEditContactDialog dialog = new AddEditContactDialog(this, contact);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            Contact updatedContact = dialog.getContact();
            contactDAO.updateContact(updatedContact);
            tableModel.updateContact(updatedContact);
            JOptionPane.showMessageDialog(this, "Контакт обновлен", "Успех", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void deleteContact() {
        int selectedRow = contactTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Выберите контакт для удаления", "Внимание", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Contact contact = tableModel.getContactAt(selectedRow);
        if (contact == null) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Удалить контакт: " + contact.getFullName() + "?",
                "Подтверждение удаления",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            contactDAO.deleteContact(contact.getId());
            tableModel.removeContact(contact);
            JOptionPane.showMessageDialog(this, "Контакт удален", "Успех", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}