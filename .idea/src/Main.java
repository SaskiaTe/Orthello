import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Othello Java");
        System.out.println("Modus: hh = Mensch vs Mensch, hr = Mensch vs Random-AI, hg = Mensch vs Greedy-AI");
        System.out.print("Modus eingeben [hh/hr/hg]: ");
        String mode = in.nextLine().trim();
        if (!mode.matches("hh|hr|hg")) mode = "hh";

        Player black, white;
        if (mode.equals("hh")) {
            black = new HumanPlayer(Board.BLACK);
            white = new HumanPlayer(Board.WHITE);
        } else if (mode.equals("hr")) {
            black = new HumanPlayer(Board.BLACK);
            white = new RandomAI(Board.WHITE);
        } else {
            black = new HumanPlayer(Board.BLACK);
            white = new GreedyAI(Board.WHITE);
        }

        new Game(black, white).start();
    }
}

class HumanPlayer extends Player {
    public HumanPlayer(char color) { super(color); }

    @Override
    public boolean makeMove(Board board, Scanner in) {
        Set<String> moves = board.legalMoves(color);
        if (moves.isEmpty()) return false;
        while (true) {
            System.out.println(color + " ist am Zug. Moegliche Zuege: " + moves);
            System.out.print("Eingabe (r c): ");
            String line = in.nextLine().trim();
            if (line.equals("q")) System.exit(0);
            try {
                String[] parts = line.split(" ");
                int r = Integer.parseInt(parts[0]);
                int c = Integer.parseInt(parts[1]);
                if (moves.contains(r + " " + c)) {
                    board.applyMove(r, c, color);
                    return true;
                } else {
                    System.out.println("Ungueltiger Zug.");
                }
            } catch (Exception e) {
                System.out.println("Eingabefehler.");
            }
        }
    }
}

class RandomAI extends Player {
    public RandomAI(char color) { super(color); }

    @Override
    public boolean makeMove(Board board, Scanner in) {
        Set<String> moves = board.legalMoves(color);
        if (moves.isEmpty()) return false;
        List<String> list = new ArrayList<>(moves);
        String m = list.get(new Random().nextInt(list.size()));
        System.out.println("RandomAI " + color + " waehlt " + m);
        String[] parts = m.split(" ");
        board.applyMove(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), color);
        return true;
    }
}

class GreedyAI extends Player {
    public GreedyAI(char color) { super(color); }

    @Override
    public boolean makeMove(Board board, Scanner in) {
        Set<String> moves = board.legalMoves(color);
        if (moves.isEmpty()) return false;
        int bestScore = Integer.MIN_VALUE;
        String bestMove = null;
        for (String m : moves) {
            String[] parts = m.split(" ");
            int r = Integer.parseInt(parts[0]);
            int c = Integer.parseInt(parts[1]);
            Board copy = board.copy();
            copy.applyMove(r, c, color);
            Map<Character,Integer> cnt = copy.count();
            int score = cnt.get(color) - cnt.get((color == Board.BLACK) ? Board.WHITE : Board.BLACK);
            if (score > bestScore) {
                bestScore = score;
                bestMove = m;
            }
        }
        System.out.println("GreedyAI " + color + " waehlt " + bestMove);
        String[] parts = bestMove.split(" ");
        board.applyMove(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), color);
        return true;
    }
}
