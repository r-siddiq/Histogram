public class Driver {

  public static void main(String[] args) {
    Histogram histogram = new Histogram();
    histogram.read();
    histogram.sort();
    histogram.display();
  }

}
