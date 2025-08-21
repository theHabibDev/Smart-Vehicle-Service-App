import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewAppointmentFrame extends JFrame {

    public ViewAppointmentFrame() {
        setTitle("View Appointments");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columnNames = {
                "Appointment ID", "Vehicle ID", "Customer ID",
                "Appointment Date", "Service Type", "Cost"
        };

        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // JDBC connection and query
        try (Connection con = DBConnection.getConnection()){
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM serviceappointment");

            while (rs.next()) {
                Object[] row = {
                        rs.getString("appointmentId"),
                        rs.getString("vehicleId"),
                        rs.getString("customerId"),
                        rs.getString("appointmentDate"),
                        rs.getString("serviceType"),
                        rs.getDouble("cost")
                };
                model.addRow(row);
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading appointments:\n" + e.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
