
package Day7_LiveClass;

interface Phone {
    void call(String number);
}

interface Camera {
    void takePicture();
}

interface MusicPlayer {
    void playMusic(String song);
}

class Smartphone implements Phone, Camera, MusicPlayer {

    @Override
    public void takePicture() {
        System.out.println("Taking picture...");
    }

    @Override
    public void playMusic(String song) {
        System.out.println("Playing " + song);
    }

    @Override
    public void call(String number) {
        System.out.println("Calling " + number);
    }
}

public class SmartPhoneDemo {
    void main() {

        Smartphone sm = new Smartphone();

        Camera cam = sm;
        cam.takePicture();

        sm.call("99");
        sm.playMusic("blue eyes");
    }
}
