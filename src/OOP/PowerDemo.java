
package OOP;

abstract class Power {
    private final String name;

    Power(String name) {
        this.name = name;
    }

    abstract double calculatePower(double voltage, double current);

    String describe(double voltage, double current) {
        return name + " Power: " +
                String.format("%.2f", calculatePower(voltage, current)) + " W";
    }
}

class DCLoad extends Power {

    DCLoad() {
        super("DC Load");
    }

    @Override
    double calculatePower(double voltage, double current) {
        return voltage * current;
    }
}

class ACLoad extends Power {

    ACLoad() {
        super("AC Load");
    }

    @Override
    double calculatePower(double voltage, double current) {
        return voltage * current * 0.8;
    }
}

public class PowerDemo {
    public static void main(String[] args) {

        DCLoad dc = new DCLoad();
        ACLoad ac = new ACLoad();

        System.out.println(dc.describe(230, 5));
        System.out.println(ac.describe(230, 5));
    }
}
