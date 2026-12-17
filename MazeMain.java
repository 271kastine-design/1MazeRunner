import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

/** PROVIDED. Loads a text maze, builds a graph, and displays DFS/BFS results. */
public final class MazeMain {
    public static void main(String[] args) {
        if (args.length > 0) {
            runMaze(args[0]);
            return;
        }

        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("Hi! Welcome to the Maze Runner main menu");
            System.out.println("Type '0' to exit the app");
            System.out.println("Type '1' to test pre-made mazes");
            System.out.println("Type '2' to create your own maze");

            String choice = scan.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            } else if (choice.equals("1")) {
                preMadeMazeMenu(scan);
            } else if (choice.equals("2")) {
                createMaze(scan);
            } else {
                System.out.println("Invalid response. Please choose 0, 1, or 2.");
            }
            System.out.println();
        }

        scan.close();
    }

    private static void preMadeMazeMenu(Scanner scan) {
        while (true) {
            System.out.println("We currently have 5 maze options:");
            System.out.println("'0' return to the main menu");
            System.out.println("'1' branches");
            System.out.println("'2' corridor");
            System.out.println("'3' no path");
            System.out.println("'4' obstacles");
            System.out.println("'5' open");

            String choice = scan.nextLine().trim();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    runMaze("Data/maze_branches.txt");
                    break;
                case "2":
                    runMaze("Data/maze_corridor.txt");
                    break;
                case "3":
                    runMaze("Data/maze_no_path.txt");
                    break;
                case "4":
                    runMaze("Data/maze_obstacles.txt");
                    break;
                case "5":
                    runMaze("Data/maze_open.txt");
                    break;
                default:
                    System.out.println("Invalid response. Please choose 0 through 5.");
            }
            System.out.println();
        }
    }

    private static void createMaze(Scanner s) {
        final int rows = 6;
        final int columns = 10;

        System.out.println("Welcome to the maze builder!");
        System.out.println("Type # to create a wall (walls are optional)");
        System.out.println("Type . to create a walkable space");
        System.out.println("Type S for the start (only 1 allowed)");
        System.out.println("Type E for the exit (only 1 allowed)");
        System.out.println("The maze will be " + rows + " rows tall and "
                + columns + " columns wide (" + rows + " x " + columns + ").");

        while (true) {
            char[][] cells = new char[rows][columns];
            int startCount = 0;
            int exitCount = 0;
            boolean validCharacters = true;

            for (int row = 0; row < rows; row++) {
                System.out.print("Row " + (row + 1) + ": ");
                String line = s.nextLine().trim();

                if (line.length() != columns) {
                    System.out.println("That row must contain exactly "
                            + columns + " characters.");
                    validCharacters = false;
                    break;
                }

                for (int col = 0; col < columns; col++) {
                    char character = line.charAt(col);
                    if (character != '#'
                            && character != '.'
                            && character != 'S'
                            && character != 'E') {
                        System.out.println("Invalid character: " + character);
                        validCharacters = false;
                        break;
                    }
                    if (character == 'S') startCount++;
                    if (character == 'E') exitCount++;
                    cells[row][col] = character;
                }

                if (!validCharacters) break;
            }

            if (!validCharacters) {
                System.out.println("Please enter the maze again.");
                continue;
            }

            if (startCount != 1 || exitCount != 1) {
                System.out.println("The maze must contain exactly one S and one E.");
                System.out.println("Please enter the maze again.");
                continue;
            }

            StringBuilder mazeText = new StringBuilder();
            for (char[] row : cells) {
                mazeText.append(row).append(System.lineSeparator());
            }

            try {
                Path customMaze = Paths.get("Data", "custom_maze.txt");
                Files.createDirectories(customMaze.getParent());
                Files.writeString(customMaze, mazeText.toString(), StandardCharsets.UTF_8);
                System.out.println("Maze saved to " + customMaze);
                runMaze(customMaze.toString());
            } catch (IOException e) {
                System.out.println("Could not save the maze: " + e.getMessage());
            }
            return;
        }
    }

    private static void runMaze(String filename) {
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
