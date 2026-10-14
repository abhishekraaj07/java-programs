// 11. Encapsulation - Data hiding using private variables & getters/setters
public class P11_Encapsulation {
    public static void main(String[] args) {
        Account acc = new Account();
        acc.deposit(5000);
        System.out.println("Current Account Balance: Rs." + acc.getBalance());
    }
}

class Account {
    private double balance; // Data hidden from direct access

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
