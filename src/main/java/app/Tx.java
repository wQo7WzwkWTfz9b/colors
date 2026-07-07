package app;

public class Tx {

  private final TxLine l1;
  private final TxLine l2;
  private final TxLine l3;

  public static Tx rotateX(double radians) {
    return Tx.of( //
        1, 0, 0, //
        0, Math.cos(radians), -Math.sin(radians), //
        0, Math.sin(radians), Math.cos(radians));
  }

  public static Tx rotateXDegrees(double degrees) {
    double radians = degrees / 180.0 * Math.PI;
    return Tx.rotateX(radians);
  }

  public static Tx rotateY(double radians) {
    return Tx.of( //
        Math.cos(radians), 0, Math.sin(radians), //
        0, 1, 0, //
        -Math.sin(radians), 0, Math.cos(radians));
  }

  public static Tx rotateYDegrees(double degrees) {
    double radians = degrees / 180.0 * Math.PI;
    return Tx.rotateY(radians);
  }

  public static Tx rotateZ(double radians) {
    return Tx.of( //
        Math.cos(radians), -Math.sin(radians), 0, //
        Math.sin(radians), Math.cos(radians), 0, //
        0, 0, 1);
  }

  public static Tx rotateZDegrees(double degrees) {
    double radians = degrees / 180.0 * Math.PI;
    return Tx.rotateZ(radians);
  }

  private Tx(TxLine l1, TxLine l2, TxLine l3) {
    this.l1 = l1;
    this.l2 = l2;
    this.l3 = l3;
  }

  public static Tx of(double x1, double y1, double z1, double x2, double y2, double z2, double x3, double y3,
      double z3) {
    TxLine l1 = TxLine.of(x1, y1, z1);
    TxLine l2 = TxLine.of(x2, y2, z2);
    TxLine l3 = TxLine.of(x3, y3, z3);
    return new Tx(l1, l2, l3);
  }

  public Point apply(Point p) {
    double x = this.l1.apply(p);
    double y = this.l2.apply(p);
    double z = this.l3.apply(p);
    return Point.of(x, y, z);
  }

  public static class TxLine {

    private final double k1;
    private final double k2;
    private final double k3;

    private TxLine(double k1, double k2, double k3) {
      this.k1 = k1;
      this.k2 = k2;
      this.k3 = k3;
    }

    public static TxLine of(double k1, double k2, double k3) {
      return new TxLine(k1, k2, k3);
    }

    public double apply(Point p) {
      return k1 * p.x + k2 * p.y + k3 * p.z;
    }

  }

}
