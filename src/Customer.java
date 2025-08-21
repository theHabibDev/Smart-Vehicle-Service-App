public class Customer {
    private String customerId;
    private String name;
    private String contact;
    private String cnic;

    Customer(String customerId, String name, String contact, String cnic)
    {
        this.customerId = customerId;
        this.name = name;
        this.contact = contact;
        this.cnic = cnic;
    }

    // Setter Method
    public void setCustomerId(String customerId)
    {
        this.customerId = customerId;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setContact(String contact)
    {
        this.contact =  contact;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    // Getter Method
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String getCnic() {
        return cnic;
    }

    public String getCustomerDetails()
    {
        return ("Customer Id: " + customerId + ", Name: " + name + ", Contact: " + contact + ", CNIC: " + cnic);
    }
}
