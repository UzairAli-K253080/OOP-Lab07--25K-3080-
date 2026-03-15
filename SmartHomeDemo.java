package Lab07;

class SmartDevice {
    String deviceName;

    SmartDevice(String deviceName) { this.deviceName = deviceName; }

    public void turnOn() {
        System.out.println(deviceName + ": Device turning on...");
    }
}
class SmartLight extends SmartDevice {
    SmartLight(String deviceName) { super(deviceName); }

    @Override
    public void turnOn() {
        System.out.println(deviceName + ": Light ON — brightness set to 80%.");
    }
}
class SmartFan extends SmartDevice {
    SmartFan(String deviceName) { super(deviceName); }

    @Override
    public void turnOn() {
        System.out.println(deviceName + ": Fan ON — speed set to medium.");
    }
}
class SmartAC extends SmartDevice {
    SmartAC(String deviceName) { super(deviceName); }

    @Override
    public void turnOn() {
        System.out.println(deviceName + ": AC ON — temperature set to 22°C.");
    }
}
public class SmartHomeDemo {
    public static void main(String[] args) {

        // Array of parent references — each holds a different child object
        SmartDevice[] devices = {
                new SmartLight("Living Room Light"),
                new SmartFan("Bedroom Fan"),
                new SmartAC("Master AC"),
                new SmartLight("Kitchen Light")
        };

        System.out.println("=== Smart Home Startup Sequence ===");
        for (SmartDevice d : devices) {
            d.turnOn();    // correct turnOn() resolved at runtime
        }
    }
}