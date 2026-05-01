package singleton_pattern;

public class Main {
  public static void main(String[] args) {
    Thread thread1 = new Thread(() -> {
      Logger logger = Logger.getInstance();
      logger.log();
    });

    Thread thread2 = new Thread(() -> {
      Logger logger = Logger.getInstance();
      logger.log();
    });

    thread1.start();
    thread2.start();
  }
}