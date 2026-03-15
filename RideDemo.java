package Lab07;

class Ride {
    double ratePerKm;

    Ride(double ratePerKm) { this.ratePerKm = ratePerKm; }

    public double calculateFare(double distance) {
        return ratePerKm * distance;
    }
}
class BikeRide extends Ride {
    BikeRide() { super(10); }              // Rs. 10/km

    @Override
    public double calculateFare(double distance) {
        return ratePerKm * distance;
    }
}
class CarRide extends Ride {
    CarRide() { super(25); }              // Rs. 25/km

    @Override
    public double calculateFare(double distance) {
        return 50 + (ratePerKm * distance);  // Rs. 50 booking fee
    }
}
class LuxuryRide extends Ride {
    LuxuryRide() { super(60); }           // Rs. 60/km

    @Override
    public double calculateFare(double distance) {
        return 200 + (ratePerKm * distance);  // Rs. 200 premium fee
    }
}
public class RideDemo {
    public static void main(String[] args) {
        double distance = 12.0;

        Ride[] options = { new BikeRide(), new CarRide(), new LuxuryRide() };

        System.out.println("Fares for " + distance + " km:\n");
        for (Ride r : options) {
            System.out.printf("%-12s → Rs. %.2f%n",
                    r.getClass().getSimpleName(), r.calculateFare(distance));
        }
    }
}