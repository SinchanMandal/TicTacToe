package Model;

public class Cell {
    private final int row;
    private final int col;
    private Symbol symbol;


    public Cell(int row, int col) {
        this.row = row;
        this.col = col;

    }

    public void setSymbol(Symbol s) {
        this.symbol = s;
    }

    public Symbol getSymbol() {
        return symbol;
    }


    public int getCol() {
        return col;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    public int getRow() {
        return row;
    }

    public boolean isEmpty() {
        return symbol == null;
    }

    @Override
    public String toString() {
        return symbol == null ? "." : symbol.
                toString();
    }
}
