public class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private String licensePlate;
    private String color;
    private String type;

    Vehicle(String vehicleId, String brand, String model, String licensePlate, String color, String type)
    {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.licensePlate = licensePlate;
        this.color = color;
        this.type = type;
    }

    Vehicle()
    {

    }

    // Setter Method
    public void setVehicleId( String vehicleId)
    {
        this.vehicleId = vehicleId;
    }

    public void setBrand(String brand)
    {
        this.brand = brand;
    }

    public void setModel(String model)
    {
        this.model = model;
    }

    public void setLicensePlate(String licensePlate)
    {
        this.licensePlate = licensePlate;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Getter Methods
    public String getVehicleId()
    {
        return vehicleId;
    }

    public String getBrand()
    {
        return brand;
    }

    public String getModel()
    {
        return model;
    }

    public String getLicensePlate()
    {
        return licensePlate;
    }

    public String getColor(){
        return color;
    }

    public String getType()
    {
        return type;
    }

    public String getDetails() {
        return ("Vehicle ID: " + vehicleId + ", Brand: " + brand + ", Model: " + model
                + ", Plate: " + licensePlate + ", Color: " + color + ", Type: " + type);
    }
}

