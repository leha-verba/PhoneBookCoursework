package phonedirectory.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SearchPanel extends JPanel {
    private JTextField searchField;
    private JButton searchButton;
    private JButton clearButton;

    public SearchPanel(ActionListener searchListener, ActionListener clearListener) {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createTitledBorder("Поиск"));

        searchField = new JTextField();
        searchField.setToolTipText("Введите ФИО или номер телефона...");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        searchButton = new JButton("Найти");
        clearButton = new JButton("Очистить");

        searchButton.addActionListener(searchListener);
        clearButton.addActionListener(clearListener);
        searchField.addActionListener(searchListener); // Поиск по Enter

        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);

        add(searchField, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);
    }

    public String getSearchText() {
        return searchField.getText().trim();
    }

    public void clear() {
        searchField.setText("");
    }
}