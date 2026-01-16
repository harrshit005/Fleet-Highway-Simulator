package vehicles;

import exceptions.*;
import interfaces.*;

public class Car extends LandVehicle implements FuelConsumable, PassengerCarrier, Maintainable {
    private double fuelLevel;
    private int passengerCapacity;
    private int riders;
    private boolean needsWork;

    public Car(String id, String model, double maxSpeed, int numWheels, int passengerCapacity) throws InvalidOperationException {
        super(id, model, maxSpeed, numWheels);
        this.fuelLevel = 0;
        this.riders = 0;
        this.needsWork = false;
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public void move(double distance) throws InvalidOperationException {
        try {
            consumeFuel(distance);
            updateMileage(distance);
            System.out.println("Car " + getId() + ": on the roads");
        } catch (InsufficientFuelException e) {
            throw new InvalidOperationException("Can't move Car " + getId() + ", no fuel.");
        }
    }

    @Override
    public double calculateFuelEfficiency() {
        return 15.0;
    }

    @Override
    public void refuel(double amount) throws InvalidOperationException {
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
        double fuelNeeded = distance / calculateFuelEfficiency();
        if (fuelLevel < fuelNeeded) {
            throw new InsufficientFuelException("no fuel");
        }
        fuelLevel -= fuelNeeded;
        return fuelNeeded;
    }

    @Override
    public void boardPassengers(int count) throws OverloadException {
        if (riders + count > passengerCapacity) {
            throw new OverloadException("No more room in the car!");
        }
        riders += count;
    }

    @Override
    public void disembarkPassengers(int count) throws InvalidOperationException {
        if (count > riders) {
            throw new InvalidOperationException("more people are in the car.");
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
        System.out.println("Car " + getId() + " serviced. Mileage reset.");
    }
}