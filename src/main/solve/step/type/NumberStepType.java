package main.solve.step.type;

import main.solve.techniques.SolveTechniqueDataProvider;
import main.ui.StepVisualizer;
import util.SudokuUtils;

public class NumberStepType implements SolveStepType {

    private final int col;
    private final int row;
    private final int digit;

    public NumberStepType(int col, int row, int digit) {
        this.col = col;
        this.row = row;
        this.digit = digit;
    }

    public int getCol() {
        return col;
    }

    public int getRow() {
        return row;
    }

    public int getDigit() {
        return digit;
    }

    @Override
    public void applySolveStep(SolveTechniqueDataProvider provider) {
        provider.getGrid()[col][row] = digit;
        elim_candidates(provider);
        provider.getMissingInRow()[row][digit] = false;
        provider.getMissingInCol()[col][digit] = false;
        provider.getMissingInBox()[SudokuUtils.cellCoordsToBox(col, row)][digit] = false;
    }

    @Override
    public void draw(StepVisualizer visualizer) {
        visualizer.highlightNumber(col, row, digit);
    }

    private void elim_candidates(SolveTechniqueDataProvider provider) {
        elim_col_candidates(provider);
        elim_row_candidates(provider);
        elim_box_candidates(provider);
    }

    private void elim_row_candidates(SolveTechniqueDataProvider provider) {
        for (int col = 0; col < 9; col++) {
            provider.getCandidates()[col][row][digit] = false;
        }
    }

    private void elim_col_candidates(SolveTechniqueDataProvider provider) {
        for (int row = 0; row < 9; row++) {
            provider.getCandidates()[col][row][digit] = false;
        }
    }

    private void elim_box_candidates(SolveTechniqueDataProvider provider) {
        int col_start = (col / 3) * 3;
        int row_start = (row / 3) * 3;
        for (int col_x = col_start; col_x < col_start + 3; col_x++) {
            for (int row_x = row_start; row_x < row_start + 3; row_x++) {
                provider.getCandidates()[col_x][row_x][digit] = false;
            }
        }
    }

}
