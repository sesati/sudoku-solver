package main.solve.techniques;

import main.solve.step.Highlights;
import main.solve.step.SolveStep;
import main.solve.step.type.NumberStepType;
import util.SudokuUtils;

public class BoxElimination implements SolveTechnique {
    @Override
    public SolveStep tryOut(SolveTechniqueDataProvider provider) {
        var highlights = new Highlights();
        for (int b = 0; b < 9; b++) {
            int[] coords = SudokuUtils.boxToCoords(b);
            int box_col_start = SudokuUtils.getBoxColStart(b);
            int box_row_start = SudokuUtils.getBoxRowStart(b);
            for (int digit = 0; digit < 9; digit++) {
                if (provider.getMissingInBox()[b][digit]) {
                    int count = 0;
                    int final_col = -1;
                    int final_row = -1;
                    for (int col = box_col_start; col < SudokuUtils.getBoxColEnd(b); col++) {
                        for (int row = box_row_start; row < SudokuUtils.getBoxRowEnd(b); row++) {
                            if (provider.getGrid()[col][row] == -1 && provider.getCandidates()[col][row][digit]) {
                                count++;
                                final_col = col;
                                final_row = row;
                            }
                        }
                    }
                    if (count == 1) {
                        highlights.getHighlightedBoxes().add(b);
                        int box_pos = (final_row - box_row_start) * 3 + (final_col - box_col_start);
                        return new SolveStep("Kästchen-Elimination",
                                "In Kästchen " + (b+1) + " kann die Zahl " + (digit + 1) + " nur an Stelle " +
                                         + (box_pos + 1) +" stehen.",
                                new NumberStepType(final_col, final_row, digit), highlights);
                    }
                }
            }
        }
        return null;
    }
}
