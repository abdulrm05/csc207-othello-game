package ca.utoronto.utm.assignment1.othello;

import java.util.ArrayList;
import java.util.Random;

/**
 * PlayerRandom makes a move by first determining all possible moves that this
 * player can make, putting them in an ArrayList, and then randomly choosing one
 * of them.
 * 
 * @author arnold
 *
 */
public class PlayerRandom extends Player {
	
	private Random rand = new Random();

    /**
     * Constructs a Random player of an Othello game.
     * @param othello The corresponding Othello game.
     * @param player Either P1 or P2.
     */
    public PlayerRandom(Othello othello, char player) {
        super(othello, player);
    }

	public Move getMove() {
		// initialize an array to store all of the moves this player can make
        ArrayList<Move> moves = new ArrayList<>();
        // store the dimension of the board so we know how many positions to
        // traverse through
        int dimension = this.othello.getBoard().getDimension();

        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                // create a copy of the current board
                OthelloBoard board = new OthelloBoard(this.othello.getBoard());
                // simulate a hypothetical move on the copy board
                boolean canMove = board.move(i, j, this.player);
                if (canMove) {
                    moves.add(new Move(i, j)); // as long as the move is possible, add it
                    // to the array list of moves
                }
            }
        }
        // return nothing if there are no possible moves to be made
        if (moves.isEmpty()) {
            return null;
        }

        // obtain a random index from the array list of possible moves
        int index = rand.nextInt(moves.size());
        return moves.get(index);
	}
}
