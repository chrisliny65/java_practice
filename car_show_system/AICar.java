/* AICar Class
* represent AI powered automatic vehicles.
demonstrates advanced car technology.*/

public class AICar extends Car {
    // AI level (e.g., Level 3, Level 4)
    private String aiLevel;
    // Indicates whether the car supports full self-driving
    private boolean selfDriving;
    
     

            // Constructor
            public AICar(int id,String brand,String model, double price, String aiLevel, boolean selfDriving) {
                super(id, brand, model,price);
                this.aiLevel = aiLevel;
                this.selfDriving = selfDriving;

            }
            //displays AI car details
             @Override
    public void displayInfo() {
        System.out.println("Petrol Car | ID: " + id +
             " | Brand: " + brand +
             " | Model: " + model +
             " | Price: " + price +
             " | AI Level: " + aiLevel + 
             " | Self Driving:" + selfDriving);
             
        }
    
     
}