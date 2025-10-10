package ca.utoronto.utm.assignment1.othello;

/**
 * PlayerGreedy makes a move by considering all possible moves that the player
 * can make. Each move leaves the player with a total number of tokens.
 * getMove() returns the first move which maximizes the number of
 * tokens owned by this player. In case of a tie, between two moves,
 * (row1,column1) and (row2,column2) the one with the smallest row wins. In case
 * both moves have the same row, then the smaller column wins.
 * 
 * Example: Say moves (2,7) and (3,1) result in the maximum number of tokens for
 * this player. Then (2,7) is returned since 2 is the smaller row.
 * 
 * Example: Say moves (2,7) and (2,4) result in the maximum number of tokens for
 * this player. Then (2,4) is returned, since the rows are tied, but (2,4) has
 * the smaller column.
 * 
 * See the examples supplied in the assignment handout.
 * 
 * @author arnold
 *
 */

public class PlayerGreedy extends Player {

    /**
     * Constructs a Greedy player with its own Othello game
     * @param othello The Othello game
     * @param player Either P1 or P2
     */
    public PlayerGreedy(Othello othello, char player) {
        super(othello, player);
    }

    /**
     * Handles all possible moves to be made, and chooses the best
     * row, col to move to such that the maximum tokens can be flipped.
     * @return a row, col such that row, col in {0, 1,..., n - 1} and n
     * is the Othello Board dimension
     */
	public Move getMove() {
        int dimension = this.othello.getBoard().getDimension(); // we first obtain the dimension of this board
        int maxTokens = -1; // set to -1 in case no moves can be made
        // trackers to store the row and column that will maximize tokens flipped
        int bestRow = 0;
        int bestCol = 0;

        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                // create a new copy of the current game board, that will simulate any
                // and all moves, leaving the actual game board untouched before a move
                // can be made
                OthelloBoard board = new OthelloBoard(this.othello.getBoard());
                // make the move on the board from the current row and column
                boolean canMove = board.move(i, j, this.player);

                if (canMove) { // check if a move is made
                    // obtain the total tokens this player flipped from making the move
                    int maxSoFar = board.getCount(this.player);
                    if (maxSoFar > maxTokens) {
                        // update the best row and column trackers to store the move that
                        // will flip the most tokens
                        bestRow = i;
                        bestCol = j;
                        maxTokens = maxSoFar; // update the max tokens to flipped from the
                        // current position
                    }
                    else if (maxSoFar == maxTokens) {
                        // since we have a tiebreaker, we update the current best position
                        // to the smallest row/col between the two positions
                        if (i < bestRow || (i == bestRow && j < bestCol)) {
                            bestRow = i;
                            bestCol = j;
                        }
                    }
                }

            }
        }

        return new Move(bestRow, bestCol);
    }
}
