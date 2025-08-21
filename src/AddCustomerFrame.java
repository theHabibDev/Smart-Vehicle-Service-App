import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddCustomerFrame extends JFrame implements ActionListener {
    private JTextField idField, nameField, contactField, cnicField;
    private JButton saveButton;
    private CustomerManager customerManager;

    AddCustomerFrame() {
        setTitle("Register Customer");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        customerManager = new CustomerManager();

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        contactField = new JTextField();
        cnicField = new JTextField();

        formPanel.add(new JLabel("Customer ID: "));
        formPanel.add(idField);
        formPanel.add(new JLabel("Name: "));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Contact: "));
        formPanel.add(contactField);
        formPanel.add(new JLabel("CNIC: "));
        formPanel.add(cnicField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        saveButton = new JButton("Save Customer");
        saveButton.setPreferredSize(new Dimension(150, 30));
        buttonPanel.add(saveButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        saveButton.addActionListener(this);

        add(mainPanel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == saveButton) {
            String id = idField.getText();
            String name = nameField.getText();
            String contact = contactField.getText();
            String cnic = cnicField.getText();

            if (id.isEmpty() || name.isEmpty() || contact.isEmpty() || cnic.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            else {
                saveCustomer();
            }

            // Clear fields
            idField.setText("");
            nameField.setText("");
            contactField.setText("");
            cnicField.setText("");
        }
    }

    public void saveCustomer() {
        String id = idField.getText();
        String name = nameField.getText();
        String contact = contactField.getText();
        String cnic = cnicField.getText();

        try (Connection con = DBConnection.getConnection()) {
            // Check if customer exists first
            if (customerManager.customerExists(id)) {
                JOptionPane.showMessageDialog(this, "Customer already" +
                        " exists with this ID.");
                return;
            }

            String query = "INSERT INTO customer (customerId, name, contact, cnic) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, contact);
            pstmt.setString(4, cnic);

            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Customer added successfully!");
            dispose(); // Close the window

        } catch (SQLException ex) {
            ex.printStackTrace(); // See full SQL error
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

}