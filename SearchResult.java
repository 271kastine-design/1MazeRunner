import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** PROVIDED. One search's path and how many vertices it examined. */
public final class SearchResult {
    private final List<Position> path;
    private final int exploredCount;

    public SearchResult(List<Position> path, int exploredCount) {
        this.path = Collections.unmodifiableList(new ArrayList<>(path));
        this.exploredCount = exploredCount;
    }

    public boolean found() { return !path.isEmpty(); }
    public List<Position> getPath() { return path; }
    public int getExploredCount() { return exploredCount; }
    /** Number of MOVES, not number of cells in the path. */
    public int getSteps() { return found() ? path.size() - 1 : -1; }
}
