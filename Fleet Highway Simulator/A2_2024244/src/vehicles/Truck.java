package vehicles;

import exceptions.*;
import interfaces.*;

public class Truck extends LandVehicle implements FuelConsumable, CargoCarrier, Maintainable {
    private double fuelLevel;
    private double cargoCapacity;
    private double currentCargo;
    private boolean needsWork;

    public Truck(String id, String model, double maxSpeed, int numWheels, double cargoCapacity) throws InvalidOperationException {
        super(id, model, maxSpeed, numWheels);
        this.fuelLevel = 0;
        this.currentCargo = 0;
        this.needsWork = false;
        this.cargoCapacity = cargoCapacity;
    }

    @Override
    public void move(double distance) throws InvalidOperationException {
        try {
            consumeFuel(distance);
            updateMileage(distance);
            System.out.println("Truck " + getId() + ": on route");
        } catch (InsufficientFuelException e) {
            throw new InvalidOperationException("Can't move Truck " + getId() + ", no fuel");
        }
    }

    @Override
    public double calculateFuelEfficiency() {
        double efficiency = 8.0;
        if (currentCargo > cargoCapacity * 0.5) {
            efficiency *= 0.9;
        }
        return efficiency;
    }

    @Override
    public void refuel(double amount) throws InvalidOperationException {
        if (amount <= 0) {
            throw new InvalidOperationException("add a positive amount of fuel.");
        }
        this.fuelLevel += amount;
    }

    @Override
    public double getFuelLevel() {
        return this.fuelLevel;
    }

    @Override
    public double consumeFuel(double distance) throws InsufficientFuelException {
        double fuelNeeded = distance / calculateFuelEfficiency();
        if (fuelLevel < fuelNeeded) {
            throw new InsufficientFuelException("no fuel");
        }
        fuelLevel -= fuelNeeded;
        return fuelNeeded;
    }

    @Override
    public void loadCargo(double weight) throws OverloadException {
        if (currentCargo + weight > cargoCapacity) {
            throw new OverloadException("Truck is overloaded!");
        }
        currentCargo += weight;
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException {
        if (weight > currentCargo) {
            throw new InvalidOperationException("Can't unload more ");
        }
        currentCargo -= weight;
    }

    @Override
    public double getCargoCapacity() {
        return cargoCapacity;
    }

    @Override
    public double getCurrentCargo() {
        return currentCargo;
    }

    @Override
    public void scheduleMaintenance() {
        this.needsWork = true;
    }

    @Override
    public boolean needsMaintenance() {
        return getCurrentMileage() > 10000 || needsWork;
    }

    @Override
    public void performMaintenance() {
        this.needsWork = false;
        this.updateMileage(-this.getCurrentMileage());
        System.out.println("Truck " + getId() + " serviced. Mileage reset.");
    }
}