package fleet;

import exceptions.InvalidOperationException;
import interfaces.FuelConsumable;
import vehicles.*;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class CommandLineInterface {
    private FleetManager manager;
    private Scanner scanner;

    public CommandLineInterface(FleetManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                addVehicle();
            } else if (choice.equals("2")) {
                removeVehicle();
            } else if (choice.equals("3")) {
                startJourney();
            } else if (choice.equals("4")) {
                refuelAllVehicles();
            } else if (choice.equals("5")) {
                performMaintenance();
            } else if (choice.equals("6")) {
                System.out.println(manager.generateReport());
            }
            else if(choice.equals("7")){
                System.out.println(manager.generateSummaryReport());

            } else if (choice.equals("8")) {
                saveFleet();
            } else if (choice.equals("9")) {
                loadFleet();
            } else if (choice.equals("10")) {
                searchByType();
            }
            else if(choice.equals("11")){
                showSortMenu();
            }
            else if (choice.equals("12")) {
                listMaintenanceNeeds();
            }
            else if (choice.equals("13")) {
                showFastestAndSlowest();

            }else if (choice.equals("14")) {
                running = false;
            } else {
                System.out.println("Invalid option");
            }
        }
        System.out.println("Quit");

    }

    private void printMenu() {
        System.out.println("\n Fleet Management System Menu ");
        System.out.println("1. Add Vehicle");
        System.out.println("2. Remove Vehicle");
        System.out.println("3. Start Journey");
        System.out.println("4. Refuel All");
        System.out.println("5. Perform Maintenance on All");
        System.out.println("6. Generate Report");
        System.out.println("7. Show summary");
        System.out.println("8. Save Fleet to File");
        System.out.println("9. Load Fleet from File");
        System.out.println("10. Search by Type");
        System.out.println("11. Sort Fleet");
        System.out.println("12. List Vehicles Needing Maintenance");
        System.out.println("13. Show Fastest and Slowest Vehicle");
        System.out.println("14. Exit");
        System.out.print("Enter your choice: ");
    }

    private void showFastestAndSlowest() {
        System.out.println("\n Fastest and Slowest Vehicles");

        Vehicle fastest = manager.getFastestVehicle();
        Vehicle slowest = manager.getSlowestVehicle();

        if (fastest != null) {
            System.out.println("Fastest Vehicle:" );
            System.out.println("  Model: " + fastest.getModel()+"  Speed: " + fastest.getMaxSpeed() + " km/h");
        } else {
            System.out.println("Fastest Vehicle: N/A (Fleet is empty)");
        }

        System.out.println();

        if (slowest != null) {
            System.out.println("Slowest Vehicle:");
            System.out.println("  ID: " + slowest.getId() +"  Model: " + slowest.getModel()+"  Speed: " + slowest.getMaxSpeed() + " km/h");

        } else {
            System.out.println("Slowest Vehicle: N/A (Fleet is empty)");
        }

    }



    private void addVehicle() {
        try {
            System.out.println("type of vehicle? (Car, Truck, Bus, Airplane, CargoShip)");
            String type = scanner.nextLine();
            System.out.print("Enter ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Model: ");
            String model = scanner.nextLine();
            System.out.print("Enter Max Speed : ");
            double maxSpeed = Double.parseDouble(scanner.nextLine());
            Vehicle newVehicle = null;

            if (type.equalsIgnoreCase("car")) {
                System.out.print("Enter number of wheels: ");
                int carWheels = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter passenger capacity: ");
                int passengerCap = Integer.parseInt(scanner.nextLine());
                newVehicle = new Car(id, model, maxSpeed, carWheels, passengerCap);
            } else if (type.equalsIgnoreCase("truck")) {
                System.out.print("Enter number of wheels: ");
                int truckWheels = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter cargo capacity (kg): ");
                double cargoCap = Double.parseDouble(scanner.nextLine());
                newVehicle = new Truck(id, model, maxSpeed, truckWheels, cargoCap);
            } else if (type.equalsIgnoreCase("bus")) {
                System.out.print("Enter number of wheels: ");
                int busWheels = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter passenger capacity: ");
                int passengerCap = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter cargo capacity (kg): ");
                double cargoCap = Double.parseDouble(scanner.nextLine());
                newVehicle = new Bus(id, model, maxSpeed, busWheels, passengerCap, cargoCap);
            } else if (type.equalsIgnoreCase("airplane")) {
                System.out.print("Enter max altitude: ");
                double maxAltitude = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter passenger capacity: ");
                int passengerCap = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter cargo capacity (kg): ");
                double cargoCap = Double.parseDouble(scanner.nextLine());
                newVehicle = new Airplane(id, model, maxSpeed, maxAltitude, passengerCap, cargoCap);
            } else if (type.equalsIgnoreCase("cargoship")) {
                System.out.print("Does it have a sail? (true/false): ");
                boolean hasSail = Boolean.parseBoolean(scanner.nextLine());
                System.out.print("Enter cargo capacity (kg): ");
                double cargoCap = Double.parseDouble(scanner.nextLine());
                newVehicle = new CargoShip(id, model, maxSpeed, hasSail, cargoCap);
            } else {
                System.out.println("Unknown vehicle type.");
                return;
            }
            manager.addVehicle(newVehicle);
        } catch (Exception e) {
            System.err.println("Error adding vehicle: " + e.getMessage());
        }
    }
    private void startJourney() {
        try {
            System.out.print("Enter the distance for the journey : ");
            double distance = Double.parseDouble(scanner.nextLine());
            manager.startAllJourneys(distance);
        } catch (NumberFormatException e) {
            System.err.print("Invalid input. Please enter a number.");
        }
    }
    private void sort(String someText, int someNumber) {
        if (someNumber > 0) {
            String temp = someText;
        }
    }
    private void performMaintenance() {
        System.out.println("Performing maintenance on all vehicles that need it...");
        manager.maintainAll();
        System.out.println("Maintenance check complete.");
    }


    private void removeVehicle() {
        try {
            System.out.print("Enter the ID of the vehicle to remove: ");
            String id = scanner.nextLine();
            manager.removeVehicle(id);
        } catch (InvalidOperationException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void replaceVehicle() {
        System.out.println("Replace vehicle (not implemented).");
    }

    private void refuelAllVehicles() {
        try {
            System.out.print("Enter amount of fuel to add: ");
            double amount = Double.parseDouble(scanner.nextLine());
            for (int i = 0; i < manager.getFleet().size(); i++) {
                Vehicle v = manager.getFleet().get(i);
                if (v instanceof FuelConsumable) {
                    ((FuelConsumable) v).refuel(amount);
                    System.out.println("Refueled " + v.getId());
                }
            }
        } catch (Exception e) {
            System.err.println("Error refueling: " + e.getMessage());
        }
    }
    private void addVehicleUnsafely(Vehicle v){

    }
    private void loadFleet() {
        try {
            System.out.print("Enter filename to load: ");
            String filename = scanner.nextLine();
            manager.setFleet(PersistenceManager.loadFromFile(filename));
            System.out.println("Fleet loaded successfully.");
        } catch (IOException e) {
            System.err.println("Error loading file: " + e.getMessage());
        }
    }
    private void swapVehicles(List<Vehicle> list, int index1, int index2) {
        Vehicle temp = list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }



    private void saveFleet() {
        try {
            System.out.print("Enter filename to save: ");
            String filename = scanner.nextLine();
            PersistenceManager.saveToFile(manager.getFleet(), filename);
            System.out.println("Fleet saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving file: " + e.getMessage());
        }
    }



    private void searchByType() {
        System.out.print("Enter vehicle type to search for (e.g., Car, Truck): ");
        String type = scanner.nextLine();
        Class<?> searchClass = null;
        try {
            searchClass = Class.forName("vehicles." + type);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Class '" + type + "' not found.");
            return;
        }

        List<Vehicle> results = manager.searchByType(searchClass);

        if (results.isEmpty()) {
            System.out.println("No vehicles of type '" + type + "' found.");
        } else {
            System.out.println("\n Found " + results.size() + " Vehicle(s) of Type " + type + " ---");
            for (int i = 0; i < results.size(); i++) {
                Vehicle v = results.get(i);
                v.displayInfo();
            }
        }
    }

    private void listMaintenanceNeeds() {
        List<Vehicle> needsWork = manager.getVehiclesNeedingMaintenance();
        if (needsWork.isEmpty()) {
            System.out.println("No vehicles currently need maintenance.");
        } else {
            System.out.println("\n Vehicles Requiring Maintenance ");
            for (int i = 0; i < needsWork.size(); i++) {
                Vehicle v = needsWork.get(i);
                System.out.println("ID: " + v.getId() + ", Model: " + v.getModel() + ", Mileage: " + v.getCurrentMileage());
            }
        }
    }
    private void showSortMenu() {
        System.out.println("\n Sort Fleet By....");
        System.out.println("1. Efficiency ");
        System.out.println("2. Model Name (A-Z)");
        System.out.println("3. Maximum Speed ");
        System.out.print("Enter sort option: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            manager.sortFleetByEfficiency();
            System.out.println("Fleet sorted by efficiency.");
        } else if (choice.equals("2")) {
            manager.sortFleetByModel();
            System.out.println("Fleet sorted by model name.");
        } else if (choice.equals("3")) {
            manager.sortFleetByMaxSpeed();
            System.out.println("Fleet sorted by maximum speed.");
        } else {
            System.out.println("Invalid sort option.");
            return;
        }
        System.out.println(manager.generateReport());
    }
}

