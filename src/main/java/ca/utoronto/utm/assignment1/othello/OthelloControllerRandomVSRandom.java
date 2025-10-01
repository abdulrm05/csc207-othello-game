package ca.utoronto.utm.assignment1.othello;

/**
 * Determine whether the first player or second player has the advantage when
 * both are playing a Random Strategy.
 * 
 * Do this by creating two players which use a random strategy and have them
 * play each other for 10000 games. What is your conclusion, does the first or
 * second player have some advantage, at least for a random strategy? 
 * State the null hypothesis H0, the alternate hypothesis Ha and 
 * about which your experimental results support. Place your short report in
 * randomVsRandomReport.txt.
 * 
 * @author arnold
 *
 */
public class OthelloControllerRandomVSRandom {
	/**
	 * Run main to execute the simulation and print out the two line results.
	 * Output looks like 
	 * Probability P1 wins=.75 
	 * Probability P2 wins=.20
	 * @param args
	 */
	public static void main(String[] args) {
		
		int p1wins = 0, p2wins = 0, numGames = 10000;
        int i = 0;
        while (i < numGames) {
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
            i += 1;
        }

		System.out.println("Probability P1 wins=" + (float) p1wins / numGames);
		System.out.println("Probability P2 wins=" + (float) p2wins / numGames);
	}
}
