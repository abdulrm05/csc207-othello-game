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
    private OthelloBoard board;
    // A player that this can refer to
    private char player;

    private PlayerGreedy(OthelloBoard board, char player) {
        this.board = board;
        this.player = player;
    }

	public Move getMove() {
        int row = getMove("row");
        int col = getMove("col");
        return new Move(row, col);
    }

    private int getMove(String message) {
        char p = this.board.hasMove();
        if (p != this.player) {
            this.player = OthelloBoard.otherPlayer(this.player);
        }
        return 1;
    }
}
