package singleton_pattern;

import static java.util.UUID.randomUUID;

public class Logger {
  private static Logger instance;
  private String name;

  private Logger(String name) {
    this.name = name;
  }

  public static Logger getInstance() {
    if (instance == null) {
      synchronized (Logger.class) {
        if (instance == null) {
          instance = new Logger(randomUUID().toString());
        }
      }
    }
    return instance;
  }

  public void log() {
    System.out.println("[" + name + "] " + "Log message");
  }
}
