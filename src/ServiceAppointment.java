import java.util.Date;

public class ServiceAppointment{
    final private String appointmentId;
    final private Vehicle vehicle;
    final private Customer customer;
    final private Service service;
    final private Date appointmentDate;

    ServiceAppointment(String appointmentId, Vehicle vehicle, Customer customer, Service service,
                       Date appointmentDate)
    {
        this.appointmentId = appointmentId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.service = service;
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Service getService() {
        return service;
    }

    public Date getAppointmentDate() {
        return appointmentDate;
    }

}
