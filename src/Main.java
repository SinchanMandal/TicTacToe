import Model.GameState;
import Model.Player;
import Model.Symbol;
import Play.Game;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Player alice = new Player("Alice", new Symbol('X'));
    Player bob = new Player("Bob", new Symbol('O'));

    System.out.println("=== 3×3 game ===");
    Game game = new Game(3, Arrays.asList(alice, bob));

    // X wins on the top row.
    game.move(0, 0); // X
    game.move(1, 0); // O
    game.move(0, 1); // X
    game.move(1, 1); // O
    game.move(0, 2); // X → completes top row
    game.print();

    if (game.getState() == GameState.WIN)
        System.out.println("🏆 Winner: " + game.getWinner());
    else if (game.getState() == GameState.DRAW)
        System.out.println("🤝 Draw");

    System.out.println("\n=== Illegal move + same classes on a 4×4 board ===");
    Game big = new Game(4, Arrays.asList(alice, bob));
    big.move(0, 0);   // X
    big.move(0, 0);   // O tries an occupied cell → rejected, O retries
    big.move(1, 1);   // O
    big.print();
    System.out.println("State: " + big.getState());
}
