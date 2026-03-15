
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    // Board board = new Board();

    // board.build();
    // board.display();
    Scanner sc = new Scanner(System.in);

    System.out.println("How many players do you u want?");
    Integer totalPlayers = sc.nextInt();
    sc.nextLine();

    List<Player> players = new ArrayList<>();

    System.out.println("Now type name of each player and press ENTER: ");

    for (int i = 1; i <= totalPlayers; i++) {
      System.out.println("Enter player-" + i + "'s name: ");
      String name = sc.nextLine();
      Player player = new Player(name);

      players.add(player);
    }

    System.out.println("What size of board do you want to play on: ");
    Integer boardSize = sc.nextInt();
    sc.nextLine();

    Board board = new Board(boardSize);
    Game game = new Game(players, board);
    game.start();

    System.out.println("""
                       
                       
                       GAME ENDED""");
  }
}
