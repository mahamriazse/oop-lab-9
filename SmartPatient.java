interface Insurance {
    void showStatus();
}

interface Emergency {
    void showStatus();
}

abstract class Patient {
    abstract void getTreatment();
}

class SmartPatient extends Patient implements Insurance, Emergency {

    class MedicalHistory {
        void showHistory() {
            System.out.println("Medical history displayed");
        }
    }

    public void getTreatment() {
        System.out.println("Patient receiving treatment");
    }

    public void showStatus() {
        System.out.println("Insurance + Emergency status");
    }
}