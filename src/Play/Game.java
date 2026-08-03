package Play;

import Model.Board;
import Model.GameState;
import Model.Player;
import Strategy.RowColDiaWiningStrategy;
import Strategy.WiningStrategy;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Game {
    private final Board board;
    private final Deque<Player> players = new ArrayDeque<>();
    private final WiningStrategy strategy;
    private GameState state = GameState.IN_PROGRESS;
    private Player winner;

    public Game(int size, List<Player> playerList) {
        this.board = new Board(size);
        this.players.addAll(playerList);
        this.strategy = new RowColDiaWiningStrategy(size);
    }

    /**
     * Play the current player's move at (r,c). Returns the new game state.
     */
    public GameState move(int r, int c) {
        if (state != GameState.IN_PROGRESS) {
            System.out.println("✗ Game is over.");
            return state;
        }

        Player current = players.peekFirst();
        if (!board.place(r, c, current.getSymbol())) {
            System.out.println("✗ Illegal move at (" + r + "," + c + ") by " + current.getName());
            return state; // same player retries; turn not consumed
        }

        System.out.println(current.getName() + " → (" + r + "," + c + ")");

        if (strategy.checkWin(board, r, c, current.getSymbol())) {
            state = GameState.WIN;
          this.winner = current;
        } else if (board.isFull()) {
            state = GameState.DRAW;
        } else {
            players.addLast(players.pollFirst()); // rotate turn
        }
        return state;
    }

    public GameState getState() {
        return state;
    }

    public Player getWinner() {
        return winner;
    }

    public void print() {
        board.printCells();
    }
}
