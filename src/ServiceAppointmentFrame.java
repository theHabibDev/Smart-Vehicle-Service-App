import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ServiceAppointmentFrame extends JFrame implements ActionListener {
    private JTextField appointmentIdField, vehicleIdField, customerIdField, appointmentDateField, serviceTypeField;
    private JButton bookAppointmentButton;

    public ServiceAppointmentFrame() {
        super("Book Service Appointment");

        // Main container with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        formPanel.add(new JLabel("Appointment ID:"));
        appointmentIdField = new JTextField();
        formPanel.add(appointmentIdField);

        formPanel.add(new JLabel("Vehicle ID:"));
        vehicleIdField = new JTextField();
        formPanel.add(vehicleIdField);

        formPanel.add(new JLabel("Customer ID:"));
        customerIdField = new JTextField();
        formPanel.add(customerIdField);

        formPanel.add(new JLabel("Appointment Date (yyyy-mm-dd):"));
        appointmentDateField = new JTextField();
        formPanel.add(appointmentDateField);

        formPanel.add(new JLabel("Service Type:"));
        serviceTypeField = new JTextField();
        formPanel.add(serviceTypeField);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bookAppointmentButton = new JButton("Book Appointment");
        bookAppointmentButton.addActionListener(this);
        buttonPanel.add(bookAppointmentButton);

        // Add to main panel
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Frame settings
        add(mainPanel);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bookAppointmentButton) {
            bookServiceAppointment();
        }
    }

    private void bookServiceAppointment() {
        String appointmentId = appointmentIdField.getText();
        String vehicleId = vehicleIdField.getText();
        String customerId = customerIdField.getText();
        String appointmentDate = appointmentDateField.getText();
        String serviceType = serviceTypeField.getText();

        // Validate fields
        if (appointmentId.isEmpty() || vehicleId.isEmpty() || customerId.isEmpty()
                || appointmentDate.isEmpty() || serviceType.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            java.sql.Date sqlAppointmentDate = java.sql.Date.valueOf(appointmentDate);

            try (Connection con = DBConnection.getConnection()) {
                // Check if vehicle exists
                PreparedStatement vehicleCheckStmt = con.prepareStatement("SELECT * FROM vehicle WHERE vehicleId = ?");
                vehicleCheckStmt.setString(1, vehicleId);
                ResultSet vehicleResult = vehicleCheckStmt.executeQuery();

                // Check if customer exists
                PreparedStatement customerCheckStmt = con.prepareStatement("SELECT * FROM customer WHERE customerId = ?");
                customerCheckStmt.setString(1, customerId);
                ResultSet customerResult = customerCheckStmt.executeQuery();

                if (!vehicleResult.next() || !customerResult.next()) {
                    JOptionPane.showMessageDialog(this, "Invalid Vehicle or Customer ID.");
                    return;
                }

                // Insert appointment
                String insertQuery = "INSERT INTO serviceappointment(appointmentId, vehicleId, customerId, appointmentDate, serviceType) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pstmt = con.prepareStatement(insertQuery);
                pstmt.setString(1, appointmentId);
                pstmt.setString(2, vehicleId);
                pstmt.setString(3, customerId);
                pstmt.setDate(4, sqlAppointmentDate);
                pstmt.setString(5, serviceType);

                int rows = pstmt.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Service Appointment booked successfully!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to book service appointment.");
                }
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Use yyyy-mm-dd.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        appointmentIdField.setText("");
        vehicleIdField.setText("");
        customerIdField.setText("");
        appointmentDateField.setText("");
        serviceTypeField.setText("");
    }
}
