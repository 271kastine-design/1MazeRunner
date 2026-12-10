import java.io.IOException;

/** PROVIDED. Loads a text maze, builds a graph, and displays DFS/BFS results. */
public final class MazeMain {
    public static void main(String[] args) {
        String filename = args.length > 0 ? args[0] : "data/maze_branches.txt";
        try {
            Maze maze = Maze.load(filename);
            MazeGraph graph = new MazeGraph(maze);

            System.out.println("MAZE RUNNER");
            System.out.println("Maze file: " + filename);
            System.out.println("S = start, E = exit, # = wall, . = open, * = path");
            System.out.println("Graph vertices (walkable cells): " + graph.vertexCount());
            System.out.println();
            MazePrinter.printMaze(maze, System.out);
            System.out.println();

            SearchResult dfs = MazeSolver.dfs(graph, maze.getStart(), maze.getExit());
            SearchResult bfs = MazeSolver.bfs(graph, maze.getStart(), maze.getExit());
            MazePrinter.printResult("DFS / Stack", maze, dfs, System.out);
            MazePrinter.printResult("BFS / Queue", maze, bfs, System.out);

            if (dfs.found() && bfs.found()) {
                System.out.println("Comparison: BFS used " + bfs.getSteps()
                        + " moves; DFS used " + dfs.getSteps() + " moves.");
            }
        } catch (IOException e) {
            System.err.println("Could not load maze: " + e.getMessage());
        }
    }
}
