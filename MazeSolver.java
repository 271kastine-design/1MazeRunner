import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

/** Student work: implement DFS, BFS, and predecessor-based path reconstruction. */
public final class MazeSolver {
    private MazeSolver() { } // utility class

    /** Use a STACK. A DFS path is valid but need not be shortest. */
    public static SearchResult dfs(MazeGraph graph, Position start, Position exit) {
        Stack<Position> frontier = new Stack<>();
        Set<Position> discovered = new HashSet<>();
        Map<Position, Position> parent = new HashMap<>();
        int explored = 0;
        // TODO 2 (5 pts): Push the start; process one position at a time.
        // Track discovered positions to avoid loops; store the parent
        // of each newly discovered neighbor so its path can be rebuilt.
        // Increment explored when you REMOVE a vertex from the stack.
        // Stop when the exit is removed. Return a SearchResult containing
        // reconstructPath(parent, start, exit) and explored.
        //
        // Neighbor order is RIGHT, DOWN, LEFT, UP. A stack reverses
        // processing order: iterate the neighbors backwards if you want
        // RIGHT to be explored before DOWN.
        discovered.add(start);
        frontier.push(start);
        parent.put(start, start);

        while (!frontier.isEmpty()) {
            Position current = frontier.pop();
            explored++;

            if (current.equals(exit)) {
                break;
            }

            List<Position> neighbors = graph.neighbors(current);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                Position neighbor = neighbors.get(i);
                if (discovered.add(neighbor)) {
                    parent.put(neighbor, current);
                    frontier.push(neighbor);
                }
            }
        }

        return new SearchResult(reconstructPath(parent, start, exit), explored);
    }

    /** Use a QUEUE. BFS must find a SHORTEST path in this unweighted maze. */
    public static SearchResult bfs(MazeGraph graph, Position start, Position exit) {
        int explored = 0;
        Queue<Position> frontier = new ArrayDeque<>();
        Set<Position> discovered = new HashSet<>();
        Map<Position, Position> parent = new HashMap<>();
        discovered.add(start);
        frontier.add(start);
        parent.put(start, start);

        while (!frontier.isEmpty()) {
            Position current = frontier.remove();
            explored++;

            if (current.equals(exit)) {
                break;
            }

            List<Position> neighbors = graph.neighbors(current);
            for (Position neighbor : neighbors) {
                if (discovered.add(neighbor)) {
                    parent.put(neighbor, current);
                    frontier.add(neighbor);
                }
            }
        }

        return new SearchResult(reconstructPath(parent, start, exit), explored);
    }

    /** Recover start -> exit using the parent links created by a search. */
    private static List<Position> reconstructPath(
        Map<Position, Position> parent, Position start, Position exit) {
        List<Position> path = new ArrayList<>();
        Set<Position> visited = new HashSet<>();
        Position current = exit;

        while (current != null && visited.add(current)) {
            path.add(current);
            if (current.equals(start)) {
                Collections.reverse(path);
                return path;
            }
            current = parent.get(current);
        }

        return Collections.emptyList();
    }
}
