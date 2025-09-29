package view;

import controller.CurrencyController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CurrencyConverterView extends JFrame {
    private JTextField amountField;
    private JComboBox<String> fromCurrency;
    private JComboBox<String> toCurrency;
    private JButton convertButton;
    private JLabel resultLabel;

    private CurrencyController controller;

    public CurrencyConverterView() {
        controller = new CurrencyController();

        setTitle("Currency Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 5, 5));

        panel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        panel.add(new JLabel("From:"));
        fromCurrency = new JComboBox<>(new String[]{"USD", "EUR", "GBP", "JPY", "CHF", "AUD", "CAD", "CNY"});
        panel.add(fromCurrency);

        panel.add(new JLabel("To:"));
        toCurrency = new JComboBox<>(new String[]{"USD", "EUR", "GBP", "JPY", "CHF", "AUD", "CAD", "CNY"});
        panel.add(toCurrency);

        convertButton = new JButton("Convert");
        panel.add(convertButton);

        panel.add(new JLabel("Result:"));
        resultLabel = new JLabel("0.00");
        panel.add(resultLabel);

        add(panel);

        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    String from = (String) fromCurrency.getSelectedItem();
                    String to = (String) toCurrency.getSelectedItem();
                    double result = controller.convert(from, to, amount);
                    resultLabel.setText(String.format("%.2f", result));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Please enter a valid number.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CurrencyConverterView().setVisible(true);
        });
    }
}
