import java.util.*;

public class Board {
    public static final char EMPTY = '.';
    public static final char BLACK = 'B';
    public static final char WHITE = 'W';
    private final int size;
    private final char[][] grid;
    private static final int[][] DIRECTIONS = {
            {-1,-1}, {-1,0}, {-1,1},
            {0,-1},          {0,1},
            {1,-1},  {1,0},  {1,1}
    };

    public Board(int size) {
        this.size = size;
        grid = new char[size][size];
        for (int r = 0; r < size; r++) {
            Arrays.fill(grid[r], EMPTY);
        }
        int mid = size / 2;
        grid[mid-1][mid-1] = WHITE;
        grid[mid][mid] = WHITE;
        grid[mid-1][mid] = BLACK;
        grid[mid][mid-1] = BLACK;
    }

    public Board copy() {
        Board b = new Board(size);
        for (int i = 0; i < size; i++)
            b.grid[i] = Arrays.copyOf(this.grid[i], size);
        return b;
    }

    public boolean inBounds(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size;
    }

    public char get(int r, int c) {
        return grid[r][c];
    }

    public void set(int r, int c, char val) {
        grid[r][c] = val;
    }

    public void display() {
        System.out.print("  ");
        for (int i = 0; i < size; i++) System.out.print(i + " ");
        System.out.println();
        for (int r = 0; r < size; r++) {
            System.out.print(r + " ");
            for (int c = 0; c < size; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public Set<String> legalMoves(char color) {
        char opponent = (color == BLACK) ? WHITE : BLACK;
        Set<String> moves = new HashSet<>();

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] != EMPTY) continue;
                for (int[] d : DIRECTIONS) {
                    int rr = r + d[0], cc = c + d[1];
                    boolean foundOpp = false;
                    while (inBounds(rr, cc) && grid[rr][cc] == opponent) {
                        foundOpp = true;
                        rr += d[0]; cc += d[1];
                    }
                    if (foundOpp && inBounds(rr, cc) && grid[rr][cc] == color) {
                        moves.add(r + " " + c);
                        break;
                    }
                }
            }
        }
        return moves;
    }

    public boolean applyMove(int r, int c, char color) {
        if (!inBounds(r,c) || grid[r][c] != EMPTY) return false;
        char opponent = (color == BLACK) ? WHITE : BLACK;
        List<int[]> flips = new ArrayList<>();
        for (int[] d : DIRECTIONS) {
            int rr = r + d[0], cc = c + d[1];
            List<int[]> temp = new ArrayList<>();
            while (inBounds(rr, cc) && grid[rr][cc] == opponent) {
                temp.add(new int[]{rr,cc});
                rr += d[0]; cc += d[1];
            }
            if (!temp.isEmpty() && inBounds(rr, cc) && grid[rr][cc] == color) {
                flips.addAll(temp);
            }
        }
        if (flips.isEmpty()) return false;
        grid[r][c] = color;
        for (int[] pos : flips) grid[pos[0]][pos[1]] = color;
        return true;
    }

    public Map<Character, Integer> count() {
        int b = 0, w = 0, e = 0;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == BLACK) b++;
                else if (grid[r][c] == WHITE) w++;
                else e++;
            }
        }
        Map<Character,Integer> result = new HashMap<>();
        result.put(BLACK,b);
        result.put(WHITE,w);
        result.put(EMPTY,e);
        return result;
    }
}
