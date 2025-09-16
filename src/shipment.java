public class shipment {
    private int id;
    private String name;
    private String Status;



    public shipment(int id, String name, String Status) {
        this.id = id;
        this.name = name;
        this.Status = Status;

    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {

        this.Status = status;
    }
    public void printShipment() {
        System.out.println("Shipment " + id + ": " + name + ", " + Status);
    }

}
