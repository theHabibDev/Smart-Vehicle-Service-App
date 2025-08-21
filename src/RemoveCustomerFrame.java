import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RemoveCustomerFrame extends JFrame {
    public RemoveCustomerFrame() {
        setTitle("Remove Customer");
        setSize(350, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel formPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        JLabel idLabel = new JLabel("Customer ID:");
        JTextField idField = new JTextField();
        formPanel.add(idLabel);
        formPanel.add(idField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton removeButton = new JButton("Remove");
        removeButton.setPreferredSize(new Dimension(100, 30));
        buttonPanel.add(removeButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        removeButton.addActionListener(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Customer ID" +
                        " cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                CustomerManager manager = new CustomerManager();
                if(manager.customerExists(id)) {
                    JOptionPane.showMessageDialog(this, "Customer with" +
                            " ID \"" + id + "\" removed.");
                    manager.removeCustomer(id);
                    idField.setText("");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Customer" +
                            " with ID \"" + id + "\" not found.");
                    idField.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error" +
                        " removing customer: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(mainPanel);
        setVisible(true);
    }
}