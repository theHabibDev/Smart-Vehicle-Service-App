import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddVehicleFrame extends JFrame implements ActionListener {
    private JTextField idField, brandField, modelField, plateField, colorField, typeField;
    private JButton addButton;

    public AddVehicleFrame() {
        super("Add Vehicle");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        idField = new JTextField();
        brandField = new JTextField();
        modelField = new JTextField();
        plateField = new JTextField();
        colorField = new JTextField();
        typeField = new JTextField();

        formPanel.add(new JLabel("Vehicle ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Brand:"));
        formPanel.add(brandField);
        formPanel.add(new JLabel("Model:"));
        formPanel.add(modelField);
        formPanel.add(new JLabel("License Plate:"));
        formPanel.add(plateField);
        formPanel.add(new JLabel("Color:"));
        formPanel.add(colorField);
        formPanel.add(new JLabel("Type (Car/Bike):"));
        formPanel.add(typeField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        addButton = new JButton("Add Vehicle");
        addButton.setPreferredSize(new Dimension(150, 30));
        buttonPanel.add(addButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(this);

        add(mainPanel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            addVehicleToDatabase();
        }
    }

    private void addVehicleToDatabase() {
        String id = idField.getText().trim();
        String brand = brandField.getText().trim();
        String model = modelField.getText().trim();
        String plate = plateField.getText().trim();
        String color = colorField.getText().trim();
        String type = typeField.getText().trim();

        if (id.isEmpty() || brand.isEmpty() || model.isEmpty() || plate.isEmpty()
                || color.isEmpty() || type.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        Vehicle vehicle = new Vehicle(id, brand, model, plate, color, type);
        VehicleManager vehicleManager = new VehicleManager();

        if (vehicleManager.vehicleExists(id)) {
            JOptionPane.showMessageDialog(this, "Vehicle already" +
                    " exists with this ID!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO vehicle(vehicleId, brand, model, licensePlate," +
                    " color, type) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, id);
            pstmt.setString(2, brand);
            pstmt.setString(3, model);
            pstmt.setString(4, plate);
            pstmt.setString(5, color);
            pstmt.setString(6, type);

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Vehicle added successfully!");
                clearFields();
                dispose();  // close the form
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add vehicle. Please try again.");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        idField.setText("");
        brandField.setText("");
        modelField.setText("");
        plateField.setText("");
        colorField.setText("");
        typeField.setText("");
    }
}