package fleet;

import vehicles.Vehicle;
import java.util.Comparator;

public class VehicleSorters {

    private static class SortByModelName implements Comparator<Vehicle> {
        @Override
        public int compare(Vehicle v1, Vehicle v2) {
            return v1.getModel().compareTo(v2.getModel());
        }
    }

    private static class SortByMaxSpeed implements Comparator<Vehicle> {
        @Override
        public int compare(Vehicle v1, Vehicle v2) {
            return Double.compare(v2.getMaxSpeed(), v1.getMaxSpeed());
        }
    }

    public static Comparator<Vehicle>byModelName = new SortByModelName();

    public static Comparator<Vehicle>byMaxSpeed = new SortByMaxSpeed();

}
