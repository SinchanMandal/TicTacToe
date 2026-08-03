package Strategy;

import Model.Board;
import Model.Symbol;

public interface WiningStrategy {
    boolean checkWin(Board board, int r, int c, Symbol symbol);
}
