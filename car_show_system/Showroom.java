/* 
*Showroom Class
manages all car operations such as addding and viewing cars.
Demonstrates polymorphism by handling different car types using Car references */

   import java.util.ArrayList;

public class Showroom {

    private ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
        System.out.println("Car added successfully!");
    }

    public void displayCars() {
        if (cars.isEmpty()) {
            System.out.println("No cars available in showroom.");
            return;
        }

        for (Car c : cars) {
            c.displayInfo();
        }
    }
}

