package app;

public class Seq {

  private int next;

  private Seq(int next) {
    this.next = next;
  }

  public static Seq of(int next) {
    return new Seq(next);
  }

  public int next() {
    return this.next++;
  }

}
