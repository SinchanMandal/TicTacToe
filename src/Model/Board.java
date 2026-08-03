package Model;

public class Board {
    private final int size;
    private final Cell[][] grid;
    private int filledCells = 0;

    public Board(int size) {
        this.size = size;
        this.grid = new Cell[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = new Cell(r, c);
            }
        }
    }

    public boolean isValid(int r, int c) {
        return (r >= 0 && c >= 0 && r < size && c < size && grid[r][c].isEmpty());

    }

    public boolean place(int r, int c, Symbol symbol) {
        if (!grid[r][c].isEmpty()) return false;
        grid[r][c].setSymbol(symbol);
        filledCells++;
        return true;
    }

    public boolean isFull() {
        return filledCells == size * size;
    }

    public int getFilledCells() {
        return filledCells;
    }

    public void printCells() {
        for (int r = 0; r < size; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < size; c++) {
                if (grid[r][c].isEmpty())
                    sb.append(".");
                else
                    sb.append(grid[r][c]);
                if (c < size - 1)
                    sb.append("|");
            }
            System.out.println(" " + sb);
        }
        System.out.println();

    }
}
