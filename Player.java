public class Player {
  private final String name;
  private Integer position;
  // private final String symbol;
  private Boolean hasWon;


  public Player(String name) {
    this.name = name;
    // this.symbol = name.charAt(0) + name.charAt(1) + "";
    this.position = 0;
    this.hasWon = false;
  }

  public String getname() { return this.name; }
  
  // public String getSymbol() { return this.symbol; }

  public void setPosition(Integer pos) { this.position = pos; }

  public Integer getPosition() { return this.position; }

  public void setHasWon(Boolean hasWon) { this.hasWon = hasWon; }

  public Boolean getHasWon() { return this.hasWon; }
}
