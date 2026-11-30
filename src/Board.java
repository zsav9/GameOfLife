import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int rows, columns;
    private boolean[][] grid;
    private int generation;

    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        clear();
    }

    public int getRows() {
        return rows;
    }
    public int getColumns() {
        return columns;
    }
    public int getGeneration() {
        return generation;
    }
    public boolean isAlive(int r, int c) {
        return grid[r][c];
    }
    public void setCell(int r, int c, boolean alive) {
        grid[r][c] = alive;
    }

    public void clear() {
        grid = new boolean[rows][columns];
        generation = 0;
    }

    public void nextGeneration() {
        boolean[][] next = new boolean[rows][columns];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                int n = countNeighbors(r, c);
                next[r][c] = n == 3 || (n == 2 && grid[r][c]);
            }
        }
        grid = next;
        generation++;
    }

    private int countNeighbors(int r, int c) {
        int total = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                if (grid[(r + dr + rows) % rows][(c + dc + columns) % columns]) total++;
            }
        }
        return total;
    }
    public void save(Path file) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(String.valueOf(generation));
        for (boolean[] row : grid) {
            StringBuilder sb = new StringBuilder();
            for (boolean alive : row) sb.append(alive ? 'O' : '.');
            lines.add(sb.toString());
        }
        Files.write(file, lines);
    }

    public void load(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file);
        if (lines.size() != rows + 1) throw new IOException("Invalid number of lines.");

        int newGeneration;
        try {
            newGeneration = Integer.parseInt(lines.get(0).trim());
        } catch (NumberFormatException e) {
            throw new IOException("Invalid gen.");
        }
        if (newGeneration < 0) throw new IOException("Invalid gen.");

        boolean[][] newGrid = new boolean[rows][columns];
        for (int r = 0; r < rows; r++) {
            String line = lines.get(r + 1);
            if (!line.matches("[O.]{" + columns + "}")) {
                throw new IOException("Invalid line: " + (r + 2));
            }
            for (int c = 0; c < columns; c++) newGrid[r][c] = line.charAt(c) == 'O';
        }
        grid = newGrid;
        generation = newGeneration;
    }
}