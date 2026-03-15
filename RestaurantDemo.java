package Lab07;

class Restaurant {
    String name;

    Restaurant(String name) { this.name = name; }

    public double calculateDeliveryFee(double distance) {
        return 0;
    }
}
class FastFoodRestaurant extends Restaurant {
    FastFoodRestaurant(String name) { super(name); }

    @Override
    public double calculateDeliveryFee(double distance) {
        return 20 + (distance * 5);        // flat Rs.20 + Rs.5/km
    }
}
class FineDiningRestaurant extends Restaurant {
    FineDiningRestaurant(String name) { super(name); }

    @Override
    public double calculateDeliveryFee(double distance) {
        return distance < 5 ? 0 : (distance - 5) * 15;  // free under 5km, Rs.15/km after
    }
}
class CafeRestaurant extends Restaurant {
    CafeRestaurant(String name) { super(name); }

    @Override
    public double calculateDeliveryFee(double distance) {
        return distance * 8;               // simple Rs.8/km
    }
}
public class RestaurantDemo {
    public static void main(String[] args) {
        Restaurant[] restaurants = {
                new FastFoodRestaurant("KFC"),
                new FineDiningRestaurant("La Maison"),
                new CafeRestaurant("Brew & Bites")
        };

        double distance = 8.0;
        System.out.println("Delivery fees for " + distance + " km:\n");

        for (Restaurant r : restaurants) {
            System.out.printf("%-20s → Rs. %.2f%n",
                    r.name, r.calculateDeliveryFee(distance));
        }
    }
}