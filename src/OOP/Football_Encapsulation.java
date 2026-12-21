
class Athlete {

    private int stamina = 100;

    public void run(int minutes) {
        stamina -= minutes * 2;

        if (stamina < 0) {
            stamina = 0;
        }
    }

    public void rest(int minutes) {
        stamina += minutes * 3;

        if (stamina > 100) {
            stamina = 100;
        }
    }

    public int checkStamina() {
        return stamina;
    }
}
