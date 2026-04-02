interface FraudChecker {
    void check();
}

interface Auditor {
    void report();
}

class Bank {
    public static void main(String[] args) {

        FraudChecker fc = new FraudChecker() {
            public void check() {
                System.out.println("Fraud check completed");
            }
        };

        Auditor auditor = new Auditor() {
            public void report() {
                System.out.println("Audit report generated");
            }
        };

        fc.check();
        auditor.report();
    }
}