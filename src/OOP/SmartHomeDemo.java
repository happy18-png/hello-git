
package Day7_LiveClass;

interface Lighting {
    void turnOnLight(String room);
}

interface Cooling {
    void turnOnAC(int temperature);
}

interface EnergyMonitor {
    void checkEnergy();
}

class SmartHome implements Lighting, Cooling, EnergyMonitor {

    @Override
    public void turnOnLight(String room) {
        System.out.println("Light turned ON in " + room);
    }

    @Override
    public void turnOnAC(int temperature) {
        System.out.println("AC turned ON at " + temperature + " degree");
    }

    @Override
    public void checkEnergy() {
        System.out.println("Total energy consumption: 5 kWh");
    }
}

public class SmartHomeDemo {
    public static void main(String[] args) {

        SmartHome sm = new SmartHome();

        Lighting light = sm;
        light.turnOnLight("Bedroom");

        Cooling ac = sm;
        ac.turnOnAC(24);

        EnergyMonitor energy = sm;
        energy.checkEnergy();
    }
}
