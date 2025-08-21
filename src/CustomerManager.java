import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class CustomerManager {
    Scanner scanner = new Scanner(System.in);

    ArrayList<Customer> customers = new ArrayList<>();

    public boolean customerExists(String customerId)
    {
        try(Connection con = DBConnection.getConnection()){
            String query = "select customerId from customer where customerId = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        }
        catch (SQLException e)
        {
            System.out.println("Error fetching customer with thid ID " + e);
            return false;
        }
    }

    public void addCustomer(Customer customr) {
        while (true) {
            try (Connection con = DBConnection.getConnection()) {

                String query = "Insert into customer(customerId, name, contact, cnic) values (?, ?, ?, ?)";
                PreparedStatement pstmt = con.prepareStatement(query);

                System.out.print("Enter customer id: ");
                String cId = scanner.nextLine();

                if (customerExists(cId)) {
                    System.out.println("Customer with this ID already exists. Try different customer ID");
                    continue;
                }
                pstmt.setString(1, cId);

                System.out.print("Enter customer name: ");
                String cname = scanner.nextLine();
                pstmt.setString(2, cname);

                System.out.print("Enter the customer contact number: ");
                String contact = scanner.nextLine();
                pstmt.setString(3, contact);

                System.out.print("Enter customer CNIC: ");
                String cnic = scanner.nextLine();
                pstmt.setString(4, cnic);

                pstmt.executeUpdate();

                Customer customer = new Customer(cId, cname, contact, cnic);

                customers.add(customer);

                System.out.println("-------Customer registered Successfully-------");
                break;

            } catch (SQLException e) {
                System.out.println("Error fetching transactions from DB: " + e.getMessage());
            }
        }
    }

    public void showCustomers()
    {
        try(Connection con = DBConnection.getConnection()) {
            String query = "Select * from customer";

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);


            System.out.println("----------All Customers in Database-------------");
            while (rs.next()){
                System.out.println("Customer Id: " + rs.getString(1) +
                        ", Customer Name: " + rs.getString(2) +
                        ", Contact: " + rs.getString(3) +
                        ", CNIC: " + rs.getString(4));
            }

        }

        catch (SQLException e) {
            System.out.println("Error fetching transactions from DB: " + e.getMessage());
        }
    }

    public void removeCustomer(String customerId)
    {
        try(Connection con = DBConnection.getConnection()) {
            String query = "Delete from customer where customerId = ?";
            if(customerExists(customerId))
            {
                PreparedStatement pstm = con.prepareStatement(query);
                pstm.setString(1, customerId);
                pstm.executeUpdate();

                System.out.println("Customer removed Successfully");
            }
            else
            {
                System.out.println("Customer with this ID doesn't exist");
            }
        }
        catch (SQLException e)
        {
            System.out.println("Error to get Customer data from database " + e);
        }
    }
}
