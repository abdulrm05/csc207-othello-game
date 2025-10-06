package ca.utoronto.utm.assignment1.othello;

/**
 * A simulation of two PlayerRandom players against each other, that calculates
 * and compares the total amount of wins of one player against the other to see
 * which player wins more often.
 *
 * The main goal is to determine if the first player who starts the game has an
 * upper advantage for each game.
 */
public class RandomVsRandomSimulator {
    /**
     * Run main method to simulate two players playing against each other,
     * accumulate their wins.
     */
    public static void main(String[] args) {
        int totalSimulations = 10;
        int totalGames = 1000;
        int totalP1Wins = 0;
        int totalP2Wins = 0;
        int p1Ahead = 0;

        System.out.println("Running " + totalSimulations + " simulations of "
                + totalGames + " games");

        for (int i = 0; i < totalSimulations; i++) {
            int p1wins = 0;
            int p2wins = 0;

            for (int j = 0; j < totalGames; j++) {
                Othello game = new Othello();
                PlayerRandom p1 = new PlayerRandom(game, OthelloBoard.P1);
                PlayerRandom p2 = new PlayerRandom(game, OthelloBoard.P2);

                while (!game.isGameOver()) {
                    char player = game.getWhosTurn();
                    Move playerMove = null;
                    if (player == OthelloBoard.P1) {
                        playerMove = p1.getMove();
                    }
                    else if (player == OthelloBoard.P2) {
                        playerMove = p2.getMove();
                    }
                    if (playerMove != null) {
                        game.move(playerMove.getRow(), playerMove.getCol());
                    }
                }
                if (game.getWinner() == OthelloBoard.P1) {
                    p1wins += 1;
                }
                else if (game.getWinner() == OthelloBoard.P2) {
                    p2wins += 1;
                }
            }

            totalP1Wins += p1wins;
            totalP2Wins += p2wins;

            if (p1wins > p2wins) {
                p1Ahead += 1;
            }
            System.out.println("Total P1 wins: " + totalP1Wins+ " | " +
                    "Total P2 wins: " + totalP2Wins + " " +
                    "| Win Difference: " + (p1wins - p2wins));
        }

        int totalGamesPlayed = totalSimulations * totalGames;
        System.out.println("Total games: " + totalGamesPlayed);
        System.out.println("Total P1 wins: " + totalP1Wins);
        System.out.println("Total P2 wins: " + totalP2Wins);

        float p1WinPercentage = (float) totalP1Wins / totalGamesPlayed * 100;
        float p2WinPercentage = (float) totalP2Wins / totalGamesPlayed * 100;
        float advantage = (float) (totalP1Wins - totalP2Wins) /
                totalGamesPlayed * 100;

        System.out.println("P1 win percentage: " + p1WinPercentage + "%");
        System.out.println("P2 win percentage: " + p2WinPercentage + "%");
        System.out.println("Advantage: " + advantage);
        System.out.println("P1 was ahead in " + p1Ahead + " out of "
                + totalSimulations + " simulations");

        if (p1Ahead >= 8) {
            System.out.println("Since P1 won in 8 or more simulations of " +
                    "Othello, it is safe to say that we can reject H0.");
        }
    }
}
