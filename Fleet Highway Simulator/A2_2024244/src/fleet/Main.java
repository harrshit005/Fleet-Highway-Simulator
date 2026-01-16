package fleet;

import exceptions.InvalidOperationException;
import vehicles.*;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws InvalidOperationException, IOException {

        FleetManager manager = new FleetManager();

        System.out.println("Demo Program ");

        System.out.println("Creating vehicles...");
        Car myCar = new Car("C101", "fortuner", 250, 4, 5);
        Truck myTruck = new Truck("T201", "tata", 100, 9, 5000);
        Bus myBus = new Bus("B301", "volvoo", 100, 8, 50, 500);
        Airplane myPlane = new Airplane("A401", "air456", 900, 35000, 200, 10000);
        CargoShip myShip = new CargoShip("S501", "titanic", 40, false, 50000);

        System.out.println("Adding vehicles to the fleet");
        manager.addVehicle(myCar);
        manager.addVehicle(myTruck);
        manager.addVehicle(myBus);
        manager.addVehicle(myPlane);
        manager.addVehicle(myShip);

        System.out.println("\nPutting fuel in the vehicles...");
        myCar.refuel(50);
        myTruck.refuel(100);
        myBus.refuel(80);
        myPlane.refuel(5000);
        myShip.refuel(10000);

        System.out.println("\nStarting a 100km journey");
        manager.startAllJourneys(100);

        System.out.println(manager.generateReport());

        String filename = "demo_fleet.csv";
        System.out.println("Saving the fleet to the file: " + filename);
        PersistenceManager.saveToFile(manager.getFleet(), filename);
        System.out.println("Saved successfully!");

        System.out.println("\nDemo is finished ,Start the menu. ");

        CommandLineInterface menu = new CommandLineInterface(manager);
        menu.start();
    }
}