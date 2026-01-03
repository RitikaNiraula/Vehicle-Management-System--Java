public abstract class Vehicle {

    protected String brand;
    protected  int model;
    protected int vehicleId;


    public Vehicle(){
        brand="TATA";
        model=1;
        vehicleId=100;
    }

    public Vehicle(String b,int m,int id){
        this.brand=b;
        this.model=m;
        this.vehicleId=id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public abstract double calculateTax();
    public abstract String scheduleService();
    public abstract double serviceCost();


    @Override
    public String toString() {
        return "Brand: "+getBrand()+",\n Model: "+getModel()+",\n VehicleID: "+getVehicleId();
    }
}



