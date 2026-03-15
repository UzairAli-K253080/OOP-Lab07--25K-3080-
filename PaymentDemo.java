package Lab07;

class Payment {
    public void processPayment() {
        System.out.println("Processing payment...");
    }
}
class CreditCard extends Payment {
    @Override
    public void processPayment() {
        System.out.println("CreditCard: Charging card ending in **** 4242. Payment approved.");
    }
}
class DebitCard extends Payment {
    @Override
    public void processPayment() {
        System.out.println("DebitCard: Debiting bank account directly. Transaction complete.");
    }
}
class PayPal extends Payment {
    @Override
    public void processPayment() {
        System.out.println("PayPal: Redirecting to PayPal gateway. Payment successful.");
    }
}
public class PaymentDemo {
    public static void main(String[] args) {
        Payment p1 = new CreditCard();
        Payment p2 = new DebitCard();
        Payment p3 = new PayPal();

        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}

