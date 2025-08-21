import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.sql.SQLException;
public class AppointmentManager {

    Scanner scanner = new Scanner(System.in);

    ArrayList<ServiceAppointment> serviceAppointments = new ArrayList<>();
    VehicleManager vehicleManager = new VehicleManager();
    CustomerManager customerManager = new CustomerManager();
    Vehicle vehicle = new Vehicle();

    public void addAppointment(ServiceAppointment appointment)
    {
        try(Connection con = DBConnection.getConnection()) {

            PreparedStatement vCheck = con.prepareStatement("SELECT * FROM Vehicle WHERE vehicleId = ?");
            vCheck.setString(1, appointment.getVehicle().getVehicleId());
            ResultSet rs = vCheck.executeQuery();

            if(!rs.next())
            {
                String query = "INSERT INTO vehicle(vehicleId, brand, model, licensePlate, color, type)" +
                        " VALUES (?, ?, ?, ?, ?, ?)";

                PreparedStatement vInsert = con.prepareStatement(query);

                vInsert.setString(1,appointment.getVehicle().getVehicleId());
                vInsert.setString(2, appointment.getVehicle().getBrand());
                vInsert.setString(3, appointment.getVehicle().getModel());
                vInsert.setString(4, appointment.getVehicle().getLicensePlate());
                vInsert.setString(5, appointment.getVehicle().getColor());
                vInsert.setString(6, appointment.getVehicle().getType());

                vInsert.executeUpdate();

                Vehicle vehicle = appointment.getVehicle();

                vehicleManager.vehicles.add(vehicle);

            }

            PreparedStatement cCheck = con.prepareStatement("SELECT * FROM customer WHERE customerId = ?");
            cCheck.setString(1, appointment.getCustomer().getCustomerId());
            rs = cCheck.executeQuery();

            if(!rs.next())
            {
                String query = "INSERT INTO customer(customerId, name, contact, cnic) VALUES (?, ?, ?, ?)";

                PreparedStatement cInsert = con.prepareStatement(query);

                cInsert.setString(1, appointment.getCustomer().getCustomerId());
                cInsert.setString(2, appointment.getCustomer().getName());
                cInsert.setString(3, appointment.getCustomer().getContact());
                cInsert.setString(4, appointment.getCustomer().getCnic());

                cInsert.executeUpdate();

                Customer customer = appointment.getCustomer();

                customerManager.customers.add(customer);
            }

            PreparedStatement aInsert = con.prepareStatement("INSERT INTO serviceappointment" +
                    "(appointmentId, vehicleId, customerId, appointmentDate, serviceType) VALUES (?, ?, ?, ?, ?)");
            aInsert.setString(1, appointment.getAppointmentId());
            aInsert.setString(2, appointment.getVehicle().getVehicleId());
            aInsert.setString(3, appointment.getCustomer().getCustomerId());
            java.sql.Date sqlDate = new java.sql.Date(appointment.getAppointmentDate().getTime());
            aInsert.setDate(4, sqlDate);
            aInsert.setString(5, appointment.getService().getClass().getSimpleName());

            aInsert.executeUpdate();

            serviceAppointments.add(appointment);

            System.out.println("-------Service appointment successfully added!-------");
        }

        catch (SQLException e) {
            System.out.println("Error fetching transactions from DB: " + e.getMessage());
        }
    }

    public void viewAppointments() {

        try (Connection con = DBConnection.getConnection()){

            String query = "select * from serviceappointment";

            boolean found = false;

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next())
            {
                found = true;

                System.out.println("Appointment Id: " + rs.getString(1) +
                        ", Vehicle Id: " + rs.getString(2) +
                        ", Customer Id: " + rs.getString(3) +
                        ", Appointment Date: " + rs.getDate(4)+
                        ", Service Type: " + rs.getString(5) +
                        ", Cost : " + rs.getString(6));
            }

            if (!found) {
                System.out.println("-------No appointments found-------");
                // return;
            }
        }

        catch (SQLException e) {
            System.out.println("Error fetching transactions from DB: " + e.getMessage());
        }
    }

    private boolean appointmentExists(String appointmentId)
    {
        try (Connection con = DBConnection.getConnection()){
            String query = "SELECT appointmentId FROM serviceappointment WHERE appointmentId = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, appointmentId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();  // return true if ID exists
        }
        catch (SQLException e)
        {
            System.out.println("Error checking appointment Existence " + e);
            return false;
        }
    }
    public void setServiceAppointments() throws Exception{

        try {

            System.out.print("Enter appointment id: ");
            String apId = scanner.nextLine();

            if (appointmentExists(apId)) {
                System.out.println("Appointment with this ID already exists. Try again with a different ID");
                return;
            }

            System.out.println("-------Adding Vehicle-------");
            System.out.print("Enter vechile id: ");
            String vId = scanner.next();
            scanner.nextLine();

            String brand = null, model = null, plate = null, color = null, type = null;

            if(vehicleManager.vehicleExists(vId))
            {
                try(Connection con = DBConnection.getConnection())
                {
                    String query = "Select * from vehicle where vehicleId = ?";
                    PreparedStatement pstmt = con.prepareStatement(query);
                    pstmt.setString(1, vId);
                    ResultSet rs = pstmt.executeQuery();

                    if(rs.next()) {
                        vId = rs.getString(1);
                        brand = rs.getString(2);
                        model = rs.getString(3);
                        plate = rs.getString(4);
                        color = rs.getString(5);
                        type = rs.getString(6);
                    }
                }
                catch (SQLException e)
                {
                    System.out.println("Error to get data from vehicle table " + e);
                }
            }
            else {
                System.out.print("Enter vechile brand: ");
                brand = scanner.nextLine();
                System.out.print("Enter vechile model: ");
                model = scanner.nextLine();
                System.out.print("Enter vechile license plate: ");
                plate = scanner.nextLine();
                System.out.print("Enter vechile color: ");
                color = scanner.nextLine();
                System.out.print("Enter the type of vehicle(Car, Bike): ");
                type = scanner.nextLine();
            }

            Vehicle vehicle = new Vehicle(vId, brand, model, plate, color, type);

            // vehicleManager.addVehicle();

            System.out.println("-------Registering customer-------");
            System.out.print("Enter customer id: ");
            String cId = scanner.nextLine();

            String cname = null, contact = null, cnic = null;

            if(customerManager.customerExists(cId))
            {
                try(Connection con = DBConnection.getConnection()) {
                    String query = "Select * from customer where customerId = ?";
                    PreparedStatement pstmt = con.prepareStatement(query);
                    pstmt.setString(1, cId);
                    ResultSet rs = pstmt.executeQuery();

                    if(rs.next()) {
                        cId = rs.getString(1);
                        cname = rs.getString(2);
                        contact = rs.getString(3);
                        cnic = rs.getString(4);
                    }
                }
                catch (SQLException e)
                {
                    System.out.println("Error getting data from Customer " + e);
                }
            }
            else {
                System.out.print("Enter customer name: ");
                cname = scanner.nextLine();
                System.out.print("Enter the customer contact number: ");
                contact = scanner.nextLine();
                System.out.print("Enter customer CNIC: ");
                cnic = scanner.nextLine();
            }

            Customer customer = new Customer(cId, cname, contact, cnic);


            System.out.print("Enter appointment date(dd-MM-yyyy): ");
            String dateStr = scanner.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            java.util.Date date = sdf.parse(dateStr);

            System.out.println("Which serivce do you want");
            System.out.println("1. Tire Repalcement");
            System.out.println("2. Oil Change");
            System.out.print("Enter your choice: ");
            int select = scanner.nextInt();

            //Service service;
            if (select == 1) {
                Service service = new TireReplacement();

                AppointmentManager appointmentManager = new AppointmentManager();
                ServiceAppointment serviceAppointment = new ServiceAppointment(apId, vehicle, customer, service, date);
                appointmentManager.addAppointment(serviceAppointment);
                System.out.println("-------Appointment Successful-------");

            } else if (select == 2) {
                Service service = new OilChange();

                AppointmentManager appointmentManager = new AppointmentManager();
                ServiceAppointment serviceAppointment = new ServiceAppointment(apId, vehicle, customer, service, date);
                appointmentManager.addAppointment(serviceAppointment);
                System.out.println("-------Appointment Successful-------");
            }
        }

        catch (IllegalArgumentException e)
        {
            System.out.println("Enter the correct values " + e);
        }

        scanner.nextLine();
    }
}

