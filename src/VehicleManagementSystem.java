import java.util.Scanner;

public class VehicleManagementSystem implements Maintenance {

    protected Vehicle[] vehicles;
    protected int capacity;
    protected static int counter=0;

    public VehicleManagementSystem(int capacity){
        this.capacity=capacity;
        vehicles=new Vehicle[capacity];
    }
    @Override
    public void addVehicleDetails(Vehicle vehicle){
        if(counter<capacity){
            vehicles[counter]=vehicle;
            counter++;
        }
        else System.out.println("no capacity");


    }

    @Override
    public void printVehicleDetails() {
        for (int i=0;i<counter;i++){
            System.out.println("Brand: "+vehicles[i].getBrand()+
                    ",\nModel: "+vehicles[i].getModel()+
                    ",\nID: "+vehicles[i].getVehicleId()+
                    "\nTax: "+vehicles[i].calculateTax()+"\nService Cost:"+vehicles[i].serviceCost()+"\nSchedule Service: "+vehicles[i].scheduleService()

            );
        }

    }

    public boolean runMenu(){
        Scanner sc=new Scanner(System.in);
        System.out.println();
        System.out.println("Vehicles Management System: ");
        System.out.println("1.Add Vehicle Details");
        System.out.println("2.Print Vehicle Details Details");
        System.out.println("3.Search Vehicle ById");
        System.out.println("4.Exit.");
        System.out.println("Please choose your options.");
        int choice= sc.nextInt();
        switch (choice){
            case 1:addvehicleDetails();
                break;
            case 2:printVehicleDetails();
                break;
            case 3:searchVehicleById();
                break;
            case 4:return true;
            default:
                System.out.println("TRY AGAIN!");

        }
        return false;

    }

    public void addvehicleDetails() {
        Scanner scan = new Scanner(System.in);

        if (counter < capacity) {
            System.out.println("Please choose an option.");
            System.out.println("1.CAR.");
            System.out.println("2.BIKE.");
            System.out.println("3.TRUCK.");


            int choice = scan.nextInt();
            scan.nextLine();//to consume newline entered by user

            System.out.println("Please enter the Brand name: ");
            String brand = scan.nextLine();
            System.out.println("Please enter id: ");
            int Id = scan.nextInt();
            System.out.println("Please enter the model: ");
            int model = scan.nextInt();

            switch (choice) {
                case 1://Car
                    System.out.println("Please enter the price and number of doors: ");
                    int price = scan.nextInt();
                    int no_of_Doors = scan.nextInt();
                    addVehicleDetails(new Car(brand, model, Id, price, no_of_Doors));
                    break;
                case 2://Bike
                    System.out.println("Please enter the price and Vehicle CC: ");
                    double p = scan.nextDouble();
                    int cc = scan.nextInt();
                    addVehicleDetails(new Bike(Id, brand, model, p, cc));
                    break;
                case 3://Truck
                    System.out.println("Please enter price and loadCapacity" +
                            ": ");
                    double P = scan.nextDouble();
                    int LC = scan.nextInt();
                    addVehicleDetails(new Truck(brand, Id, model, P, LC));
                    break;
                default:
                    System.out.println("Invalid Vehicle type");


            }
        } else System.out.println("is Full");
    }
    public void searchVehicleById() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Vehicle ID to search: ");
        int searchId = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < counter; i++) {
            if (vehicles[i].getVehicleId() == searchId) {
                System.out.println("Vehicle Found!");
                System.out.println("Brand: " + vehicles[i].getBrand());
                System.out.println("Model: " + vehicles[i].getModel());
                System.out.println("ID: " + vehicles[i].getVehicleId());
                System.out.println("Tax: " + vehicles[i].calculateTax());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Vehicle with ID " + searchId + " not found.");
        }
    }


    public static void main(String[] args) {

        boolean exit = false;
        Maintenance sys = new VehicleManagementSystem(3);
        while (!exit) {
            exit = sys.runMenu();
        }

    }}

