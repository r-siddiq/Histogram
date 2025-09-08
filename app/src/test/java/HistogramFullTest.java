import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HistogramFullTest {

  private InputStream systemInBackUp;
  Scanner next;

  private final ByteArrayInputStream[] testFiles = {
      new ByteArrayInputStream("tq1.txt".getBytes()),
      new ByteArrayInputStream("tq2.txt".getBytes()),
      new ByteArrayInputStream("tq3.txt".getBytes()),
      new ByteArrayInputStream("tq4.txt".getBytes()),
      new ByteArrayInputStream("tq5.txt".getBytes()),
      new ByteArrayInputStream("tq6.txt".getBytes())
  };

  private final ByteArrayInputStream badFileName = new ByteArrayInputStream("SirNotAppearing".getBytes());

  Histogram histogramTester;

  @BeforeAll
  static void overAllSetup() {

  }

  @BeforeEach
  void setUp() {

    systemInBackUp = System.in;
    next = new Scanner(System.in);

  }

  @AfterEach
  void tearDown() {
    System.setIn(systemInBackUp);
    histogramTester = null;
  }

  @Test
  void readFilename() {
    for (int i = 0; i < testFiles.length; i++) {
      System.setIn(testFiles[i]);
      String currentFileName = ("tq" + (i + 1) + ".txt");
      histogramTester = new Histogram();
      assertEquals(currentFileName, histogramTester.getFilename());
    }
  }

  @Test
  void getLetter() {
  }

  /**
   * This test functions and tests what I want it to test.
   * It suffers from the use of 'magic numbers' that is
   * Number that are entered with no explanation.  For this test,
   * given the test files are known entities, it is forgivable.
   */
  @Test
  void getCount() {
    System.setIn(testFiles[0]);
    histogramTester = new Histogram();
    histogramTester.read();
    histogramTester.sort();
    assertEquals(1,histogramTester.getCount()[10]);

    System.setIn(testFiles[1]);
    histogramTester = new Histogram();
    histogramTester.read();
    histogramTester.sort();
    assertEquals(3,histogramTester.getCount()[10]);

    System.setIn(testFiles[2]);
    histogramTester = new Histogram();
    histogramTester.read();
    histogramTester.sort();
    assertEquals(2,histogramTester.getCount()[8]);
    assertEquals(2,histogramTester.getCount()[9]);
    assertEquals(2,histogramTester.getCount()[10]);

    System.setIn(testFiles[3]);
    histogramTester = new Histogram();
    histogramTester.read();
    histogramTester.sort();
    assertEquals(2,histogramTester.getCount()[8]);
    assertEquals(2,histogramTester.getCount()[9]);
    assertEquals(2,histogramTester.getCount()[10]);

    System.setIn(testFiles[4]);
    histogramTester = new Histogram();
    histogramTester.read();
    histogramTester.sort();
    assertEquals(3,histogramTester.getCount()[8]);
    assertEquals(4,histogramTester.getCount()[9]);
    assertEquals(4,histogramTester.getCount()[10]);

    System.setIn(testFiles[5]);
    histogramTester = new Histogram();
    histogramTester.read();
    histogramTester.sort();
    assertEquals(3,histogramTester.getCount()[8]);
    assertEquals(3,histogramTester.getCount()[9]);
    assertEquals(10,histogramTester.getCount()[10]);

  }


  @Test
  void read() {

    //Does it gracefully handle a bad filename?
    System.setIn(badFileName);
    histogramTester = new Histogram();

    System.setIn(testFiles[0]);
    histogramTester = new Histogram();
    int[] count = histogramTester.getCount();
    int sum = 0;
    for(int i : count){
      sum += i;
    }
    assertEquals(0,sum);
    histogramTester.read();
    count = histogramTester.getCount();
    for(int i : count){
      sum += i;
    }
    assertEquals(1,sum);
    System.setIn(testFiles[5]);
    histogramTester = new Histogram();
    count = histogramTester.getCount();
    sum = 0;
    for(int i : count){
      sum += i;
    }
    assertEquals(0,sum);
    histogramTester.read();
    count = histogramTester.getCount();
    for(int i : count){
      sum += i;
    }
    assertEquals(24,sum);

  }

  @Test
  void sort() {
    System.setIn(testFiles[3]);
    histogramTester = new Histogram();
    histogramTester.read();
    char[] letters = histogramTester.getLetter();
    histogramTester.sort();
    assertNotEquals(letters[0], histogramTester.getLetter()[0]);
  }

  @Test
  void debug() {
    for(ByteArrayInputStream input : testFiles){
      System.setIn(input);
      histogramTester = new Histogram();
      System.out.println( histogramTester.getFilename());
      histogramTester.debug();
      histogramTester.read();
      histogramTester.debug();
      histogramTester.sort();
      histogramTester.display();
    }
  }

  @Test
  void display() {
    for(ByteArrayInputStream input : testFiles){
      System.setIn(input);
      histogramTester = new Histogram();
      System.out.println( histogramTester.getFilename());
      histogramTester.read();
      histogramTester.sort();
      histogramTester.display();
    }
  }

}
