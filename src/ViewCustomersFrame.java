import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewCustomersFrame extends JFrame {

    private JTable customersTable;
    private DefaultTableModel tableModel;

    public ViewCustomersFrame() {
        super("View Customers");

        setLayout(new BorderLayout());

        // Table setup
        tableModel = new DefaultTableModel();
        customersTable = new JTable(tableModel);

        // Define columns
        tableModel.addColumn("Customer ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Contact");
        tableModel.addColumn("CNIC");

        // Load data from Database
        loadCustomersFromDB();

        // Scroll pane for table
        JScrollPane scrollPane = new JScrollPane(customersTable);
        add(scrollPane, BorderLayout.CENTER);

        // Frame settings
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadCustomersFromDB() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM customer";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                String id = rs.getString("customerId");
                String name = rs.getString("name");
                String contact = rs.getString("contact");
                String cnic = rs.getString("cnic");

                // Add row to table
                tableModel.addRow(new Object[]{id, name, contact, cnic});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading customers: " + e.getMessage());
        }
    }
}
