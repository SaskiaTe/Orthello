import java.util.*;

public abstract class Player {
    protected final char color;
    public Player(char color) { this.color = color; }
    public char getColor() { return color; }

    public abstract boolean makeMove(Board board, Scanner in);
}
