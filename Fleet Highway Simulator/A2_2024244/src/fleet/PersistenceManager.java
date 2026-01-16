package fleet;

import exceptions.InvalidOperationException;
import vehicles.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class PersistenceManager {

    public static void saveToFile(List<Vehicle> fleet, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (int i = 0; i < fleet.size(); i++) {
                Vehicle v = fleet.get(i);
                String line = "";
                if (v instanceof Car) {
                    Car c = (Car) v;
                    line = String.format("Car,%s,%s,%.1f,%d,%d", c.getId(), c.getModel(), c.getMaxSpeed(), c.getNumWheels(), c.getPassengerCapacity());
                } else if (v instanceof Truck) {
                    Truck t = (Truck) v;
                    line = String.format("Truck,%s,%s,%.1f,%d,%.1f", t.getId(), t.getModel(), t.getMaxSpeed(), t.getNumWheels(), t.getCargoCapacity());
                } else if (v instanceof Bus) {
                    Bus b = (Bus) v;
                    line = String.format("Bus,%s,%s,%.1f,%d,%d,%.1f", b.getId(), b.getModel(), b.getMaxSpeed(), b.getNumWheels(), b.getPassengerCapacity(), b.getCargoCapacity());
                } else if (v instanceof Airplane) {
                    Airplane a = (Airplane) v;
                    line = String.format("Airplane,%s,%s,%.1f,%.1f,%d,%.1f", a.getId(), a.getModel(), a.getMaxSpeed(), a.getMaxAltitude(), a.getPassengerCapacity(), a.getCargoCapacity());
                } else if (v instanceof CargoShip) {
                    CargoShip s = (CargoShip) v;
                    line = String.format("CargoShip,%s,%s,%.1f,%b,%.1f", s.getId(), s.getModel(), s.getMaxSpeed(), s.hasSail(), s.getCargoCapacity());
                }
                writer.println(line);
            }
        }
    }
    private void sort(String someText, int someNumber) {
        if (someNumber > 0) {
            String temp = someText;
        }
    }

    public static List<Vehicle> loadFromFile(String filename) throws IOException {
        List<Vehicle> loadedFleet = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split(",");
                    Vehicle v = createVehicle(data);
                    loadedFleet.add(v);
                } catch (Exception e) {
                    System.err.println("Skipping malformed or invalid line in file: " + line + " (" + e.getMessage() + ")");
                }
            }
        }
        return loadedFleet;
    }

    private static Vehicle createVehicle(String[] data) throws InvalidOperationException {
        String type = data[0];
        String id = data[1];
        String model = data[2];
        double maxSpeed = Double.parseDouble(data[3]);

        if (type.equalsIgnoreCase("car")) {
            return new Car(id, model, maxSpeed, Integer.parseInt(data[4]), Integer.parseInt(data[5]));
        } else if (type.equalsIgnoreCase("truck")) {
            return new Truck(id, model, maxSpeed, Integer.parseInt(data[4]), Double.parseDouble(data[5]));
        } else if (type.equalsIgnoreCase("bus")) {
            return new Bus(id, model, maxSpeed, Integer.parseInt(data[4]), Integer.parseInt(data[5]), Double.parseDouble(data[6]));
        } else if (type.equalsIgnoreCase("airplane")) {
            return new Airplane(id, model, maxSpeed, Double.parseDouble(data[4]), Integer.parseInt(data[5]), Double.parseDouble(data[6]));
        } else if (type.equalsIgnoreCase("cargoship")) {
            return new CargoShip(id, model, maxSpeed, Boolean.parseBoolean(data[4]), Double.parseDouble(data[5]));
        } else {
            throw new InvalidOperationException("Unknown vehicle type in file: " + type);
        }
    }
}