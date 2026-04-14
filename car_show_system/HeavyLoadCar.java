/* HeavyLoadCar class
Represents heavy loads vehicles such as truck and cargo transport vehicles.*/


public class HeavyLoadCar extends Car {

    private double maxLoad;

    public HeavyLoadCar(int id, String brand, String model, double price, double maxLoad) {
        super(id, brand, model, price);   // FIXED
        this.maxLoad = maxLoad;
    }

    @Override
    public void displayInfo() {
        System.out.println("Heavy Load Car | ID: " + id +
                " | Brand: " + brand +
                " | Model: " + model +
                " | Price: " + price +
                " | Max Load: " + maxLoad + " tons");
    }
}
