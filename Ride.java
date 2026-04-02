interface GPS {
    void trackLocation();
}

interface Payment {
    void makePayment();
}

class Ride implements GPS, Payment {

    static class Rules {
        static void showRules() {
            System.out.println("Follow company rules");
        }
    }

    public void trackLocation() {
        System.out.println("Tracking via GPS");
    }

    public void makePayment() {
        System.out.println("Payment processed");
    }
}
