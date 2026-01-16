Harshit Dattusalia
2024244
 Transportation Fleet Management System

Project Overview

This project is a simulation of a fleet management system for a logistics company that uses land, air, and water vehicles.

The system helps in managing different vehicles like cars, trucks, buses, airplanes, and ships. The main purpose is to practice Object-Oriented Programming (OOP) concepts and the Java Collections Framework in a real-world scenario.

The program runs in a command-line interface (CLI). Users can interact with menus to manage the fleet.

Key features of the system:

Add new vehicles to the fleet or remove existing ones.

Simulate journeys and track vehicle mileage.

Manage fuel usage and track maintenance needs.

Use dynamic collections (like ArrayList) to hold the fleet, allowing it to grow or shrink.

Save the current fleet data to a .csv file.

Load the fleet data from a file when the program starts.

Sort the fleet by different criteria (Efficiency, Model Name, Max Speed).

Generate reports:

A Full Report listing all vehicles.

A Summary Report showing key statistics (total count, distinct models, fastest/slowest vehicle).

Use of Collections (Assignment 2)

This project uses the Java Collections Framework to manage data dynamically.

a. ArrayList (List<Vehicle>)

Where: Used in FleetManager as the main data structure to store all Vehicle objects.

Justification: An ArrayList is used because it is a resizable array. This is perfect for a fleet, which can grow when new vehicles are added (using add()) or shrink when vehicles are removed (using remove()). It is also simple to iterate over using a standard for loop to perform operations on all vehicles.

b. HashSet (Set<String>)

Where: Used in the FleetManager.generateSummaryReport() method.

Justification: To find the number of distinct vehicle models, all model names are added to a HashSet. A HashSet automatically prevents duplicates. This means we can simply get the size() of the HashSet to get a unique count, which is much easier and more efficient than writing manual logic to check for duplicates.

Sorting and Ordering (Assignment 2)

The system provides multiple ways to sort the fleet.

a. Comparable (Natural Sort)

Where: The Vehicle class implements Comparable<Vehicle>.

How it works: The required compareTo() method is implemented in Vehicle.java. This defines the "natural" or default sort order for the entire fleet.

Logic: The fleet is sorted by calculateFuelEfficiency() in descending order (highest efficiency first). This is used for "Option 1: Sort by Efficiency".

b. Comparator (Secondary Sorts)

Where: The VehicleSorters.java file contains helper classes that implement Comparator<Vehicle>.

How it works: We use Comparator to define additional ways to sort, which are not the default. We have:

SortByModelName: Sorts vehicles alphabetically (A-Z) by their model name.

SortByMaxSpeed: Sorts vehicles by their max speed in descending order (fastest first).

Logic: The FleetManager calls Collections.sort(fleet, VehicleSorters.byModelName) to use these specific sort rules.

c. Collection Utilities

Collections.max() and Collections.min() are used in FleetManager to find the fastest and slowest vehicles based on their max speed. This is used in the summary report.

File I/O and Persistence

The PersistenceManager class handles saving and loading the fleet.

Saving: It uses PrintWriter and FileWriter to loop through the ArrayList of vehicles. Each Vehicle object is converted into a single line of comma-separated values (CSV) and written to the specified file (e.g., fleetdata.csv).

Loading: It uses BufferedReader and FileReader to read the .csv file line by line. Each line is split() by the comma. The code identifies the vehicle type (e.g., "Car", "Truck") and uses the data to create a new object. These new objects are added to a new ArrayList, which is then returned to the FleetManager.

Error Handling: The file-loading method is wrapped in a try-catch block to handle IOException (e.g., file not found). try-with-resources is used to ensure files are closed automatically.

Demonstration of Core OOP Concepts (Assignment 1)

a. Inheritance

All vehicles share common properties (id, model, mileage), which are defined in the base abstract class Vehicle.

Three more abstract classes extend Vehicle to create categories: LandVehicle, AirVehicle, and WaterVehicle.

Concrete classes (e.g., Car, Truck, Airplane, CargoShip) extend these abstract classes. This creates a clear hierarchy and reuses code.

b. Polymorphism

The FleetManager stores all vehicles in a single List<Vehicle>.

When the manager calls v.move(distance) on each item in the list, it doesn't know or care if it's a Car or an Airplane.

Java, at runtime, selects the correct move() method for that specific object (a Car will drive, an Airplane will fly). This is dynamic polymorphism and makes the system very easy to extend.

c. Abstract Classes

Vehicle, LandVehicle, AirVehicle, and WaterVehicle are abstract. They cannot be instantiated.

They act as blueprints. Vehicle has an abstract void move() method, which forces all concrete subclasses to provide their own implementation of how they move.

d. Interfaces

Interfaces are used to provide "plug-in" abilities to classes that may not share an inheritance line.

FuelConsumable: For any vehicle that uses fuel (Car, Truck, Airplane).

CargoCarrier: For any vehicle that can carry cargo (Truck, Airplane, CargoShip).

PassengerCarrier: For any vehicle that carries passengers (Car, Bus, Airplane).

Maintainable: For all vehicles that need maintenance.

This is very flexible, as a Bus can implement PassengerCarrier AND CargoCarrier, an ability it shares with Airplane but not Car.

How to Compile and Run

(Assuming all .java files are in src in their respective package folders)

Open a terminal or command prompt.

Navigate to the project's root folder (the one containing the src folder).

Compile all .java files into a bin directory:
javac -d bin src/fleet/*.java src/vehicles/*.java src/exceptions/*.java src/interfaces/*.java

Run the program from the bin directory:
java -cp bin fleet.Main

