interface OnlinePayment {
    void pay();
}

interface CashPayment {
    void pay();
}

abstract class Order {
    abstract void process();
}

class SmartOrder extends Order implements OnlinePayment, CashPayment {

    class Invoice {
        void generate() {
            System.out.println("Invoice generated");
        }
    }

    public void process() {
        System.out.println("Order processed");
    }

    public void pay() {
        System.out.println("Payment handled (Online + Cash)");
    }
}
