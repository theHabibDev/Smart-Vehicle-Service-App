import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RemoveVehicleFrame extends JFrame {

    public RemoveVehicleFrame() {
        setTitle("Remove Vehicle");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new FlowLayout());

        JLabel idLabel = new JLabel("Enter Vehicle ID:");
        JTextField idField = new JTextField(15);
        JButton removeButton = new JButton("Remove");

        formPanel.add(idLabel);
        formPanel.add(idField);
        formPanel.add(removeButton);

        add(formPanel, BorderLayout.CENTER);

        removeButton.addActionListener(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vehicle ID " +
                        "cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                VehicleManager manager = new VehicleManager();
                if(manager.vehicleExists(id)) {
                    JOptionPane.showMessageDialog(this, "Vehicle" +
                            " with ID \"" + id + "\" removed.");
                    manager.removeVechile(id);
                    idField.setText("");
                    dispose();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Vehicle" +
                            " with ID \"" + id + "\" not found.");
                    idField.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error" +
                        " removing vehicle: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
