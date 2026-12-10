import java.io.PrintStream;
import java.util.List;

/** PROVIDED. Console renderer: overlays a discovered route with * symbols. */
public final class MazePrinter {
    private MazePrinter() { }

    public static void printMaze(Maze maze, PrintStream out) {
        for (int r = 0; r < maze.getRows(); r++) {
            for (int c = 0; c < maze.getCols(); c++) out.print(maze.getCell(r, c));
            out.println();
        }
    }

    public static void printResult(String label, Maze maze, SearchResult result, PrintStream out) {
        out.println("=== " + label + " ===");
        out.println("Vertices explored: " + result.getExploredCount());
        if (!result.found()) {
            out.println("No path found.");
            out.println();
            return;
        }
        out.println("Path length: " + result.getSteps() + " moves");
        char[][] picture = new char[maze.getRows()][maze.getCols()];
        for (int r = 0; r < maze.getRows(); r++) {
            for (int c = 0; c < maze.getCols(); c++) picture[r][c] = maze.getCell(r, c);
        }
        List<Position> path = result.getPath();
        for (Position position : path) {
            int r = position.getRow(), c = position.getCol();
            if (picture[r][c] == '.') picture[r][c] = '*';
        }
        for (char[] row : picture) out.println(new String(row));
        out.println();
    }
}
