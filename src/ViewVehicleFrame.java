import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class ViewVehicleFrame extends JFrame {

    private JTable vehicleTable;
    private JScrollPane scrollPane;

    public ViewVehicleFrame() {
        super("View Vehicles");

        // Set up frame layout
        setLayout(new BorderLayout());

        // Table to display vehicle data
        String[] columnNames = {"Vehicle ID", "Brand", "Model", "License Plate", "Color", "Type"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        vehicleTable = new JTable(model);
        scrollPane = new JScrollPane(vehicleTable);
        add(scrollPane, BorderLayout.CENTER);

        // Load data into table from database
        loadVehicleData(model);

        // Frame settings
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    // Method to load vehicle data from the database into the JTable
    private void loadVehicleData(DefaultTableModel model) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM vehicle";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            // Adding rows to the table model
            while (rs.next()) {
                String vehicleId = rs.getString("vehicleId");
                String brand = rs.getString("brand");
                String modelVal = rs.getString("model");
                String licensePlate = rs.getString("licensePlate");
                String color = rs.getString("color");
                String type = rs.getString("type");

                model.addRow(new Object[]{vehicleId, brand, modelVal, licensePlate, color, type});
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        }
    }
}
