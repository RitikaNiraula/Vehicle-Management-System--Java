public class Truck extends Vehicle{
    protected double price;
    protected int loadCapacity;

    public Truck(){
        price=10000;
        loadCapacity=3;
    }

    public Truck(double p,int LC){
        this.price=p;
        this.loadCapacity=LC;
    }

    public Truck(String brand,int model,int id,double p,int LC ){
        this.brand=brand;
        this.model=model;
        this.vehicleId=id;
        price=p;
        loadCapacity=LC;

    }
    @Override
    public double calculateTax() {
        return price * 0.15;
    }

    @Override
    public String scheduleService() {
        return("Truck service scheduled every 3 months.");
    }

    @Override
    public double serviceCost() {
        return 8000;
    }

    @Override
    public String toString() {

        return ("Brand: "+getBrand()+",\n Model: "+getModel()+",\n VehicleID: "+getVehicleId()+"Load Capacity: " + loadCapacity + " KG" +"Tax: Rs." + calculateTax());
    }
}




