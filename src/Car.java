public class Car extends Vehicle{

    protected int price;
    protected int numberOfDoors;

    public Car(){
        price=10000;
        numberOfDoors=4;


    }

    public Car(int p,int no_of_D){
        price=p;
        numberOfDoors=no_of_D;
    }
    public Car(String brand,int model,int vehicleId,int p,int no_of_D ){
        this.brand=brand;
        this.vehicleId=vehicleId;
        this.model=model;
        price=p;
        numberOfDoors=no_of_D;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }
    @Override
    public double calculateTax() {
        return price * 0.10;
    }

    @Override
    public String scheduleService() {
        return ("Car service scheduled every 6 months.");
    }

    @Override
    public double serviceCost() {
        return 5000;
    }
    @Override
    public String toString() {
        return "Brand: "+getBrand()+",\n Model: "+getModel()+",\n VehicleID: "+getVehicleId()+"\nServiceCost"+serviceCost();
    }




}
