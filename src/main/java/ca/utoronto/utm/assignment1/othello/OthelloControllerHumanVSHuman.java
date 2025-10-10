package ca.utoronto.utm.assignment1.othello;

/**
 * Run the main from this class to play two humans against eachother. Only
 * minimal modifications to this class are permitted.
 * 
 * @author arnold
 *
 */
public class OthelloControllerHumanVSHuman extends OthelloControllerPlayerVSPlayer{

    /**
     * Initialize two Human players to face each other in a
     * game of Othello.
     */
	protected void setPlayers() {
        this.player1 = new PlayerHuman(othello, OthelloBoard.P1);
        this.player2 = new PlayerHuman(othello, OthelloBoard.P2);
    }
	/**
	 * Run main to play two Humans against each other at the console.
	 * @param args
	 */
	public static void main(String[] args) {
		
		OthelloControllerHumanVSHuman oc = new OthelloControllerHumanVSHuman();
		oc.play();
	}

}
