package app;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Utl {

  public static void save(String content, String fileName) throws IOException {
    try (FileWriter w = new FileWriter(new File(fileName))) {
      w.write(content);
    }

  }

}
