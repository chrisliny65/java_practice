/* Abstract class Car
  * this class defines the common properties and behaviours of all car types.this demonstrates ABSTRACTION & INHERITANCE.INHERITANCE.
(all specific car classes will extend this class.) */

public abstract class Car {
    //Common attributes for all Cars
    protected int id;
    protected String brand;
    protected String model;
    protected double price;
    //Constructor to initialize common car attributes
    public Car(int id,String brand,String model,double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }
    /*
     *Abstract method
     * each child class must provide its own implementation of displayInfo() thus demonstrates polymophism. */
    public abstract void displayInfo();
}