package main.ui;

public interface StepVisualizer {

    void highlightNumber(int col, int row, int digit);
    void highlightRow(int row);
    void highlightCol(int col);
    void highlightBox(int box);

    void highlightCell(int col, int row);

    void highlightCandidate(int col, int row, int digit);

}
