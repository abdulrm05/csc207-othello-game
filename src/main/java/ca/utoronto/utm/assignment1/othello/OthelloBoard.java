package ca.utoronto.utm.assignment1.othello;

/**
 * Keep track of all of the tokens on the board. This understands some
 * interesting things about an Othello board, what the board looks like at the
 * start of the game, what the players tokens look like ('X' and 'O'), whether
 * given coordinates are on the board, whether either of the players have a move
 * somewhere on the board, what happens when a player makes a move at a specific
 * location (the opposite players tokens are flipped).
 * 
 * Othello makes use of the OthelloBoard.
 * 
 * @author arnold
 *
 */
public class OthelloBoard {

    public static final char EMPTY = ' ', P1 = 'X', P2 = 'O', BOTH = 'B';
    private int dim = 8;
    private char[][] board;

    public OthelloBoard(int dim) {
        this.dim = dim;
        board = new char[this.dim][this.dim];
        for (int row = 0; row < this.dim; row++) {
            for (int col = 0; col < this.dim; col++) {
                this.board[row][col] = EMPTY;
            }
        }
        int mid = this.dim / 2;
        this.board[mid - 1][mid - 1] = this.board[mid][mid] = P1;
        this.board[mid][mid - 1] = this.board[mid - 1][mid] = P2;
    }

    /**
     * A copy constructor used to create a deep copy of an othello board.
     * This is useful when we want to duplicate a board in order to see the
     * hypothetical moves and scenarios that could be made in the game that is
     * analogous to this.
     * @param other
     */
    public OthelloBoard(OthelloBoard other) {
        this.dim = other.dim; // store the same dimension in this copy
        // store a character in each position of the board
        this.board = new char[this.dim][this.dim];
        for (int row = 0; row < this.dim; row++) {
            for (int col = 0; col < this.dim; col++) {
                // duplicate each position of this board
                this.board[row][col] = other.board[row][col];
            }
        }
    }

    /**
     * Return the dimension of this board
     * @return an integer in {0, 1,...., this.dim}
     */
    public int getDimension() {
        return this.dim;
    }

    /** Return the opposite of the given player
     *
     * @param player either P1 or P2
     * @return P2 or P1, the opposite of player
     */
    public static char otherPlayer(char player) {
        if (player == P1) {
            return P2;
        } else if (player == P2) {
            return P1;
        }
        return EMPTY; // to be safe, do not return a player
    }

    /**
     * Return the player at the given square
     *
     * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
     * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
     * @return P1,P2 or EMPTY, EMPTY is returned for an invalid (row,col)
     */
    public char get(int row, int col) {
        // checks if the coordinate of the board out of bounds
        if (!validCoordinate(row, col)) {
            return EMPTY;
        }
        return this.board[row][col];
    }

    /**
     * Return true if the given square is within the boards dimensions
     *
     * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
     * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
     * @return whether (row,col) is a position on the board. Example: (6,12) is not
     * a position on the board.
     */
    private boolean validCoordinate(int row, int col) {
        if (row < 0 || row >= this.dim) {
            return false; // this means the row is not a valid position
        } else return col >= 0 && col < this.dim;
    }

    /**
     * Check if there is an alternation of P1 next to P2, starting at (row,col) in
     * direction (drow,dcol). That is, starting at (row,col) and heading in
     * direction (drow,dcol), you encounter a sequence of at least one P1 followed
     * by a P2, or at least one P2 followed by a P1. The board is not modified by
     * this method. Why is this method important? If
     * alternation(row,col,drow,dcol)==P1, then placing P1 right before (row,col),
     * assuming that square is EMPTY, is a valid move, resulting in a collection of
     * P2 being flipped.
     *
     * @param row  starting row, in {0,...,dim-1} (typically {0,...,7})
     * @param col  starting col, in {0,...,dim-1} (typically {0,...,7})
     * @param drow the row direction, in {-1,0,1}
     * @param dcol the col direction, in {-1,0,1}
     * @return P1, if there is an alternation P2 ...P2 P1, or P2 if there is an
     * alternation P1 ... P1 P2 in direction (dx,dy), EMPTY if there is no
     * alternation
     */
    private char alternation(int row, int col, int drow, int dcol) {
        if (!validCoordinate(row, col)) {
            return EMPTY; // we first check if the given coordinates are valid
        }
        // Store the player at the current position
        char player = this.board[row][col];
        if (player == EMPTY) {
            return player;
        }
        // check if there is no alteration
        if (dcol == 0 && drow == 0) {
            return EMPTY;
        }
        // checks if we only need to traverse each row
        else if (dcol == 0) {
            return this.getRowPlayer(player, row, col, drow);
        }
        // checks if we only need to traverse each column
        else if (drow == 0) {
            return this.getColPlayer(player, row, col, dcol);
        }
        // traverses the board diagonally
        else {
            int i = row;
            int j = col;
            // a tracker boolean to validate if we are within the correct bounds
            boolean isValid = validCoordinate(i, j);

            while (isValid && this.board[i][j] == player) {
                i += drow;
                j += dcol;
                isValid = validCoordinate(i, j);
            }
            // checks if we've traversed outside the bounds
            // or there is no alternation necessary
            if (!isValid || this.board[i][j] != otherPlayer(player)) {
                return EMPTY;
            }
        }
        return otherPlayer(player);
    }

    /**
     * Check if there is an alternation to be made in all the rows within one
     * singular column.
     *
     * @param player the player currently at this.board[row][col]
     * @param row    the starting row, in {0, 1,....,dim-1}
     * @param col    the column we are traversing within
     * @param drow   a non-zero direction to move, in {-1, 1}
     * @return P1, if there is an alternation P2 ...P2 P1, or P2 if there is an
     * alternation P1 ... P1 P2 in direction (dx,dy), EMPTY if there is no
     * alternation
     */
    private char getRowPlayer(char player, int row, int col, int drow) {
        // keep track of each row we iterate to
        int i = row;
        // keep track of the boundaries of the board
        boolean isValidRow = validCoordinate(i, col);

        while (isValidRow && this.board[i][col] == player) {
            // iterate to the next row
            i += drow;
            // update the boundary checker
            isValidRow = validCoordinate(i, col);
        }
        // either we iterated too far to the end of the board
        // or the player at the end of the board is not the opposing player
        if (!isValidRow || this.board[i][col] != otherPlayer(player)) {
            return EMPTY;
        }
        return otherPlayer(player);
    }

    /**
     * Check if there is an alternation to be made in all the columns within one
     * singular row.
     *
     * @param player the player currently at this.board[row][col]
     * @param row    the row we are traversing within
     * @param col    the starting column, in {0, 1,....,dim-1}
     * @param dcol   a non-zero direction to move, in {-1, 1}
     * @return P1, if there is an alternation P2 ...P2 P1, or P2 if there is an
     * alternation P1 ... P1 P2 in direction (dx,dy), EMPTY if there is no
     * alternation
     */
    private char getColPlayer(char player, int row, int col, int dcol) {
        // tracks each column we iterate through
        int j = col;
        // keep track of the boundaries as we traverse
        boolean isValidCol = validCoordinate(row, j);

        while (isValidCol && this.board[row][j] == player) {
            // update the new column
            j += dcol;
            // update the boundary checker
            isValidCol = validCoordinate(row, j);
        }
        // either we iterated too far past the boundary of the board
        // or the player at the end of the board is not the opponent
        if (!isValidCol || this.board[row][j] != otherPlayer(player)) {
            return EMPTY;
        }
        return otherPlayer(player);
    }

    /**
     * flip all other player tokens to player, starting at (row,col) in direction
     * (drow, dcol). Example: If (drow,dcol)=(0,1) and player==O then XXXO will
     * result in a flip to OOOO
     *
     * @param row    starting row, in {0,...,dim-1} (typically {0,...,7})
     * @param col    starting col, in {0,...,dim-1} (typically {0,...,7})
     * @param drow   the row direction, in {-1,0,1}
     * @param dcol   the col direction, in {-1,0,1}
     * @param player Either OthelloBoard.P1 or OthelloBoard.P2, the target token to
     *               flip to.
     * @return the number of other player tokens actually flipped, -1 if this is not
     * a valid move in this one direction, that is, EMPTY or the end of the
     * board is reached before seeing a player token.
     */
    private int flip(int row, int col, int drow, int dcol, char player) {
        // we are under the assumption that the given position is just after
        // the position we want to start flipping from
        // update our indices to the position we want to flip from
        int i = row + drow;
        int j = col + dcol;
        // keep track of the tokens we flip
        int count = 0;
        // store the player whose tokens are to be flipped
        char opponent = otherPlayer(player);

        // keep traversing until we've exceeded the bounds of the board or
        // until the opponents tokens are along our path
        while (validCoordinate(i, j) && this.board[i][j] == opponent) {
            // keep moving along the board in the desired row and column
            // directions
            i += drow;
            j += dcol;
            count++; // update the total tokens we need to flip
        }
        // either we've surpassed the bounds of the board or the opponents
        // tokens cannot be flipped, since player's tokens are not adjacent
        // to the opponent's
        if (!validCoordinate(i, j) || this.board[i][j] != player) {
            return -1; // in this case, do not flip anything
        }

        // store the position of the board once again, this time we actually
        // flip the players tokens
        int r = row + drow;
        int c = col + dcol;

        for (int k = 0; k < count; k++) {
            this.board[r][c] = player; // flip the opponents tokens to the player
            // update the row column positions to continue flipping in the
            // desired direction
            r += drow;
            c += dcol;
        }

        return count;

    }

	/**
	 * Return which player has a move (row,col) in direction (drow,dcol).
	 * 
	 * @param row  starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col  starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @param drow the row direction, in {-1,0,1}
	 * @param dcol the col direction, in {-1,0,1}
	 * @return P1,P2,EMPTY
	 */
	private char hasMove(int row, int col, int drow, int dcol) {
        // a player cannot make a move on a non-empty square
        if (this.board[row][col] != EMPTY) {
            return EMPTY;
        }
        // since there is no direction, we do not know if we can make any moves
        else if (dcol == 0 && drow == 0) {
            return EMPTY;
        }
        // check if we can make a move in the desired direction, and return
        // the corresponding player capable of that move
        return alternation(row + drow, col + dcol, drow, dcol);
    }

	/**
	 * Return if there is any move possible in any direction from any place
     * on the board
     *
	 * @return whether P1,P2 or BOTH have a move somewhere on the board, EMPTY if
	 *         neither do.
	 */
	public char hasMove() {
        // we store who can make a possible move
        boolean P1hasMove = false;
        boolean P2hasMove = false;

        // iterate through each position on the board
        for (int i = 0; i < this.dim; i++) {
            for (int j = 0; j < this.dim; j++) {
                if (this.board[i][j] == EMPTY) { // a move cannot be made on non-empty positions

                    if (checkAllDirections(i, j, OthelloBoard.P1)) {
                        // as long as P1 has a valid move in any direction, we update
                        P1hasMove = true;

                    }
                    if (checkAllDirections(i, j, OthelloBoard.P2)) {
                        // as long as P2 has a valid move in any direction, we update
                        P2hasMove = true;
                    }
                }
                if (P1hasMove && P2hasMove) {
                    // if any player can make a move, we do not need to traverse
                    // the rest of the board
                    return BOTH;
                }
            }
        }
        if (!P1hasMove && !P2hasMove) {
            return EMPTY; // this is the case where neither player can make a move
        }
        else if (P1hasMove) {
            return P1;
        }
        return P2;
	}

    /**
     * Return which player can make a move on the board from the given row and
     * column given on the board, provided that they are valid positions
     * @param row
     * @param col
     * @return P1, P2 or EMPTY
     */
    private boolean checkAllDirections(int row, int col, char player1) {
        // each direction that player1 can move is stored in this nested array
        // player1 can move either up/down, or left/right, or a combination of both
        int[][] allDirections = {
                {0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, -1}, {1, 1}, {-1, -1}, {-1, 1}};

        for (int[] dir : allDirections) {
            int drow = dir[0]; // unpack the two item array and obtain the directions
            int dcol = dir[1];
            // we check if a player can make a valid move from the given positions
            // and in the desired direction
            char player2 = hasMove(row, col, drow, dcol);
            // as long as this player has a valid move from the given directions
            // we no longer need to check the other directions
            if (player1 == player2) {
                return true;
            }
        }
        // in case player1 has no possible moves left in any direction from (row, col)
        return false;
    }

	/**
	 * Make a move for player at position (row,col) according to Othello rules,
	 * making appropriate modifications to the board. Nothing is changed if this is
	 * not a valid move.
	 * 
	 * @param row    starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col    starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @param player P1 or P2
	 * @return true if player moved successfully at (row,col), false otherwise
	 */
	public boolean move(int row, int col, char player) {
		// we track if any move is possible from any direction
        boolean canMove = false;
        // store all the possible directions in which a player can move
        // recall that a player can move up/down, left/right, or a combination of both
        int[][] allDirections = {
                {0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, -1}, {1, 1}, {-1, -1}, {-1, 1}};

        for (int[] dir : allDirections) {
            int drow = dir[0];
            int dcol = dir[1];
            // check if player has a valid move from the given position
            // and desired direction
            if (player == hasMove(row, col, drow, dcol)) {
                // in case they can move, then flip the opponents token
                int tokens = flip(row, col, drow, dcol, player);
                if (tokens != -1){
                    // a safety check where the tokens were actually flipped
                    canMove = true;
                }
            }
        }
        // update the starting position of this board, which the corresponding
        // position that precedes all the tokens which were flipped
        if (canMove) {
            this.board[row][col] = player;
        }
		return canMove;
	}

	/**
	 * Obtain the total tokens player has a on the board.
	 * @param player P1 or P2
	 * @return the number of tokens on the board for player
	 */
	public int getCount(char player) {
		// keep track of the tokens we've seen that corresponds
        // to player tokens
        int count = 0;
        // we iterate through all squares of the board to obtain all players tokens
        for (int i = 0; i < this.dim; i++) {
            for (int j = 0; j < this.dim; j++) {
                if (this.board[i][j] == player) {
                    count++; // update the total tokens we've seen for player
                }
            }
        }
		return count;
	}

	/**
	 * @return a string representation of this, just the play area, with no
	 *         additional information. DO NOT MODIFY THIS!!
	 */
	public String toString() {
		/**
		 * See assignment web page for sample output.
		 */
		String s = "";
		s += "  ";
		for (int col = 0; col < this.dim; col++) {
			s += col + " ";
		}
		s += '\n';

		s += " +";
		for (int col = 0; col < this.dim; col++) {
			s += "-+";
		}
		s += '\n';

		for (int row = 0; row < this.dim; row++) {
			s += row + "|";
			for (int col = 0; col < this.dim; col++) {
				s += this.board[row][col] + "|";
			}
			s += row + "\n";

			s += " +";
			for (int col = 0; col < this.dim; col++) {
				s += "-+";
			}
			s += '\n';
		}
		s += "  ";
		for (int col = 0; col < this.dim; col++) {
			s += col + " ";
		}
		s += '\n';
		return s;
	}

	/**
	 * A quick test of OthelloBoard. Output is on assignment page.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		
		OthelloBoard ob = new OthelloBoard(8);
		System.out.println(ob.toString());
		System.out.println("getCount(P1)=" + ob.getCount(P1));
		System.out.println("getCount(P2)=" + ob.getCount(P2));
		for (int row = 0; row < ob.dim; row++) {
			for (int col = 0; col < ob.dim; col++) {
				ob.board[row][col] = P1;
			}
		}
		System.out.println(ob.toString());
		System.out.println("getCount(P1)=" + ob.getCount(P1));
		System.out.println("getCount(P2)=" + ob.getCount(P2));

		// Should all be blank
		for (int drow = -1; drow <= 1; drow++) {
			for (int dcol = -1; dcol <= 1; dcol++) {
				System.out.println("alternation=" + ob.alternation(4, 4, drow, dcol));
			}
		}

		for (int row = 0; row < ob.dim; row++) {
			for (int col = 0; col < ob.dim; col++) {
				if (row == 0 || col == 0) {
					ob.board[row][col] = P2;
				}
			}
		}
		System.out.println(ob.toString());

		// Should all be P2 (O) except drow=0,dcol=0
		for (int drow = -1; drow <= 1; drow++) {
			for (int dcol = -1; dcol <= 1; dcol++) {
				System.out.println("direction=(" + drow + "," + dcol + ")");
				System.out.println("alternation=" + ob.alternation(4, 4, drow, dcol));
			}
		}

		// Can't move to (4,4) since the square is not empty
		System.out.println("Trying to move to (4,4) move=" + ob.move(4, 4, P2));

		ob.board[4][4] = EMPTY;
		ob.board[2][4] = EMPTY;

		System.out.println(ob.toString());

		for (int drow = -1; drow <= 1; drow++) {
			for (int dcol = -1; dcol <= 1; dcol++) {
				System.out.println("direction=(" + drow + "," + dcol + ")");
				System.out.println("hasMove at (4,4) in above direction =" + ob.hasMove(4, 4, drow, dcol));
			}
		}
		System.out.println("who has a move=" + ob.hasMove());
		System.out.println("Trying to move to (4,4) move=" + ob.move(4, 4, P2));
		System.out.println(ob.toString());

	}
}
