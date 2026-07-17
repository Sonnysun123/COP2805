import java.util.*;

public class Main {
  public static void main(String[] args) {
    ExampleThread exampleThread = new ExampleThread();
    exampleThread.start();
    for (int i = 0; i < 250000; i++) {
            exampleThread.x++;
      try {
        exampleThread.join();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
       
    } 
        System.out.println(exampleThread.x);
  }
}

class ExampleThread extends Thread {
  public int x;
  @Override
  public void run() {
    for (int i = 0; i < 250000; i++) {
            x++;
        }
  }
}
