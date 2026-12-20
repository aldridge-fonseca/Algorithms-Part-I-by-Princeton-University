import java.util.ArrayList;
import java.util.List;

public class PuzzleRegression {
    private static List<Board> collect(Iterable<Board> boards) {
        List<Board> result = new ArrayList<>();
        for (Board board : boards) result.add(board);
        return result;
    }

    public static void main(String[] args) {
        Board start = new Board(new int[][] {{1, 2, 3}, {4, 0, 6}, {7, 5, 8}});
        Board middle = new Board(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 0, 8}});
        Board goal = new Board(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 0}});
        List<Board> neighbors = collect(start.neighbors());
        List<Board> adjacent = List.of(
            middle,
            new Board(new int[][] {{1, 0, 3}, {4, 2, 6}, {7, 5, 8}}),
            new Board(new int[][] {{1, 2, 3}, {0, 4, 6}, {7, 5, 8}}),
            new Board(new int[][] {{1, 2, 3}, {4, 6, 0}, {7, 5, 8}})
        );
        if (neighbors.size() != 4 || !neighbors.containsAll(adjacent))
            throw new AssertionError("Expected four adjacent moves from the center");
        if (collect(goal.neighbors()).size() != 2)
            throw new AssertionError("Expected two moves from a corner");

        Solver solved = new Solver(goal);
        if (solved.moves() != 0 || !collect(solved.solution()).equals(List.of(goal)))
            throw new AssertionError("A solved puzzle should require no moves");

        Solver solver = new Solver(start);
        List<Board> expected = List.of(start, middle, goal);
        for (int i = 0; i < 2; i++) {
            if (!solver.isSolvable() || solver.moves() != 2 || !collect(solver.solution()).equals(expected))
                throw new AssertionError("Expected the same two-move solution on every read");
        }
        Solver impossible = new Solver(new Board(new int[][] {{2, 1}, {3, 0}}));
        if (impossible.isSolvable() || impossible.moves() != -1 || impossible.solution() != null)
            throw new AssertionError("Swapping a single pair should make the puzzle unsolvable");
    }
}
