import java.util.*;

public class Game {
    private final Board board;
    private final Player black;
    private final Player white;

    public Game(Player black, Player white) {
        this.board = new Board(8);
        this.black = black;
        this.white = white;
    }

    private char other(char c) {
        return (c == Board.BLACK) ? Board.WHITE : Board.BLACK;
    }

    public void start() {
        Scanner in = new Scanner(System.in);
        char current = Board.BLACK;
        int passes = 0;

        while (true) {
            board.display();
            Set<String> legal = board.legalMoves(current);
            if (legal.isEmpty()) {
                System.out.println("Keine Zuege fuer " + current + ". Passe.");
                passes++;
                if (passes >= 2) break;
            } else {
                passes = 0;
                Player p = (current == Board.BLACK) ? black : white;
                p.makeMove(board, in);
            }
            current = other(current);
        }
        board.display();
        Map<Character,Integer> counts = board.count();
        System.out.println("Ergebnis: " + counts);
        int b = counts.get(Board.BLACK);
        int w = counts.get(Board.WHITE);
        if (b > w) System.out.println("Black gewinnt!");
        else if (w > b) System.out.println("White gewinnt!");
        else System.out.println("Unentschieden!");
    }
}
