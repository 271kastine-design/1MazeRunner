import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Represent the maze as an adjacency-list graph. */
public final class MazeGraph {
    private final Maze maze;
    private final Map<Position, List<Position>> adjacency = new HashMap<>();

    // Neighbor order for consistency: RIGHT, DOWN, LEFT, UP.
    private static final int[] DR = {0, 1, 0, -1};
    private static final int[] DC = {1, 0, -1, 0};

    public MazeGraph(Maze maze) {
        this.maze = maze;
        buildGraph();
    }

    private void buildGraph() {
        int rowCount = maze.getBoundsRow();
        int colCount = maze.getBoundsCol();

        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                if (maze.isOpen(row, col)) {
                    Position position = new Position(row, col);
                    List<Position> neighbors = new ArrayList<>();

                    for (int direction = 0; direction < 4; direction++) {
                        int neighborRow = row + DR[direction];
                        int neighborCol = col + DC[direction];
                        if (maze.isOpen(neighborRow, neighborCol)) {
                            neighbors.add(new Position(neighborRow, neighborCol));
                        }
                    }
                    adjacency.put(position, neighbors);
                }
            }
        }
    }

    /** PROVIDED. An unmodifiable neighbor list for an open cell. */
    public List<Position> neighbors(Position position) {
        List<Position> adjacent = adjacency.get(position);
        return adjacent == null ? Collections.emptyList()
                : Collections.unmodifiableList(adjacent);
    }

    /** PROVIDED. Number of open-cell vertices in the graph. */
    public int vertexCount() {
        return adjacency.size();
    }

    public Maze getMaze() { return maze; }
}
