package ca.utoronto.utm.assignment1.othello;

/**
 * An abstract base player class for an Othello player.
 * This class simulates an Othello game for any player of any type.
 */

public abstract class OthelloControllerPlayerVSPlayer {

    protected Othello othello; // stores the othello game
    protected Player player1, player2; // player and player 2 face each other

    public OthelloControllerPlayerVSPlayer() {
        this.othello = new Othello();
        this.setPlayers(); // see javadoc below
    }

    /**
     * An abstract method, used to initialize a player of any type
     * that will play a game of Othello.
     */
    protected abstract void setPlayers();

    // The methods below are directly given from the OthelloControllerHumanVSHuman
    public void play() {

        while (!othello.isGameOver()) {
            this.report();

            Move move = null;
            char whosTurn = othello.getWhosTurn();

            if (whosTurn == OthelloBoard.P1)
                move = player1.getMove();
            if (whosTurn == OthelloBoard.P2)
                move = player2.getMove();

            this.reportMove(whosTurn, move);
            othello.move(move.getRow(), move.getCol());
        }
        this.reportFinal();
    }

    private void reportMove(char whosTurn, Move move) {
        System.out.println(whosTurn + " makes move " + move + "\n");
    }

    private void report() {

        String s = othello.getBoardString() + OthelloBoard.P1 + ":"
                + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWhosTurn() + " moves next";
        System.out.println(s);
    }

    private void reportFinal() {

        String s = othello.getBoardString() + OthelloBoard.P1 + ":"
                + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2)
                + "  " + othello.getWinner() + " won\n";
        System.out.println(s);
    }
}
