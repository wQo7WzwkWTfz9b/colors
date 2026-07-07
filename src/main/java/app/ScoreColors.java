package app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

public class ScoreColors {

  public static void main(String[] args) throws IOException {
    ScoreColors s = new ScoreColors();
//    s.x();
//    s.showAngles();
    s.sortColors();
  }
  
  // size 2: 6
  // size 3: 22
  // size 4: 57, 45
  // size 5: 111, 
  // size 6: 201
  // size 7: 318
  // size 8: 471

  private void sortColors() throws IOException {
    final int size = 4;
    final int m = size - 1;
    List<SortablePoint> spoints = new ArrayList<>();
    SortedMap<Integer, List<Point>> layers = new TreeMap<>();
    for (int x = 0; x < size; x++) {
      for (int y = 0; y < size; y++) {
        for (int z = 0; z < size; z++) {
          Point p = Point.of(x, y, z);
          if (p.eq(0, 0, 0) || p.eq(m, m, m)) { // B&W
            // ignore; full black or full white
          } else if (p.eq(m, 0, 0) || p.eq(0, m, 0) || p.eq(0, 0, m)) {
            spoints.add(SortablePoint.of(p, 1, m));
          } else if (p.eq(m, m, 0) || p.eq(0, m, m) || p.eq(m, 0, m)) {
            spoints.add(SortablePoint.of(p, 2, m));
          } else if (p.x + p.y + p.z < 0.34 * m * 3) {
            // ignore; too dark
//          } else if (p.x == p.y && p.y == p.z) {
//            // ignore; greyscale
          } else {
            int l = p.layer();
            List<Point> layer = layers.get(l);
            if (layer == null) {
              layer = new ArrayList<>();
              layers.put(l, layer);
            }
            layer.add(p);
          }
        }
      }
    }
    System.out.println("spoints:" + spoints.size());

    if (!layers.isEmpty()) {
      int min = Collections.min(layers.keySet());
      int max = Collections.max(layers.keySet());
      Seq seq = Seq.of(3);
      consume(min, max, seq, layers, spoints, m);
    }

    System.out.println("spoints:" + spoints.size());

    Collections.sort(spoints);

    for (SortablePoint s : spoints) {
      System.out.println("- " + s);
    }

    StringBuilder h = new StringBuilder();
    h.append("<html><body>");
    h.append("<table>\n");

    int n = 1;
    for (SortablePoint s : spoints) {
      h.append("<tr><td style='background-color: " + s.asRGB() + "'>" + n + ": " + s.asRGB() + "</td></tr>\n");
      n++;
    }

    h.append("</table>");
    h.append("</body></html>");

    Utl.save(h.toString(), "t.html");

  }

  private void consume(int min, int max, Seq seq, SortedMap<Integer, List<Point>> layers, List<SortablePoint> spoints,
      int m) {
    if (min > max) {
      return;
    }

    int current = (min + max) / 2;
    List<Point> layer = layers.get(current);

    if (!layer.isEmpty()) { // consume
      int tier = seq.next();
      for (Point p : layer) {
        spoints.add(SortablePoint.of(p, tier, m));
      }
    }

    consume(min, current - 1, seq, layers, spoints, m);
    consume(current + 1, max, seq, layers, spoints, m);
  }

  private void x() {
    Point[] colors = { Point.of(1, 0, 0), Point.of(0, 1, 0), Point.of(0, 0, 1), Point.of(1, 1, 1) };
    for (Point p : colors) {
      Point r1 = ZROT45.apply(p);
      System.out.printf("%s -> Z45 %s", p, r1);
      Point r = XROT_T.apply(r1);
      System.out.printf(" -> XT %s\n", r);
    }
  }

  private void showAngles() {
    Point[] colors = { Point.of(1, 0, 0), Point.of(0, 1, 0), Point.of(0, 0, 1), Point.of(1, 1, 1), Point.of(-1, 1, 1),
        Point.of(-1, -1, 1), Point.of(-1, 0, 0) };
    for (Point p : colors) {
//      System.out.printf("%s -> %.4f\n", p, p.angle());
    }
  }

  private static final Tx XROT90 = Tx.rotateXDegrees(90);
  private static final Tx YROT90 = Tx.rotateYDegrees(90);
  private static final Tx ZROT90 = Tx.rotateZDegrees(90);

  private static final Tx ZROT45 = Tx.rotateZDegrees(45);
  private static final Tx XROT_T = Tx.rotateXDegrees(54.735610317);

}
