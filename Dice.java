public class Dice {
  public Dice() {}

  public static Integer roll() {
    int min = 1;
    int max = 6;
    int randomNumberInRange = (int)(Math.random() * (max - min + 1) + min); 

    return randomNumberInRange;
  }
}
