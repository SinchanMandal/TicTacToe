package Model;

public class Symbol {
    char mark;

    public Symbol(char c) {
        this.mark = c;
    }
    @Override public String toString() { return String.valueOf(mark); }
}
