package Strategy;

import Model.Board;
import Model.Symbol;

import java.util.HashMap;
import java.util.Map;

public class RowColDiaWiningStrategy implements WiningStrategy {
    private final int size;
    private final Map<Symbol, int[]> rowCounts = new HashMap<>();
    private final Map<Symbol, int[]> colCounts = new HashMap<>();
    private final Map<Symbol, Integer> diagonalCount = new HashMap<>();
    private final Map<Symbol, Integer> antiDiagonalCounts = new HashMap<>();

    public RowColDiaWiningStrategy(int size) {
        this.size = size;

    }

    public boolean checkWin(Board board, int r, int c, Symbol symbol) {

        if (!rowCounts.containsKey(symbol))
            rowCounts.put(symbol, new int[size]);
        if (!colCounts.containsKey(symbol))
            colCounts.put(symbol, new int[size]);

        int[] rows = rowCounts.get(symbol);
        int[] cols = colCounts.get(symbol);
        rows[r]++;
        cols[c]++;
        if (rows[r] == size) return true;
        if (cols[c] == size) return true;

        if (r == c) {
            if (!diagonalCount.containsKey(symbol))
                diagonalCount.put(symbol, 1);
            else
                diagonalCount.put(symbol, diagonalCount.get(symbol) + 1);
        }
        if (diagonalCount.containsKey(symbol) && diagonalCount.get(symbol) == size)
            return true;
        if (r + c == size - 1) {
            if (!antiDiagonalCounts.containsKey(symbol))
                antiDiagonalCounts.put(symbol, 1);
            else
                antiDiagonalCounts.put(symbol, diagonalCount.get(symbol) + 1);

        }
        if (antiDiagonalCounts.containsKey(symbol) &&  antiDiagonalCounts.get(symbol) == size) return true;

        return false;
    }
}
