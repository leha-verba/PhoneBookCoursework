package phonedirectory.gui;

import phonedirectory.model.Contact;
import phonedirectory.model.PhoneNumber;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AddEditContactDialog extends JDialog {
    private Contact contact;
    private boolean saved = false;

    private JTextField lastNameField;
    private JTextField firstNameField;
    private JTextField middleNameField;
    private PhoneNumberPanel phonePanel;

    public AddEditContactDialog(JFrame parent, Contact contact) {
        super(parent, contact == null ? "Добавить контакт" : "Редактировать контакт", true);
        this.contact = contact != null ? contact : new Contact();

        initUI();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        // Поля ввода
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Фамилия
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        fieldsPanel.add(new JLabel("Фамилия:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        lastNameField = new JTextField(20);
        fieldsPanel.add(lastNameField, gbc);

        // Имя
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        fieldsPanel.add(new JLabel("Имя:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        firstNameField = new JTextField(20);
        fieldsPanel.add(firstNameField, gbc);

        // Отчество
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        fieldsPanel.add(new JLabel("Отчество:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        middleNameField = new JTextField(20);
        fieldsPanel.add(middleNameField, gbc);

        // Телефоны
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        fieldsPanel.add(new JLabel("Телефоны:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 1; gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        phonePanel = new PhoneNumberPanel();
        fieldsPanel.add(phonePanel, gbc);

        // Кнопки
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");

        saveButton.addActionListener(e -> {
            if (validateInput()) {
                saved = true;
                dispose();
            }
        });

        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        // Заполняем поля, если редактируем
        if (contact != null) {
            lastNameField.setText(contact.getLastName());
            firstNameField.setText(contact.getFirstName());
            middleNameField.setText(contact.getMiddleName());
            phonePanel.setPhoneNumbers(contact.getPhoneNumbers());
        }

        add(fieldsPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setMinimumSize(new Dimension(500, 300));
    }

    private boolean validateInput() {
        if (lastNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Введите фамилию", "Ошибка", JOptionPane.ERROR_MESSAGE);
            lastNameField.requestFocus();
            return false;
        }

        if (firstNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Введите имя", "Ошибка", JOptionPane.ERROR_MESSAGE);
            firstNameField.requestFocus();
            return false;
        }

        return true;
    }

    public Contact getContact() {
        contact.setLastName(lastNameField.getText().trim());
        contact.setFirstName(firstNameField.getText().trim());
        contact.setMiddleName(middleNameField.getText().trim());
        contact.setPhoneNumbers(phonePanel.getPhoneNumbers());
        return contact;
    }

    public boolean isSaved() {
        return saved;
    }
}