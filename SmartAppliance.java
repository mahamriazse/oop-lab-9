interface VoiceControl {
    void executeCommand();
}

interface RemoteControl {
    void executeCommand();
}

abstract class Appliance {
    abstract void turnOn();
}

class SmartAppliance extends Appliance implements VoiceControl, RemoteControl {

    class Settings {
        void showSettings() {
            System.out.println("Device settings");
        }
    }

    public void turnOn() {
        System.out.println("Appliance turned ON");
    }

    public void executeCommand() {
        System.out.println("Command executed (Voice + Remote)");
    }
}