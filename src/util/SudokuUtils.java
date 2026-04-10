package util;

public class SudokuUtils {

    public static int[] boxToCoords(int box) {
        int col = box % 3;
        int row = box / 3;
        return new int[]{col, row};
    }

    public static int getBoxColStart(int box) {
        return (box % 3) * 3;
    }

    public static int getBoxRowStart(int box) {
        return (box / 3) * 3;
    }

    public static int getBoxColEnd(int box) {
        return getBoxColStart(box) + 3;
    }

    public static int getBoxRowEnd(int box) {
        return getBoxRowStart(box) + 3;
    }

    public static int cellCoordsToBox(int col, int row) {
        int x = col / 3;
        int y = row / 3;
        return y * 3 + x;
    }

}
