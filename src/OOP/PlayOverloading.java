
package OOP;

class Player {

    void play(String game) {
        System.out.println("Playing " + game);
    }

    void play(String game, int hours) {
        System.out.println("Playing " + game + " for " + hours + " hours");
    }

    void play(int players) {
        System.out.println("Playing with " + players + " players");
    }
}

public class PlayOverloading {

    public static void main(String args[]) {

        Player p = new Player();

        p.play("Football");
        p.play("Cricket", 2);
        p.play(11);
    }
}
