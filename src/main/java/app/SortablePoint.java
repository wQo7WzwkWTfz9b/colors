package app;

public class SortablePoint extends Point implements Comparable<SortablePoint> {

  private int tier;
  private double theta;
  private int max;

  protected SortablePoint(Point p, int tier, int max) {
    super(p.x, p.y, p.z);
    this.tier = tier;
    this.theta = theta();
    this.max = max;
  }

  public static SortablePoint of(Point p, int tier, int max) {
    return new SortablePoint(p, tier, max);
  }

  private static final Tx ZROT45 = Tx.rotateZDegrees(45);
  private static final Tx XROT_T = Tx.rotateXDegrees(54.735610317);

  public double theta() {
    Point r1 = ZROT45.apply(this);
    Point r = XROT_T.apply(r1);

    if (Math.abs(r.x) + Math.abs(r.y) < Point.PRE) {
      return Math.PI + 1;
    }
    return Math.atan2(r.y, r.x);
  }

  @Override
  public int compareTo(SortablePoint o) {
    if (o == null) {
      return 1;
    }
    int c = Integer.compare(this.tier, o.tier);
    if (c != 0)
      return c;
    return Double.compare(this.theta, o.theta);
  }

  public String asRGB() {
    StringBuilder sb = new StringBuilder("#");
    int r = (int) Math.floor(x / max * 255);
    sb.append(String.format("%02x", r));

    int g = (int) Math.floor(y / max * 255);
    sb.append(String.format("%02x", g));

    int b = (int) Math.floor(z / max * 255);
    sb.append(String.format("%02x", b));

    return sb.toString();
  }

  public String toString() {
    return super.toString() + " tier=" + this.tier + " theta=" + theta + " RGB:" + this.asRGB();
  }

}
