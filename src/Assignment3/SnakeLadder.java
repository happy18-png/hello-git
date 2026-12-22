
package Assignment3;

import java.util.Random;

public class SnakeLadder {

    static final int WINNING_POSITION = 100;

    static final int NO_PLAY = 0;
    static final int LADDER = 1;
    static final int SNAKE = 2;

    static Random random = new Random();

    // UC2: Roll the dice
    public static int rollDice() {
        return random.nextInt(6) + 1;
    }

    // UC3: Generate player option
    public static int getPlayerOption() {
        return random.nextInt(3);
    }

    // UC1 to UC7: Play the game
    public static void playGame() {

        int player1Position = 0;
        int player2Position = 0;

        int diceRollCount = 0;
        int currentPlayer = 1;

        System.out.println("Welcome to Snake and Ladder Game!");
        System.out.println("Starting Position: 0");
        System.out.println("Winning Position: 100\n");

        while (player1Position != WINNING_POSITION &&
                player2Position != WINNING_POSITION) {

            int dice = rollDice();
            int option = getPlayerOption();

            diceRollCount++;

            int currentPosition;

            if (currentPlayer == 1) {
                currentPosition = player1Position;
            } else {
                currentPosition = player2Position;
            }

            System.out.println("\nPlayer " + currentPlayer + " Turn");
            System.out.println("Dice Number: " + dice);

            switch (option) {

                case NO_PLAY:
                    System.out.println("No Play! Position remains unchanged.");
                    break;

                case LADDER:
                    if (currentPosition + dice <= WINNING_POSITION) {
                        currentPosition += dice;
                        System.out.println("Ladder! Player moves ahead.");
                    } else {
                        System.out.println("Ladder but exceeds 100. No movement.");
                    }
                    break;

                case SNAKE:
                    currentPosition -= dice;

                    if (currentPosition < 0) {
                        currentPosition = 0;
                    }

                    System.out.println("Snake! Player moves backward.");
                    break;
            }

            // Update the current player's position
            if (currentPlayer == 1) {
                player1Position = currentPosition;
            } else {
                player2Position = currentPosition;
            }

            System.out.println("Player 1 Position: " + player1Position);
            System.out.println("Player 2 Position: " + player2Position);
            System.out.println("Total Dice Rolls: " + diceRollCount);

            // UC7: Ladder gives another turn
            if (option != LADDER || currentPosition == WINNING_POSITION) {

                if (player1Position == WINNING_POSITION ||
                        player2Position == WINNING_POSITION) {
                    break;
                }

                currentPlayer = (currentPlayer == 1) ? 2 : 1;
            }
        }

        System.out.println("\n----- GAME OVER -----");

        if (player1Position == WINNING_POSITION) {
            System.out.println("Player 1 Wins!");
        } else {
            System.out.println("Player 2 Wins!");
        }

        System.out.println("Total Dice Rolls: " + diceRollCount);
    }

    public static void main(String[] args) {
        playGame();
    }
}
