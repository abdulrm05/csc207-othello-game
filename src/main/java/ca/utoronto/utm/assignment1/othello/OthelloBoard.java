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

    public int getDimension() {
        return this.dim;
    }

    /**
     *
     * @param player either P1 or P2
     * @return P2 or P1, the opposite of player
     */
    public static char otherPlayer(char player) {
        if (player == P1) {
            return P2;
        } else {
            return P1;
        }
    }

    /**
     *
     * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
     * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
     * @return P1,P2 or EMPTY, EMPTY is returned for an invalid (row,col)
     */
    public char get(int row, int col) {
        if (!validCoordinate(row, col)) {
            return EMPTY;
        }
        return this.board[row][col];
    }

    /**
     *
     * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
     * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
     * @return whether (row,col) is a position on the board. Example: (6,12) is not
     * a position on the board.
     */
    private boolean validCoordinate(int row, int col) {
        if (row < 0 || row >= this.dim) {
            return false;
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

        int i = row;
        boolean isValidRow = validCoordinate(i, col);

        while (isValidRow && this.board[i][col] == player) {
            i += drow;
            isValidRow = validCoordinate(i, col);
        }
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

        int i = col;
        boolean isValidCol = validCoordinate(row, i);
        while (isValidCol && this.board[row][i] == player) {
            i += dcol;
            isValidCol = validCoordinate(row, i);
        }
        if (!isValidCol || this.board[row][i] != otherPlayer(player)) {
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
        // no flips to be made if no directional movement
        if (drow == 0 && dcol == 0) {
            return -1;
        }
        // checks if we only need to traverse each row
        else if (dcol == 0) {
            return this.flipAllRow(row, col, drow, player);
        }
        // checks if we only need to traverse each column
        else if (drow == 0) {
            return this.flipAllColumn(row, col, dcol, player);
        }

        char opponent = otherPlayer(player);
        boolean isValidSequence = checkDiag(row, col, drow, dcol, opponent);

        if (isValidSequence) {
            int i = row;
            int j = col;
            int count = 0;
            while (this.board[i][j] == opponent) {
                this.board[i][j] = player;
                count += 1;
                i += drow;
                j += dcol;
            }
            return count;
        }
        return -1;
    }

    private int flipAllRow(int row, int col, int drow, char player) {

        char opponent = otherPlayer(player);

        // checks if the opponents tokens do not go all the way to the boards boundaries
        // if it does, cannot flip anything
        boolean isValidSequence = checkRow(row, col, drow, opponent);

        int count = 0;
        if (isValidSequence) {
            int i = row;
            while (this.board[i][col] == opponent) {
                this.board[i][col] = player;
                count += 1;
                i += drow;
            }
            return count;
        }
        return -1;
    }

    private int flipAllColumn(int row, int col, int dcol, char player) {

        char opponent = otherPlayer(player);

        // checks if the opponents tokens do not go all the way to the boards boundaries
        // if it does, cannot flip anything
        boolean isValidSequence = checkCol(row, col, dcol, opponent);

        int count = 0;
        if (isValidSequence) {
            int i = col;
            while (this.board[row][i] == opponent) {
                this.board[row][i] = player;
                count += 1;
                i += dcol;
            }
            return count;
        }
        return -1;
    }

    private boolean checkDiag(int row, int col, int drow, int dcol, char opponent) {
        int i = row;
        int j = col;
        boolean isValid = validCoordinate(i, j);

        while (this.board[i][j] == opponent && isValid) {
            i += drow;
            j += dcol;
            isValid = validCoordinate(i, j);
        }
        if (!isValid || this.board[i][j] != otherPlayer(opponent)) {
            return false;
        }
        return true;
    }

    private boolean checkRow(int row, int col, int direction, char opponent) {

        int i = row;
        boolean isValid = validCoordinate(i, col);

        while (this.board[i][col] == opponent && isValid) {
            i += direction;
            isValid = validCoordinate(i, col);
        }
        if (!isValid || this.board[i][col] == EMPTY) {
            return false;
        }
        return true;
    }

    private boolean checkCol(int row, int col, int direction, char opponent) {
        int i = col;
        boolean isValid = validCoordinate(row, i);

        while (this.board[row][i] == opponent && isValid) {
            i += direction;
            isValid = validCoordinate(row, i);
        }
        if (!isValid || this.board[row][i] == EMPTY) {
            return false;
        }
        return true;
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
        if (this.board[row][col] != EMPTY) {
            return EMPTY;
        }
        else if (dcol == 0 && drow == 0) {
            return EMPTY;
        }
        return alternation(row + drow, col + dcol, drow, dcol);
    }

	/**
	 * 
	 * @return whether P1,P2 or BOTH have a move somewhere on the board, EMPTY if
	 *         neither do.
	 */
	public char hasMove() {

        boolean P1hasMove = false;
        boolean P2hasMove = false;
        // for each position on the board
        for (int i = 0; i < this.dim; i++) {
            for (int j = 0; j < this.dim; j++) {
                if (this.board[i][j] == EMPTY) {
                    char player = checkAllDirections(i, j);
                    if (player == P1) {
                        P1hasMove = true;
                    }
                    else if (player == P2) {
                        P2hasMove = true;
                    }
                }
                if (P1hasMove && P2hasMove) {
                    return BOTH;
                }
            }
        }
        if (!P1hasMove && !P2hasMove) {
            return EMPTY;
        }
        else if (P1hasMove) {
            return P1;
        }
        return P2;
	}

    private char checkAllDirections(int row, int col) {
        int[][] allDirections = {
                {0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, -1}, {1, 1}, {-1, -1}, {-1, 1}};

        for (int[] dir : allDirections) {
            int drow = dir[0];
            int dcol = dir[1];
            char player = hasMove(row, col, drow, dcol);
            if (player != EMPTY) {
                return player;
            }
        }
        return EMPTY;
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
		// HINT: Use some of the above helper methods to get this methods
		// job done!!
        boolean canMove = false;
        int[][] allDirections = {
                {0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, -1}, {1, 1}, {-1, -1}, {-1, 1}};
        for (int[] dir : allDirections) {
            int drow = dir[0];
            int dcol = dir[1];
            if (player == hasMove(row, col, drow, dcol)) {
                flip(row, col, drow, dcol, player);
                canMove = true;
            }
        }
		return canMove;
	}

	/**
	 * 
	 * @param player P1 or P2
	 * @return the number of tokens on the board for player
	 */
	public int getCount(char player) {
		int count = 0;
        for (int i = 0; i < this.dim; i++) {
            for (int j = 0; j < this.dim; j++) {
                if (this.board[i][j] == player) {
                    count++;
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
