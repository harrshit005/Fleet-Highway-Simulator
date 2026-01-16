package vehicles;

import exceptions.*;
import interfaces.*;

public class Airplane extends AirVehicle implements FuelConsumable, PassengerCarrier, CargoCarrier, Maintainable {
    private double fuelLevel;
    private int passengerCapacity;
    private int riders;
    private double cargoCapacity;
    private double currentCargo;
    private boolean needsWork;

    public Airplane(String id, String model, double maxSpeed, double maxAltitude, int passengerCapacity, double cargoCapacity) throws InvalidOperationException {
        super(id, model, maxSpeed, maxAltitude);
        this.fuelLevel = 0;
        this.riders = 0;
        this.currentCargo = 0;
        this.needsWork = false;
        this.passengerCapacity = passengerCapacity;
        this.cargoCapacity = cargoCapacity;
    }

    @Override
    public void move(double distance) throws InvalidOperationException {
        try {
            consumeFuel(distance);
            updateMileage(distance);
            System.out.println("Airplane " + getId() + ": flying");
        } catch (InsufficientFuelException e) {
            throw new InvalidOperationException("Can't fly " + getId() + ", no fuel");
        }
    }

    @Override
    public double calculateFuelEfficiency() {
        return 5.0;
    }

    @Override
    public void refuel(double amount) throws InvalidOperationException {
        if (amount <= 0) {
            throw new InvalidOperationException("Fuel must be positive.");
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
            throw new InsufficientFuelException("Plane needs fuel!");
        }
        fuelLevel -= fuelNeeded;
        return fuelNeeded;
    }

    @Override
    public void boardPassengers(int count) throws OverloadException {
        if (riders + count > passengerCapacity) {
            throw new OverloadException("Plane is full!");
        }
        riders += count;
    }

    @Override
    public void disembarkPassengers(int count) throws InvalidOperationException {
        if (count > riders) {
            throw new InvalidOperationException("Not that many people on the plane.");
        }
        riders -= count;
    }

    @Override
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public int getCurrentPassengers() {
        return riders;
    }

    @Override
    public void loadCargo(double weight) throws OverloadException {
        if (currentCargo + weight > cargoCapacity) {
            throw new OverloadException("Too much cargo.");
        }
        currentCargo += weight;
    }


    @Override
    public void unloadCargo(double weight) throws InvalidOperationException {
        if (weight > currentCargo) {
            throw new InvalidOperationException("Not that much cargo to unload.");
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
        System.out.println("Airplane " + getId() + " serviced. Mileage reset.");
    }
}