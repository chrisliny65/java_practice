/* ElectricCar class
* represent electric vehicles powered by batteries
.*/

public class ElectricCar extends Car {
    private double batteryCapacity;

    public ElectricCar(int id, String brand, String model, double price, double batteryCapacity) {
        super(id, brand, model, price);
        this.batteryCapacity = batteryCapacity;
    }

    

   @Override
public void displayInfo() {
    System.out.println("Electric Car | Brand: " + brand +
            " | Model: " + model +
            " | Price: " + price +
            " | Battery Capacity: " + batteryCapacity + " kWh");
}

}

