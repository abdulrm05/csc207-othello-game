package ca.utoronto.utm.assignment1.othello;

/**
 * An abstract Player class.
 *
 * This class handles any type of player of an Othello game and handles the
 * move they should make.
 */

public abstract class Player {
    protected Othello othello; // the othello game that the player is playing currently
    protected char player; // Either P1 or P2

    public Player(Othello othello, char player) {
        this.othello = othello;
        this.player = player;
    }

    /**
     * An abstract method that returns the move (row, col) that this player
     * can make.
     * Each player has their own method to deciding what move to make.
     * @return Move(row, col), where row, col in {0, 1,...., n - 1}, and n
     * is the dimension of the Othello Board.
     */
    protected abstract Move getMove();
}
