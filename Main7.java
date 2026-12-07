abstract class Insurance {
    private String policyHolder;
    private double insuredAmount;

    Insurance(String name, double amount) {
        policyHolder = name;
        insuredAmount = amount;
    }

    String getPolicyHolder() {
        return policyHolder;
    }

    double getInsuredAmount() {
        return insuredAmount;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("Policy Holder: " + policyHolder);
        System.out.println("Insured Amount: " + insuredAmount);
        System.out.println("Premium: " + calculatePremium());
    }
}

class CarInsurance extends Insurance {

    CarInsurance(String name, double amount) {
        super(name, amount);
    }

    @Override
    double calculatePremium() {
        return getInsuredAmount() * 0.05;
    }
}

class BikeInsurance extends Insurance {

    BikeInsurance(String name, double amount) {
        super(name, amount);
    }

    @Override
    double calculatePremium() {
        return getInsuredAmount() * 0.03;
    }
}

class HealthInsurance extends Insurance {

    HealthInsurance(String name, double amount) {
        super(name, amount);
    }

    @Override
    double calculatePremium() {
        return getInsuredAmount() * 0.08;
    }
}

public class Main7{
    public static void main(String[] args) {

        Insurance i1 = new CarInsurance("Priya", 500000);
        Insurance i2 = new BikeInsurance("Rahul", 100000);
        Insurance i3 = new HealthInsurance("Arun", 300000);

        System.out.println("Car Insurance:");
        i1.displayReport();

        System.out.println("\nBike Insurance:");
        i2.displayReport();

        System.out.println("\nHealth Insurance:");
        i3.displayReport();
    }
}
