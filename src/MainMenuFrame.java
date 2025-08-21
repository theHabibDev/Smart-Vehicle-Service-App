import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenuFrame extends JFrame implements ActionListener {
    private JButton registerCustomerButton, viewCustomersButton, removeCustomerButton, showVehiclesButton,
            addVehicleButton, removeVehicleButton, bookAppointmentButton, viewAppointmentsButton, exitButton;

    public MainMenuFrame() {
        super("Smart Vehicle Service Management System");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridLayout(9, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        registerCustomerButton = createStyledButton("1. Register Customer");
        viewCustomersButton = createStyledButton("2. View Customers");
        removeCustomerButton = createStyledButton("3. Remove Customer");
        showVehiclesButton = createStyledButton("4. Show Vehicles");
        addVehicleButton = createStyledButton("5. Add Vehicle");
        removeVehicleButton = createStyledButton("6. Remove Vehicle");
        bookAppointmentButton = createStyledButton("7. Book Service Appointment");
        viewAppointmentsButton = createStyledButton("8. View Appointments");
        exitButton = createStyledButton("9. Exit");

        mainPanel.add(registerCustomerButton);
        mainPanel.add(viewCustomersButton);
        mainPanel.add(removeCustomerButton);
        mainPanel.add(showVehiclesButton);
        mainPanel.add(addVehicleButton);
        mainPanel.add(removeVehicleButton);
        mainPanel.add(bookAppointmentButton);
        mainPanel.add(viewAppointmentsButton);
        mainPanel.add(exitButton);

        registerCustomerButton.addActionListener(this);
        viewCustomersButton.addActionListener(this);
        removeCustomerButton.addActionListener(this);
        showVehiclesButton.addActionListener(this);
        addVehicleButton.addActionListener(this);
        removeVehicleButton.addActionListener(this);
        bookAppointmentButton.addActionListener(this);
        viewAppointmentsButton.addActionListener(this);
        exitButton.addActionListener(this);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setPreferredSize(new Dimension(300, 45));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerCustomerButton) {
            new AddCustomerFrame();
        } else if (e.getSource() == viewCustomersButton) {
            new ViewCustomersFrame();
        } else if (e.getSource() == removeCustomerButton) {
            new RemoveCustomerFrame();
        } else if (e.getSource() == showVehiclesButton) {
            new ViewVehicleFrame();
        } else if (e.getSource() == addVehicleButton) {
            new AddVehicleFrame();
        } else if (e.getSource() == removeVehicleButton) {
            new RemoveVehicleFrame();
        } else if (e.getSource() == bookAppointmentButton) {
            new ServiceAppointmentFrame();
        } else if (e.getSource() == viewAppointmentsButton) {
            new ViewAppointmentFrame();
        } else if (e.getSource() == exitButton) {
            int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?",
                    "Exit Confirmation", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
}