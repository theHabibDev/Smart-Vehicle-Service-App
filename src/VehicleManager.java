import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class VehicleManager {

    Scanner scanner = new Scanner(System.in);
    ArrayList<Vehicle> vehicles = new ArrayList<>();
    Vehicle vehicle = new Vehicle();

    public boolean vehicleExists(String vehicleId)
    {
        try(Connection con = DBConnection.getConnection()) {

            String query = "SELECT vehicleId FROM vehicle WHERE vehicleId = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, vehicleId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();  // true if vehicleId exists
        }
        catch (SQLException e)
        {
            System.out.println("Error checking vehicle existence " + e);
            return  false;
        }
    }
    public void addVehicle(Vehicle vehicle1)
    {
        try(Connection con = DBConnection.getConnection()) {
            String query = "Insert into vehicle(vehicleId, brand, model, licensePlate, color, type) " +
                    "values (?, ?, ?, ?, ?, ?)";

            PreparedStatement pstmt = con.prepareStatement(query);

            while (true) {
                try {

                    System.out.print("Enter vechile id: ");
                    String vId = scanner.next();
                    if(vehicleExists(vId))
                    {
                        System.out.println("Vehicle with this ID already exist try a different ID");
                        continue;
                    }
                    pstmt.setString(1, vId);

                    scanner.nextLine(); // Consume new line

                    System.out.print("Enter vechile brand: ");
                    String brand = scanner.nextLine();
                    pstmt.setString(2, brand);

                    System.out.print("Enter vechile model: ");
                    String model = scanner.nextLine();
                    pstmt.setString(3, model);

                    System.out.print("Enter vechile license plate: ");
                    String plate = scanner.nextLine();
                    pstmt.setString(4, plate);

                    System.out.print("Enter vechile color: ");
                    String color = scanner.nextLine();
                    pstmt.setString(5, color);

                    System.out.print("Enter the type of vehicle(Car, Bike): ");
                    String type = scanner.nextLine();
                    pstmt.setString(6, type);


                    pstmt.executeUpdate();

                    Vehicle vehicle = new Vehicle(vId, brand, model, plate, color, type);

                    vehicles.add(vehicle);
                } catch (IllegalArgumentException e) {
                    System.out.println("Enter the correct value " + e);
                    scanner.nextLine();
                }

                System.out.println("-------Vechile Added Successfully-------");
                break;
            }
        }
        catch (SQLException e) {
            System.out.println("Error fetching transactions from DB: " + e.getMessage());
        }
    }

    public void showVehicles()
    {
        try(Connection con = DBConnection.getConnection()){

            String query = "select * from vehicle";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("---------All Vehicles in Database---------");

            while (rs.next())
            {
                System.out.println("Vehicle Id: " + rs.getString(1) +
                        ", Brand: " + rs.getString(2) +
                        ", Model: " + rs.getString(3) +
                        ", license Plate: " + rs.getString(4) +
                        ", Color: " + rs.getString(5) +
                        ", Type: " + rs.getString(6));
            }

        }
        catch (SQLException e) {
            System.out.println("Error fetching transactions from DB: " + e.getMessage());
        }
    }


    public void removeVechile(String vehicleId)
    {

        try (Connection con = DBConnection.getConnection()){

            String query = "Delete from vehicle where vehicleId = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, vehicleId);
            pstmt.executeUpdate();

            if (vehicleExists(vehicleId)) {
                System.out.println("-------Vehicle removed successfully-------");
            }
            else
            {
                System.out.println("Vehicle not found with ID: " + vehicleId);
            }
        }

        catch (SQLException e) {
            System.out.println("Error fetching transactions from DB: " + e.getMessage());
        }
    }
}
