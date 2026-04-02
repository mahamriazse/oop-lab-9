interface WiFi {
    default void connect() {
        System.out.println("Connected via WiFi");
    }
}

interface Bluetooth {
    default void connect() {
        System.out.println("Connected via Bluetooth");
    }
}

 public class FAST {

    class Department {
        String name;
        Department(String name) {
            this.name = name;
        }
        void showDept() {
            System.out.println("Department: " + name);
        }
    }
}

class SmartDevice implements WiFi, Bluetooth {

    @Override
    public void connect() {
        WiFi.super.connect(); // conflict resolve
        Bluetooth.super.connect();
    }
}