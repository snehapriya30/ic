class ATM {
    private int accountNumber;
    private int pin;
    private double balance;

    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPin(int enteredPin) {
        return pin == enteredPin;
    }

    void withdraw(int enteredPin, double amount) {
        if (!verifyPin(enteredPin)) {
            System.out.println("Invalid PIN");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }
    }

    void checkBalance(int enteredPin) {
        if (verifyPin(enteredPin)) {
            System.out.println("Available Balance: " + balance);
        } else {
            System.out.println("Invalid PIN");
        }
    }
}

public class Maain {
    public static void main(String[] args) {
        ATM atm = new ATM(101, 1234, 20000);

        atm.withdraw(1234, 5000);
        atm.checkBalance(1234);

        atm.withdraw(1111, 2000);
        atm.checkBalance(1111);
    }
}
