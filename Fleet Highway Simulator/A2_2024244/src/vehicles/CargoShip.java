package vehicles;

import exceptions.*;
import interfaces.*;

public class CargoShip extends WaterVehicle implements FuelConsumable, CargoCarrier, Maintainable {
    private double fuelLevel;
    private double cargoCapacity;
    private double currentCargo;
    private boolean needsWork;

    public CargoShip(String id, String model, double maxSpeed, boolean hasSail, double cargoCapacity) throws InvalidOperationException {
        super(id, model, maxSpeed, hasSail);
        this.fuelLevel = 0;
        this.currentCargo = 0;
        this.needsWork = false;
        this.cargoCapacity = cargoCapacity;
    }

    @Override
    public void move(double distance) throws InvalidOperationException {
        try {
            if (hasSail() == false) {
                consumeFuel(distance);
            }
            updateMileage(distance);
            System.out.println("Ship " + getId() + ": in waves");
        } catch (InsufficientFuelException e) {
            throw new InvalidOperationException("Can't sail " + getId() + ", no fuel.");
        }
    }

    @Override
    public double calculateFuelEfficiency() {
        if (hasSail()) {
            return 0;
        } else {
            return 4.0;
        }
    }

    @Override
    public void refuel(double amount) throws InvalidOperationException {
        if (hasSail()) {
            throw new InvalidOperationException("Sailboats don't use fuel!");
        }
        if (amount <= 0) {
            throw new InvalidOperationException(" add a positive amount of fuel.");
        }
        this.fuelLevel += amount;
    }

    @Override
    public double getFuelLevel() {
        return this.fuelLevel;
    }

    @Override
    public double consumeFuel(double distance) throws InsufficientFuelException {
        if (hasSail()) {
            return 0;
        }
        double fuelNeeded = distance / calculateFuelEfficiency();
        if (fuelLevel < fuelNeeded) {
            throw new InsufficientFuelException("Ship needs fuel!");
        }
        fuelLevel -= fuelNeeded;
        return fuelNeeded;
    }

    @Override
    public void loadCargo(double weight) throws OverloadException {
        if (currentCargo + weight > cargoCapacity) {
            throw new OverloadException("Ship is overloaded!");
        }
        currentCargo += weight;
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException {
        if (weight > currentCargo) {
            throw new InvalidOperationException("Can't unload more");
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
    }
}