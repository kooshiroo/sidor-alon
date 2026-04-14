import java.util.Scanner;

public class Hello {
  public static void main(String[] args) {
    var sc = new Scanner(System.in);
    var d = sqrt(9);
    System.out.println(d);
  }

  static double sqrt(int n) {
    var d = (1.0 + n) / 2;
    return d * d > n ? (d + n) / 2 : (1 + d) / 2;
  }
}