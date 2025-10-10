package ca.utoronto.utm.assignment1.othello;

/**
 * An abstract Player class.
 *
 * This class handles any type of player of an Othello game and handles the
 * move they should make.
 */
public abstract class Player {
    protected Othello othello;
    protected char player;

    public Player(Othello othello,  char player) {
        this.othello = othello;
        this.player = player;
    }

    protected abstract Move getMove();
}
