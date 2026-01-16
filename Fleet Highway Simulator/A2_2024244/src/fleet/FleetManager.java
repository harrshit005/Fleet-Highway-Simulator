package fleet;

import exceptions.InvalidOperationException;
import interfaces.FuelConsumable;
import interfaces.Maintainable;
import vehicles.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import java.util.HashSet;
import java.util.Set;

public class FleetManager {


    private List<Vehicle> fleet = new ArrayList<>();
    private Set<String> distinctModels = new HashSet<>();

    public void addVehicle(Vehicle v) throws InvalidOperationException {
        for (int i = 0; i < fleet.size(); i++) {
            Vehicle vehicle = fleet.get(i);
            if (vehicle.getId().equalsIgnoreCase(v.getId())) {
                throw new InvalidOperationException("ID " + v.getId() + " already exists.");
            }
        }
        fleet.add(v);
        distinctModels.add(v.getModel());
        System.out.println("added : " + v.getId());
    }

    public void startAllJourneys(double distance) {
        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            try {
                v.move(distance);
            } catch (InvalidOperationException e) {
                System.err.println("Error " + v.getId() + ": " + e.getMessage());
            }
        }
    }

    public void removeVehicle(String id) throws InvalidOperationException {
        Vehicle vehicleToRemove = null;
        int indexToRemove = -1;
        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            if (v.getId().equalsIgnoreCase(id)) {
                vehicleToRemove = v;
                indexToRemove = i;
                break;
            }
        }

        if (vehicleToRemove != null) {
            fleet.remove(indexToRemove);
            rebuildModelSet();

            System.out.println("removed of id no. :" + id);
        } else {
            throw new InvalidOperationException("ID " + id + " not found.");
        }
    }

    private void swapVehicles(List<Vehicle> list, int index1, int index2) {
        Vehicle temp = list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }

    public List<Vehicle> getVehiclesNeedingMaintenance() {
        List<Vehicle> needsWork = new ArrayList<>();
        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            if (v instanceof Maintainable) {
                Maintainable m = (Maintainable) v;
                if (m.needsMaintenance()) {
                    needsWork.add(v);
                }
            }
        }
        return needsWork;
    }

    public List<Vehicle> searchByType(Class<?> type) {
        List<Vehicle> foundVehicles = new ArrayList<>();
        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            if (type.isInstance(v)) {
                foundVehicles.add(v);
            }
        }
        return foundVehicles;
    }

    public void maintainAll() {
        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            if (v instanceof Maintainable) {
                Maintainable m = (Maintainable) v;
                if (m.needsMaintenance()) {
                    m.performMaintenance();
                }
            }
        }
    }

    public void sortFleetByEfficiency() {
        Collections.sort(fleet);
    }

    public String generateReport() {
        if (fleet.isEmpty()) {
            return "Fleet is empty.";
        }

        String report = "\n Full Fleet Report \n";
        report += "Total Vehicles: " + fleet.size() + "\n\n";

        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            report += "ID: " + v.getId()
                    + ", Type: " + v.getClass().getSimpleName()
                    + ", Model: " + v.getModel()
                    + ", Max Speed: " + v.getMaxSpeed() + " km/h"
                    + ", Mileage: " + v.getCurrentMileage() + " km\n";
        }

        report += " End\n";
        return report;
    }

    private void rebuildModelSet() {
        distinctModels.clear();
        for (int i = 0; i < fleet.size(); i++) {
            distinctModels.add(fleet.get(i).getModel());
        }
    }


    public void sortFleetByModel() {
        Collections.sort(fleet, VehicleSorters.byModelName);
    }

    public void sortFleetByMaxSpeed() {
        Collections.sort(fleet, VehicleSorters.byMaxSpeed);
    }


    public Vehicle getFastestVehicle() {
        if (fleet.isEmpty()) {
            return null;
        }
        Vehicle fastestVehicle = fleet.get(0);

        for (int i = 1; i < fleet.size(); i++) {
            Vehicle currentVehicle = fleet.get(i);
            if (currentVehicle.getMaxSpeed() > fastestVehicle.getMaxSpeed()) {
                fastestVehicle = currentVehicle;
            }
        }
        return fastestVehicle;
    }

    public Vehicle getSlowestVehicle() {
        if (fleet.isEmpty()) {
            return null;
        }
        Vehicle slowestVehicle = fleet.get(0);
        for (int i = 1; i < fleet.size(); i++) {
            Vehicle currentVehicle = fleet.get(i);
            if (currentVehicle.getMaxSpeed() < slowestVehicle.getMaxSpeed()) {
                slowestVehicle = currentVehicle;
            }
        }
        return slowestVehicle;
    }

    public String generateSummaryReport() {
        if (fleet.isEmpty()) {
            return "Fleet is empty. No summary to generate.";
        }

        Vehicle fastest = getFastestVehicle();
        Vehicle slowest = getSlowestVehicle();

        String summary = "\n Fleet Summary \n";
        summary += "Total Number of Vehicles: " + fleet.size() + "\n";
        summary += "Number of Distinct Models: " + distinctModels.size() + "\n\n";

        summary += "Fastest Vehicle: ";
        if (fastest != null) {
            summary += fastest.getId() + " (" + fastest.getModel() + ") at " + fastest.getMaxSpeed() + " km/h\n";
        } else {
            summary += "null\n";
        }

        summary += "Slowest Vehicle: ";
        if (slowest != null) {
            summary += slowest.getId() + " (" + slowest.getModel() + ") at " + slowest.getMaxSpeed() + " km/h\n";
        } else {
            summary += "null\n";
        }
        summary += "\n";

        return summary;
    }

    public List<Vehicle> getFleet() {
        return new ArrayList<>(this.fleet);
    }

    public void setFleet(List<Vehicle> newFleet) {
        this.fleet = new ArrayList<>(newFleet);
        rebuildModelSet();
    }
}
