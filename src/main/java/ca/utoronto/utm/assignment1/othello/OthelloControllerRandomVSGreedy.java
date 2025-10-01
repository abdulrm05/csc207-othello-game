package ca.utoronto.utm.assignment1.othello;

/**
 * The goal here is to print out the probability that Random wins and Greedy
 * wins as a result of playing 10000 games against each other with P1=Random and
 * P2=Greedy. What is your conclusion, which is the better strategy?
 * @author arnold
 *
 */
public class OthelloControllerRandomVSGreedy {


	/**
	 * Run main to execute the simulation and print out the two line results.
	 * Output looks like: 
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
            PlayerGreedy p2 = new PlayerGreedy(game, OthelloBoard.P2);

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
            char winner = game.getWinner();
            if (winner == OthelloBoard.P1) {
                p1wins += 1;
            }
            else if (winner == OthelloBoard.P2) {
                p2wins += 1;
            }

            i += 1;
        }

		System.out.println("Probability P1 wins=" + (float) p1wins / numGames);
		System.out.println("Probability P2 wins=" + (float) p2wins / numGames);
	}
}
