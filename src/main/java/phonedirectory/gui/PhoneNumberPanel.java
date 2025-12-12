package phonedirectory.gui;

import phonedirectory.model.PhoneNumber;
import phonedirectory.model.PhoneType;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PhoneNumberPanel extends JPanel {
    private List<PhoneField> phoneFields;
    private JPanel fieldsPanel;

    public PhoneNumberPanel() {
        setLayout(new BorderLayout());
        phoneFields = new ArrayList<>();

        fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(fieldsPanel);
        scrollPane.setPreferredSize(new Dimension(400, 120));

        JButton addButton = new JButton("+ Добавить телефон");
        addButton.addActionListener(e -> addPhoneField());

        add(scrollPane, BorderLayout.CENTER);
        add(addButton, BorderLayout.SOUTH);

        // Добавляем одно поле по умолчанию
        addPhoneField();
    }

    private void addPhoneField() {
        PhoneField field = new PhoneField();
        phoneFields.add(field);
        fieldsPanel.add(field);
        fieldsPanel.revalidate();
        fieldsPanel.repaint();
    }

    public List<PhoneNumber> getPhoneNumbers() {
        List<PhoneNumber> numbers = new ArrayList<>();
        for (PhoneField field : phoneFields) {
            PhoneNumber phone = field.getPhoneNumber();
            if (phone != null && !phone.getNumber().trim().isEmpty()) {
                numbers.add(phone);
            }
        }
        return numbers;
    }

    public void setPhoneNumbers(List<PhoneNumber> phoneNumbers) {
        // Очищаем текущие поля
        fieldsPanel.removeAll();
        phoneFields.clear();

        if (phoneNumbers != null && !phoneNumbers.isEmpty()) {
            for (PhoneNumber phone : phoneNumbers) {
                PhoneField field = new PhoneField();
                field.setPhoneNumber(phone);
                phoneFields.add(field);
                fieldsPanel.add(field);
            }
        } else {
            // Добавляем одно пустое поле
            addPhoneField();
        }

        fieldsPanel.revalidate();
        fieldsPanel.repaint();
    }

    // Внутренний класс для одного номера телефона
    private class PhoneField extends JPanel {
        private JTextField numberField;
        private JComboBox<PhoneType> typeCombo;
        private JButton removeButton;

        public PhoneField() {
            setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));

            numberField = new JTextField(20);
            typeCombo = new JComboBox<>(PhoneType.values());
            removeButton = new JButton("×");
            removeButton.setPreferredSize(new Dimension(30, 25));
            removeButton.addActionListener(e -> removeThisField());

            add(new JLabel("Номер:"));
            add(numberField);
            add(new JLabel("Тип:"));
            add(typeCombo);
            add(removeButton);
        }

        public PhoneNumber getPhoneNumber() {
            String number = numberField.getText().trim();
            if (number.isEmpty()) {
                return null;
            }
            PhoneType type = (PhoneType) typeCombo.getSelectedItem();
            return new PhoneNumber(number, type);
        }

        public void setPhoneNumber(PhoneNumber phoneNumber) {
            if (phoneNumber != null) {
                numberField.setText(phoneNumber.getNumber());
                typeCombo.setSelectedItem(phoneNumber.getType());
            }
        }

        private void removeThisField() {
            if (phoneFields.size() > 1) {
                phoneFields.remove(this);
                fieldsPanel.remove(this);
                fieldsPanel.revalidate();
                fieldsPanel.repaint();
            }
        }
    }
}