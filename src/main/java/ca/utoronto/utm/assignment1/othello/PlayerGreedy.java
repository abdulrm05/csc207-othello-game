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

public class PlayerGreedy {

    // The game board this player can refer to
    private Othello othello;
    // a player that this greedy player can refer to each move
    private char player;

    public PlayerGreedy(Othello othello, char player) {
        this.othello = othello;
        this.player = player;
    }
	public Move getMove() {
        int dimension = this.othello.getBoard().getDimension();
        int maxTokens = -1;
        int bestRow = 0;
        int bestCol = 0;

        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                OthelloBoard board = new OthelloBoard(this.othello.getBoard());
                boolean canMove = board.move(i, j, this.player);

                if (canMove) {
                    int maxSoFar = board.getCount(this.player);
                    if (maxSoFar > maxTokens) {
                        bestRow = i;
                        bestCol = j;
                    }
                    else if (maxSoFar == maxTokens) {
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
