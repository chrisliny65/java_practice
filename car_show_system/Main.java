/*main class entry of the system.
this displays group members, welcome message, menu, and handles user interaction */


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Display group members
        System.out.println("===================");
        System.out.println("   INF 202 - GROUP 2 ASSIGNMENT");
        System.out.println("  CAR SHOWROOM MANAGEMENT SYSTEM");
        System.out.println("======================");
        System.out.println("Group Members:");

        GroupMember[] members = {
            new GroupMember("CHRISTIAN, LILIAN", "BIT/D/2024/0007"),
            new GroupMember("TONBREA MAHALI", "BIT/D/2024/0011"),
            new GroupMember("FABIAN BUZURI", "EIM/D/2024/0014"),
            new GroupMember("MOHAMED IDD", "BIT/E/2024/0002"),
            new GroupMember("BUJILIMA,MASALU","EIM/D/2024/0011"),
            new GroupMember("LAURENT,MADUMA", "BIT/D/2024/0028 ")
        };

        for (GroupMember m : members) {
            m.display();
        }

        System.out.println("============================================");

        Showroom showroom = new Showroom();
         Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CAR TYPES AVAILABLE ---");
            System.out.println("1. Petrol Cars");
            System.out.println("2. Electric Cars");
            System.out.println("3. AI / Automatic Cars");
            System.out.println("4. Heavy Load Cars");
            System.out.println("5. View All Cars");
            System.out.println("6. Exit");

            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPetrolCar(sc, showroom);
                    break;
                case 2:
                    addElectricCar(sc, showroom);
                    break;
                case 3:
                    addAICar(sc, showroom);
                    break;
                case 4:
                    addHeavyLoadCar(sc, showroom);
                    break;
                case 5:
                    showroom.displayCars();
                    break;
                case 6:
                    System.out.println("THANK YOU FOR USING OUR SYSTEM!");
                    return;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }

    // ------- METHODS FOR ADDING DIFFERENT CAR TYPES --------

    static void addPetrolCar(Scanner sc, Showroom showroom) {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Brand: ");
        String brand = sc.nextLine();

        System.out.print("Model: ");
        String model = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Fuel Capacity (L): ");
        double fuel = sc.nextDouble();

        showroom.addCar(new PetrolCar(id, brand, model, price, fuel));
    }

    static void addElectricCar(Scanner sc, Showroom showroom) {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Brand: ");
        String brand = sc.nextLine();

        System.out.print("Model: ");
        String model = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Battery Capacity (kWh): ");
        double battery = sc.nextDouble();

        showroom.addCar(new ElectricCar(id, brand, model, price, battery));
    }

    static void addAICar(Scanner sc, Showroom showroom) {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Brand: ");
        String brand = sc.nextLine();

        System.out.print("Model: ");
        String model = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("AI Level: ");
        String ai = sc.nextLine();

        System.out.print("Self Driving (true/false): ");
        boolean sd = sc.nextBoolean();

        showroom.addCar(new AICar(id, brand, model, price, ai, sd));
    }

    static void addHeavyLoadCar(Scanner sc, Showroom showroom) {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Brand: ");
        String brand = sc.nextLine();

        System.out.print("Model: ");
        String model = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Max Load (tons): ");
        double load = sc.nextDouble();

        showroom.addCar(new HeavyLoadCar(id, brand, model, price, load));
    }
}
