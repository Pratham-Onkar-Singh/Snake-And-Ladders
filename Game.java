
import java.util.List;
import java.util.Scanner;

public class Game {
  private final  Integer totalPlayers;
  private final  List<Player> players;
  // private Integer currPlayerIdx;

  private final Integer boardSize;
  private final Board board;
  
  private Integer playersWon;

  public Game(List<Player> players, Board board) {
    // this.totalPlayers = 2;
    // this.players = new ArrayList<>();
    // this.players.add(new Player("p1"));
    // this.players.add(new Player("p2"));
    // this.currPlayerIdx = 0;
    this.players = players;
    this.totalPlayers = players.size();

    // this.boardSize = 10;
    // this.board = new Board(boardSize);
    this.board = board;
    this.boardSize = board.size;

    this.playersWon = 0;
  }

  public void start() {
    // working on 
    // this.board.build();
    Scanner sc = new Scanner(System.in);

    // run game until only 1 player remains:
    while (playersWon < (totalPlayers - 1)) {
      for (Player player: players) {
        // break if game is over:
        if(playersWon >= (totalPlayers - 1)) break;

        // continue if player has won already
        if(player.getHasWon()) continue;

        // display the board(not working currently as expected):
        // board.display();

        System.out.println(player.getname() + "'s turn");
        System.out.println("Press ENTER to roll a dice");

        sc.nextLine();

        Integer currRolled = Dice.roll();
        System.out.println("Dice rolled " + currRolled);
        
        // make the player move:
        makeTurn(player, currRolled);

        
        for (int i = 0; i < players.size(); i++) {
          Player currPlayer = players.get(i);
          System.out.println(currPlayer.getname() + " is on " + currPlayer.getPosition());
        }
        
        System.out.println();
        if(player.getHasWon()) {
          playersWon++;
          System.out.println(player.getname() + " Won");
        }

        System.out.println();
        System.out.println();
        // currPlayerIdx = currPlayerIdx == 1 ? 0 : 1;
      }
    }
    sc.close();
  }

  private void makeTurn(Player player, Integer rolled) {
    // board.changePlayerPosition(currPlayer, rolled);
    player.setPosition(player.getPosition() + rolled);
    if(player.getPosition() >= (boardSize * boardSize)) {
      player.setPosition(boardSize * boardSize);
      player.setHasWon(true);
    }
  }

  // public void addPlayer
}
