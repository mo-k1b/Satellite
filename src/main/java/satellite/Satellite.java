package satellite;

import java.io.*;
import java.util.*;

public class Satellite {

    static int[][] oldImage;
    static int[][] newImage;
    static int noOfRows, noOfCols;

    public static void main(String[] args) {
        try {
            readInput("input.txt");
            processImages();
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    static void readInput(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        noOfRows = Integer.parseInt(reader.readLine().trim());
        noOfCols = Integer.parseInt(reader.readLine().trim());
        initializeArrays();
        readImageData(reader, oldImage);
        readImageData(reader, newImage);
        reader.close();
    }

    static void initializeArrays() {
        oldImage = new int[noOfRows][noOfCols];
        newImage = new int[noOfRows][noOfCols];
    }

    static void readImageData(BufferedReader reader, int[][] image) throws IOException {
        for (int row = 0; row < noOfRows; row++) {
            String[] parts = reader.readLine().trim().split("\\s+");
            for (int col = 0; col < noOfCols; col++) {
                image[row][col] = Integer.parseInt(parts[col]);
            }
        }
    }

    static void processImages() {
        int x1 = findBoundary(0, noOfRows, 1, true);
        int y1 = findBoundary(0, noOfCols, 1, false);
        int x2 = findBoundary(noOfRows - 1, -1, -1, true);
        int y2 = findBoundary(noOfCols - 1, -1, -1, false);
        printResult(x1, y1, x2, y2);
    }

    static int findBoundary(int start, int end, int step, boolean isRow) {
        for (int i = start; i != end; i += step) {
            if (isRow ? !equalRows(i) : !equalCols(i)) {
                return i;
            }
        }
        return isRow ? (step > 0 ? noOfRows : -1) : (step > 0 ? noOfCols : -1);
    }

    static boolean equalRows(int row) {
        for (int col = 0; col < noOfCols; col++) {
            if (oldImage[row][col] != newImage[row][col]) {
                return false;
            }
        }
        return true;
    }

    static boolean equalCols(int col) {
        for (int row = 0; row < noOfRows; row++) {
            if (oldImage[row][col] != newImage[row][col]) {
                return false;
            }
        }
        return true;
    }

    static void printResult(int x1, int y1, int x2, int y2) {
        if (x1 >= noOfRows || y1 >= noOfCols || x2 < 0 || y2 < 0 || x1 > x2 || y1 > y2) {
            System.out.println("The two images are the same");
        } else {
            System.out.println(x1 + " " + y1 + " " + x2 + " " + y2);
        }
    }
}