package Lab07;

class Transport {
    double distance;

    Transport(double distance) {
        this.distance = distance;
    }
    public double fare() {
        return 0;
    }
}
class Bus extends Transport {
    Bus(double distance) { super(distance); }

    @Override
    public double fare() {
        return distance * 5;           // Rs. 5 per km
    }
}
class Train extends Transport {
    Train(double distance) { super(distance); }

    @Override
    public double fare() {
        return distance * 3;           // Rs. 3 per km (cheaper)
    }
}
class Taxi extends Transport {
    Taxi(double distance) { super(distance); }

    @Override
    public double fare() {
        return 50 + (distance * 15);   // Rs. 50 base + Rs. 15 per km
    }
}
public class TransportDemo {
    public static void main(String[] args) {
        Transport[] rides = {
                new Bus(20),
                new Train(20),
                new Taxi(20)
        };

        for (Transport t : rides) {
            System.out.printf("%-6s → Fare for 20 km: Rs. %.2f%n",
                    t.getClass().getSimpleName(), t.fare());
        }
    }
}