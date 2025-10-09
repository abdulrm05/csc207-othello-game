package ca.utoronto.utm.assignment1.othello;
/**
 * 
 * @author arnold
 *
 * Capture the move associated with a player of an Othello game. The move
 * consists of both the corresponding row, and column located on the
 * othello board, provided that it is a valid spot to move to.
 */

public class Move {
	private int row, col; // the associated row and column on the board

	public Move(int row, int col) {
		this.row = row;
		this.col = col;
	}

    /**
     * Return the corresponding position of the row on the board
     * @return row in {0, 1,..., n - 1}, if n = board.getDimension()
     */
	public int getRow() {
		return row;
	}

    /**
     * Return the corresponding position of the column on the board
     * @return col in {0, 1,...., n - 1}, if n = board.getDimension()
     */
	public int getCol() {
		return col;
	}

    /**
     * Return a string reprsentation of the position to move to.
     * @return (this.row, this.col)
     */
	public String toString() {
		return "(" + this.row + "," + this.col + ")";
	}
}
