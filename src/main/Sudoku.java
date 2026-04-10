package main;

import util.ArrayUtils;

public class Sudoku {

    private int[][] grid;

    public Sudoku() {
        this.grid = new int[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                grid[i][j] = -1;
            }
        }
    }

    public Sudoku(int[][] grid) {
        setGrid(grid);
    }

    public void setDigit(int col, int row, int digit) {
        grid[col][row] = digit;
    }

    public int getDigit(int col, int row) {
        return grid[col][row];
    }

    public void setGrid(int[][] grid) {
        this.grid = ArrayUtils.deepCopy(grid);
    }

    public int[][] getGrid() {
        return grid;
    }
}
