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
public class PlayerRandom {
	
	private Random rand = new Random();
    private char player;
    private Othello othello;

    public PlayerRandom(Othello othello, char player) {
        this.othello = othello;
        this.player = player;
    }

	public Move getMove() {
		ArrayList<Move> moves = new ArrayList<>();
        int dimension = this.othello.getBoard().getDimension();

        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                OthelloBoard board = new OthelloBoard(this.othello.getBoard());
                boolean canMove = board.move(i, j, this.player);
                if (canMove) {
                    moves.add(new Move(i, j));
                }
            }
        }
        if (moves.isEmpty()) {
            return null;
        }

        int index = rand.nextInt(moves.size());
        return moves.get(index);
	}
}
