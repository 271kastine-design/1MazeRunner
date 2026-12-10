import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/** PROVIDED. Reads and validates a rectangular text maze. */
public final class Maze {
    private final char[][] cells;
    private final Position start;
    private final Position exit;

    private Maze(char[][] cells, Position start, Position exit) {
        this.cells = cells;
        this.start = start;
        this.exit = exit;
    }

    /** Valid characters: # wall, . open space, S start, E exit. */
    public static Maze load(String filename) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filename), StandardCharsets.UTF_8);
        if (lines.isEmpty() || lines.get(0).isEmpty()) {
            throw new IOException("Maze is empty: " + filename);
        }

        int width = lines.get(0).length();
        char[][] cells = new char[lines.size()][width];
        Position start = null;
        Position exit = null;

        for (int row = 0; row < lines.size(); row++) {
            String line = lines.get(row);
            if (line.length() != width) {
                throw new IOException("Maze must be rectangular (row " + row + ").");
            }
            for (int col = 0; col < width; col++) {
                char ch = line.charAt(col);
                if (ch != '#' && ch != '.' && ch != 'S' && ch != 'E') {
                    throw new IOException("Invalid maze character '" + ch + "' at " + row + "," + col);
                }
                if (ch == 'S') {
                    if (start != null) throw new IOException("Maze has more than one S.");
                    start = new Position(row, col);
                }
                if (ch == 'E') {
                    if (exit != null) throw new IOException("Maze has more than one E.");
                    exit = new Position(row, col);
                }
                cells[row][col] = ch;
            }
        }

        if (start == null || exit == null) {
            throw new IOException("Maze must have exactly one S and one E.");
        }
        return new Maze(cells, start, exit);
    }

    public int getRows() { return cells.length; }
    public int getCols() { return cells[0].length; }
    public Position getStart() { return start; }
    public Position getExit() { return exit; }

    public boolean isOpen(int row, int col) {
        return row >= 0 && row < getRows() && col >= 0 && col < getCols()
                && cells[row][col] != '#';
    }

    public char getCell(int row, int col) { return cells[row][col]; }
    public int getBoundsRow(){
        return cells.length;
    }
    public int getBoundsCol(){
        return cells[0].length;
    }
}
