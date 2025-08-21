public abstract class Service {

    private String type;

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public abstract double calculateServiceCost();
}
