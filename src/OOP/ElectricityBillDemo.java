
package Day7_LiveClass;

interface ElectricityPayment {
    boolean payBill(double amount);
}

class UpiBillPayment implements ElectricityPayment {
    private final String upiId;

    UpiBillPayment(String upiId) {
        this.upiId = upiId;
    }

    public boolean payBill(double amount) {
        System.out.println("Paid Rs " + amount + " via UPI: " + upiId);
        return true;
    }
}

class CardBillPayment implements ElectricityPayment {
    private final String cardNumber;

    CardBillPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public boolean payBill(double amount) {
        System.out.println("Paid Rs " + amount + " via Card ending with " + cardNumber);
        return true;
    }
}

class CashBillPayment implements ElectricityPayment {

    public boolean payBill(double amount) {
        System.out.println("Paid Rs " + amount + " via Cash");
        return true;
    }
}

class ElectricityBoard {
    void generateBill(double amount, ElectricityPayment method) {

        if (method.payBill(amount)) {
            System.out.println("Electricity Bill Paid Successfully!");
        } else {
            System.out.println("Payment Failed. Electricity Bill Not Paid!");
        }
    }
}

public class ElectricityBillDemo {
    public static void main(String[] args) {

        ElectricityBoard board = new ElectricityBoard();

        board.generateBill(2500.0, new UpiBillPayment("Tushar@gmail.com"));
        board.generateBill(1800.0, new CardBillPayment("4454"));
        board.generateBill(1200.0, new CashBillPayment());
    }
}
