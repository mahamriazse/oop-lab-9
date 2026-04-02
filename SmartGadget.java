interface IoTDevice {

    default void update() {
        System.out.println("Device updated");
    }

    static void info() {
        System.out.println("IoT Device Info");
    }
}

class SmartGadget implements IoTDevice {
    public static void main(String[] args) {
        SmartGadget g = new SmartGadget();
        g.update();           // default method
        IoTDevice.info();     // static method
    }
}