
class FootballPlayer {
    String name;
    int goals;
    boolean available;

    FootballPlayer(String name, int goals, boolean available) {
        this.name = name;
        this.goals = goals;
        this.available = available;
    }

    FootballPlayer(String name) {
        this(name, 0, true);
    }

    void play() {
        if (available) {
            System.out.println(name + " is ready to play.");
        } else {
            System.out.println(name + " is not ready.");
        }
    }
}
