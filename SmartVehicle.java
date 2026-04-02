interface ElectricSystem {
    void showStatus();
}

interface GPSSystem {
    void showStatus();
}

abstract class Vehicle {
    abstract void start();
}

class SmartVehicle extends Vehicle implements ElectricSystem, GPSSystem {

    class Engine {
        void run() {
            System.out.println("Engine running internally");
        }
    }

    @Override
    public void start() {
        System.out.println("Vehicle started with push button");
    }

    @Override
    public void showStatus() {
        System.out.println("Combined Electric + GPS Status");
    }
}
