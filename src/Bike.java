public class Bike extends Vehicle{
    protected int engineCC;
    protected double price;

    public Bike(){
        this.engineCC=engineCC;
        this.price=price;
    }

    public Bike(int id, String brand, int model, double p, int cc) {
        this.brand=brand;
        this.model=model;
        this.vehicleId=id;
        engineCC = cc;
        price=p;
    }

    @Override
    public double calculateTax() {
        return (engineCC > 150) ? price * 0.08 : price * 0.05;
    }

    @Override
    public String scheduleService() {
        return("Bike service scheduled every 4 months.");
    }

    @Override
    public double serviceCost() {
        return 2000;
    }

    @Override
    public String toString() {
        return "Brand: "+getBrand()+",\n Model: "+getModel()+",\n VehicleID: "+getVehicleId();
    }


}




