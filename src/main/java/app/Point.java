package app;

public class Point {

  protected static final double PRE = 0.001;

  public final double x;
  public final double y;
  public final double z;

  protected Point(double x, double y, double z) {
    this.x = x;
    this.y = y;
    this.z = z;
  }

  public static Point of(double x, double y, double z) {
    return new Point(x, y, z);
  }

  public boolean eq(double x, double y, double z) {
    return this.x == x && this.y == y && this.z == z;
  }

  public boolean eqp(double x, double y, double z) {
    return Math.abs(this.x - x) < PRE && Math.abs(this.y - y) < PRE && Math.abs(this.z - z) < PRE;
  }

  public int layer() {
    return (int) Math.round(x + y + z);
  }

  public String toString() {
    return String.format("(%.4f, %.4f, %.4f)", x, y, z);
  }

}
