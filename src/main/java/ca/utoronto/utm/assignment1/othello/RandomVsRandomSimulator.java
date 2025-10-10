package ca.utoronto.utm.assignment1.othello;

/**
 * A simulation of two PlayerRandom players against each other, that calculates and compares
 * the total amount of wins of one Random player against the other to see which
 * player wins more often.
 *
 * The main goal is to determine if the second player who starts the game has an
 * upper advantage for each game. The intuition is to simulate 10000 games in 10
 * separate batches of 1000 games. For each batch of 1000 games, we record which
 * player won that set of 1000 games.
 *
 * In randomVsRandomReport, we suspect that P2 has an upper advantage in our
 * simulation.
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
        // this helps keep track of how many total batches of 1000 games
        // did P2 end up winning
        int p2Ahead = 0;

        System.out.println("Running " + totalSimulations + " simulations of "
                + totalGames + " games");

        for (int i = 0; i < totalSimulations; i++) {
            int p1wins = 0;
            int p2wins = 0;

            // start with ith the batch of 1000 games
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

            // Record P2 winning the ith batch of 1000 games
            if (p2wins > p1wins) {
                p2Ahead += 1;
            }
            // output the total wins each player has, and how many more wins P2
            // has than P1 for ith batch of games
            System.out.println("Total P1 wins: " + totalP1Wins+ " | " +
                    "Total P2 wins: " + totalP2Wins + " " +
                    "| Win Difference: " + (p2wins - p1wins));
        }
        // output the end results of 10000 games
        int totalGamesPlayed = totalSimulations * totalGames;
        System.out.println("Total games: " + totalGamesPlayed);
        System.out.println("Total P1 wins: " + totalP1Wins);
        System.out.println("Total P2 wins: " + totalP2Wins);

        float p1WinPercentage = (float) totalP1Wins / totalGamesPlayed * 100;
        float p2WinPercentage = (float) totalP2Wins / totalGamesPlayed * 100;
        // we record how the percentage of how often P2 wins more than P1
        float advantage = (float) (totalP2Wins - totalP1Wins) /
                totalGamesPlayed * 100;

        System.out.println("P1 win percentage: " + p1WinPercentage + "%");
        System.out.println("P2 win percentage: " + p2WinPercentage + "%");
        System.out.println("Advantage: " + advantage);
        System.out.println("P2 was ahead in " + p2Ahead + " out of "
                + totalSimulations + " simulations");

        if (advantage > 0) {
            System.out.println("Since P2 won about " + advantage + "% more often than P1," +
                    " it is safe to say that we can reject H0.");
        }
    }
}
