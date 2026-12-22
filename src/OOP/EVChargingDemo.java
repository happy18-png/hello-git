
class ChargingStation {
    String vehicle;

    ChargingStation(String vehicle) {
        this.vehicle = vehicle;
    }

    void charge(String mode) {
        System.out.println("Charging vehicle: " + vehicle);
    }
}

class ACCharging extends ChargingStation {

    ACCharging(String vehicle) {
        super(vehicle);
    }

    @Override
    void charge(String mode) {
        System.out.println("AC Charging for: " + vehicle + " Mode: " + mode);
    }
}

class DCCharging extends ChargingStation {

    DCCharging(String vehicle) {
        super(vehicle);
    }

    @Override
    void charge(String mode) {
        System.out.println("DC Fast Charging for: " + vehicle + " Mode: " + mode);
    }
}

class WirelessCharging extends ChargingStation {

    WirelessCharging(String vehicle) {
        super(vehicle);
    }

    @Override
    void charge(String mode) {
        System.out.println("Wireless Charging for: " + vehicle + " Mode: " + mode);
    }
}

public class EVChargingDemo {
    public static void main(String[] args) {

        ACCharging ac = new ACCharging("Tata Nexon EV");
        DCCharging dc = new DCCharging("MG ZS EV");
        WirelessCharging wireless = new WirelessCharging("Hyundai IONIQ 5");

        ac.charge("Normal");
        dc.charge("Fast");
        wireless.charge("Inductive");
    }
}
