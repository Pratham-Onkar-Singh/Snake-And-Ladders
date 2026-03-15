
import java.util.ArrayList;

public class Board {
  private final ArrayList<ArrayList<String>> board;
  public Integer size;

  public Board(Integer size) {
    this.board = new ArrayList<>();
    this.size = size;
  }

  public void build() {
    Boolean flag = false;
    for (int i = 0; i < 10; i++) {
      ArrayList<String> boardRow = new ArrayList<>();
      if(!flag) {
        // System.out.println("startight");
        for (int j = 1; j <= 10; j++) {
          int currNum = (i * (this.size)) + j;
          String currSquare = Integer.toString(currNum); 
          boardRow.add(currSquare);
        }
      } else {
        // System.out.println("ulta");
        for (int j = 10; j >= 1; j--) {
          int currNum = (i * (this.size)) + j;
          String currSquare = Integer.toString(currNum); 
          boardRow.add(currSquare);
        }
      }
      flag = !flag;
      // // flag = flag ? false : true;
      // if(flag = true) { flag = false; }
      // else { flag = true; }
      this.board.add(boardRow);
    }
  }

  public void display() {
    for (int i = 9; i >= 0; i--) {
      if(i != 9) { System.out.print(" "); }
      for (int j = 0; j < 10; j++) {
        System.out.print(this.board.get(i).get(j) + " ");
        if(i == 0) {
          System.out.print(" ");
        }

      }
      System.out.println();
      // System.out.println();
    }
  }

  public void changePlayerPosition(Player player, Integer rolled) {
    Integer prevPos = player.getPosition();
    Integer prevRow = (prevPos / this.size); 
    Integer prevCol = prevPos % this.size;

    this.board.get(prevRow).set(prevCol, Integer.toString(prevPos));
    
    if(prevPos + rolled >= 100) {
      player.setPosition(100);  
    } else {
      player.setPosition(player.getPosition() + rolled);
    }
    Integer pos = player.getPosition();
    Integer row = (pos / this.size); 
    Integer col = pos % this.size;

    System.out.println("pos: " + pos + " row: " + row + " col: " + col);

    if(row % 2 == 0) {
      this.board.get(row).set(col, player.getname());
    } else {
      this.board.get(row).set((this.size - col - 1), player.getname());
    }
  }
  
}
