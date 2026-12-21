
class Locker {

    private int money = 50000;

    public void deposit(int amount) {
        if (amount > 0) {
            money += amount;
        }
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= money) {
            money -= amount;
        }
    }

    public int checkBalance() {
        return money;
    }
}

class LockerApp {

    public static void main(String[] args) {

        Locker l = new Locker();

        System.out.println("Balance before deposit " + l.checkBalance());

        l.deposit(5000);

        System.out.println("Balance After deposit " + l.checkBalance());

        l.withdraw(500);

        System.out.println("Final balance " + l.checkBalance());
    }
}
