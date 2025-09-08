/**
 * A class to build a histogram of the counts of
 * letters from a test file
 * @author Rahim Siddiq
*/

import java.io.*;
import java.util.Scanner;

public class Histogram {
    private final char[] letters = "ABCDEFGHIJK".toCharArray();
    private final int[] counts = new int[letters.length];
    private String filename;

    public Histogram() {
        // The constructor takes no parameters. Calls the method readFileName()
        readFileName();
    }

    public String getFilename() {
        // returns filename
        return filename;
    }

    public char[] getLetter() {
        // returns clone to pass values and not the memory address of the array
        return letters.clone();
    }

    public int[] getCount() {
        // returns clone to pass values and not the memory address of the array
        return counts.clone();
    }

    public void read() {
        // Implement read
        // Read creates a File object using the filename field. It then creates a Scanner and, in a try/catch
        // block, initializes a Scanner with the file object. If there is a FileNotFound Exception the method returns.
        // While there are tokens to be read in the file the method reads the next line from the file and compares
        // each character in the line to each character stored in the letters array. If there is a match then the same
        // index in the array counts is incremented. That is if there is a match to the character at index 2 in the
        // letters array, then the value at index 2 in the count array is incremented.
        File f = new File(filename);
        Scanner scanner;

        try {
            scanner = new Scanner(f);
        }
        catch (FileNotFoundException e) {
            System.out.println("Could not find %s is the path/name correct?%n");
            return;
        }

        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            if (!line.isEmpty()) {
                for (char c : line.toCharArray()) {
                    for (int i = 0; i < letters.length; i++) {
                        if (letters[i] == c) {
                            counts[i]++;
                            break;
                        }
                    }
                }
            }
        }
        scanner.close();
    }

    public void readFileName() {
        // Implement readFileName
        // This method creates a Scanner object and prompts the user to "Input filename : "
        // It then sets the field filename to the value read in by the scanner
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input filename: ");
        filename = scanner.nextLine();
        scanner.close();
    }

    public void sort() {
        // Implement sort
        // This method sorts the letters array relative to the counts array. Meaning it is necessary to keep both
        // arrays synchronized. This is most easily accomplished by implementing bubble sort and, when an index
        // in counts is moved, moving the same index in letters.
        // For a fun challenge try implementing bubble sort with a single for loop.
        for (int i = 0; i < counts.length - 1; i++) {
            for (int j = 0; j < counts.length - i - 1; j++) {
                if (counts[j] > counts[j + 1]) {
                    int tempCount = counts[j];
                    counts[j] = counts[j + 1];
                    counts[j + 1] = tempCount;

                    char tempLetter = letters[j];
                    letters[j] = letters[j + 1];
                    letters[j + 1] = tempLetter;
                }
            }
        }
    }

    public void debug() {
        // Implement debug
        // The method exists to help debug the code. I would perhaps suggest writing it first.
        // It uses enhanced for loops to display the contents of both arrays. See below for examples of output:
        // Debug
        // Letters: A C E G I K B D F H J
        // count:   0 0 0 0 0 0 1 2 3 4 4
        // Debug
        System.out.println("Debug");
        System.out.print("Letters: ");
        for (int i = 0; i < letters.length; i++) {
            System.out.print(letters[i]);
            if (i < letters.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        System.out.print("Counts:  ");
        for (int i = 0; i < counts.length; i++) {
            System.out.print(counts[i]);
            if (i < counts.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        System.out.println("Debug");
    }

    public void display() {
        // Implement display
        // Creates and displays the histogram. This method will use multiple for loops and if statements to create
        // output like that pictured below. Note that for Char Occurrences only the letters that occurred in the file
        // are displayed. Also note that the letters are displayed in ascending order from least number of occurrences
        // to most number of occurrences. The actual histogram is built from the top down. Use a for loop and a
        // StringBuilder to create the display. Formatted print statements will also be useful. Find the maximum count
        int maxCount = 0;
        for (int count : counts) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        // Print "Char Occurrences" section
        System.out.println("Char Occurrences");
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                System.out.printf("%c %d%n", letters[i], counts[i]);
            }
        }
        System.out.println();

        for (int i = 0; i < 29; i++) {
            System.out.print("=");
        }
        System.out.println();

        for (int level = maxCount; level > 0; level--) {
            System.out.printf("|%4d|", level);
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < counts.length; i++) {
                if (counts[i] >= level) {
                    line.append(letters[i]).append(" ");
                }
                else {
                    line.append("  ");
                }
            }
            System.out.printf("%23s%n", line);
        }

        for (int i = 0; i < 29; i++) {
            System.out.print("-");
        }
        System.out.println();

        StringBuilder bottomLetters = new StringBuilder();
        for (char letter : letters) {
            bottomLetters.append(letter).append(" ");
        }
        System.out.printf("%29s%n", bottomLetters);
        System.out.println();
    }
}