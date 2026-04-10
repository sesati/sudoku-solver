package main;

public class SudokuExample {

    private String title;
    private final int[][] grid;

    public SudokuExample(String title, int[][] grid) {
        this.title = title;
        this.grid = grid;
    }

    public String getTitle() {
        return title;
    }

    public int[][] getGrid() {
        return grid;
    }

    @Override
    public String toString() {
        return title;
    }
}
