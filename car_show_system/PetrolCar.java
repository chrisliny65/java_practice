/* PetrolCar class represent the petrol vehicles in the showroom.It inherits the common properties from car class */
public class PetrolCar extends Car {
    //Specific attributes for petrolcars
    private  double fuelCapacity;
    // Constructor
    public PetrolCar (int id,String brand,String model,double price,double fuelCapacity){
        super(id,brand,model,price);//calls the parent constructor
        this.fuelCapacity = fuelCapacity;
    }
    //displays petrol car details
    @Override
    public void displayInfo() {
        System.out.println("Petrol Car | ID: " + id +
             " | Brand: " + brand +
             " | Model: " + model +
             " | Price: " + price +
             " | Fuel Capacity: " + fuelCapacity + "L"
             
              );
    }
}