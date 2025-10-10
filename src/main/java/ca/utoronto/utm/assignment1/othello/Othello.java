package ca.utoronto.utm.assignment1.othello;

import java.util.Random;

/**
 * Capture an Othello game. This includes an OthelloBoard as well as knowledge
 * of how many moves have been made, whosTurn is next (OthelloBoard.P1 or
 * OthelloBoard.P2). It knows how to make a move using the board and can tell
 * you statistics about the game, such as how many tokens P1 has and how many
 * tokens P2 has. It knows who the winner of the game is, and when the game is
 * over.
 * 
 * See the following for a short, simple introduction.
 * https://www.youtube.com/watch?v=Ol3Id7xYsY4
 * 
 * @author arnold
 *
 */
public class Othello {
	public static final int DIMENSION = 8; // This is an 8x8 game
	private char whosTurn = OthelloBoard.P1; // P1 moves first!
	private int numMoves = 0;
    private OthelloBoard board =  new OthelloBoard(DIMENSION);

    public Othello() {} // A default constructor for any othello game

    /**
     * A copy constructor, used to create a deep copy of the othello game.
     * This is useful when we want to duplicate a game in order to see the
     * hypothetical moves and scenarios that would occur when actually
     * simulating a real game analogous to this.
     * @param other
     */
    public Othello(Othello other) {
        // call the copy constructor of the OthelloBoard class and create
        // a deep copy of the board
        this.board = new OthelloBoard(other.board);
        // Stores the current turn of the player we wish to obtain a
        // hypothetical scenario from
        this.whosTurn = other.whosTurn;
        this.numMoves = other.numMoves; // store the total moves made of the
        // other game
    }

    /**
     * Return the board that this game is currently storing.
     * @return an OthelloBoard
     */
    public OthelloBoard getBoard() {
        return this.board;
    }

	/**
	 * return P1,P2 or EMPTY depending on who moves next.
	 * 
	 * @return P1, P2 or EMPTY
	 */
	public char getWhosTurn() {
        return this.whosTurn;
	}

	/**
	 * Attempt to make a move for P1 or P2 (depending on whos turn it is) at
	 * position row, col. A side effect of this method is modification of whos turn
	 * and the move count.
	 * 
	 * @param row
	 * @param col
	 * @return whether the move was successfully made.
	 */
	public boolean move(int row, int col) {
        char player1 = this.whosTurn;
        // the move method in OthelloBoard will evaluate to true if the current
        // player made a successful move
        boolean canMove = this.board.move(row, col, player1);

        if (canMove) {
            numMoves += 1; // notify the game we just made a successful move
            char nextPlayer = OthelloBoard.otherPlayer(player1);

            // check which player can make the next move
            char nextTurn = this.board.hasMove();

            // check if the opposite player to player1 can make a move
            if (nextTurn == nextPlayer || nextTurn == OthelloBoard.BOTH) {
                this.whosTurn = nextPlayer; // update whose turn it is
            }
            else if (nextTurn == player1) {
                this.whosTurn = player1;
            }
            else {
                // in case where no player can make a move, the game might be over
                this.whosTurn = OthelloBoard.EMPTY;
            }
            return true;
        }

        return false;
	}

	/**
	 * Returns the total amount of tokens P1 or P2 has, depending on player
	 * @param player P1 or P2
	 * @return the number of tokens for player on the board
	 */
	public int getCount(char player) {
		return this.board.getCount(player); // OthelloBoard takes care of this
	}

	/**
	 * Returns the winner of the game.
	 * 
	 * @return P1, P2 or EMPTY for no winner, or the game is not finished.
	 */
	public char getWinner() {
        // Returns the player who should have the next availiable move
        char hasMove = this.board.hasMove();

        if (hasMove != OthelloBoard.EMPTY) {
            // this the case where there is still a move to be made
            // thus the game must continue
            return OthelloBoard.EMPTY;
        }
        // both variables store the total amount of tokens each player should
        // have at the end of the game
        int p1Tokens = getCount(OthelloBoard.P1);
        int p2Tokens = getCount(OthelloBoard.P2);

        if (p1Tokens > p2Tokens) {
            return OthelloBoard.P1; // P1 wins
        }
        else if (p1Tokens < p2Tokens) {
            return OthelloBoard.P2; // P2 wins
        }
        return OthelloBoard.EMPTY; // No valid moves were available or a tie
    }

	/**
     * Return true if there are no more valid moves to be made
	 * 
	 * @return whether the game is over (no player can move next)
	 */
	public boolean isGameOver() {
		char player = this.board.hasMove(); // check if there is a valid move

        if (player != OthelloBoard.EMPTY) {
            return false; // the game must continue
        }
        return true;
    }

	/**
	 * 
	 * @return a string representation of the board.
	 */
	public String getBoardString() {
		return this.board.toString();
	}

	/**
	 * run this to test the current class. We play a completely random game. DO NOT
	 * MODIFY THIS!! See the assignment page for sample outputs from this.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		
		Random rand = new Random();

		Othello o = new Othello();
		System.out.println(o.getBoardString());
		while (!o.isGameOver()) {
			int row = rand.nextInt(8);
			int col = rand.nextInt(8);

			if (o.move(row, col)) {
				System.out.println("makes move (" + row + "," + col + ")");
				System.out.println(o.getBoardString() + o.getWhosTurn() + " moves next");
			}
		}

	}
}