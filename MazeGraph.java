import java.io.IOException;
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

    private void buildGraph() throws IOException{

        // TODO 1 (3 pts): Create one graph vertex for EVERY open cell,
        // including S and E. Add edges to open orthogonal neighbors
        // (RIGHT, DOWN, LEFT, UP). Do not include walls or diagonals.
        //
        // Hint: loop through each maze row/column. For each open cell,
        // create a Position and ArrayList<Position> of neighbors.
        // DR and DC are provided to help test each direction.
        // Put the result into adjacency using adjacency.put(...).
        maze.load("Data/maze_branches.txt");
        int row = maze.getBoundsRow();
        int col = maze.getBoundsCol();
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                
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
