package main.solve.techniques;

import main.solve.step.Highlights;
import main.solve.step.SolveStep;
import main.solve.step.type.NumberStepType;

public class ColumnElimination implements SolveTechnique {
    @Override
    public SolveStep tryOut(SolveTechniqueDataProvider provider) {
        var highlights = new Highlights();
        for (int col = 0; col < 9; col++) {
            for (int digit = 0; digit < 9; digit++) {
                if (provider.getMissingInCol()[col][digit]) {
                    int count = 0;
                    int final_row = -1;
                    for (int row = 0; row < 9; row++) {
                        if (provider.getGrid()[col][row] == -1 && provider.getCandidates()[col][row][digit]) {
                            count++;
                            final_row = row;
                        }
                    }
                    if (count == 1) {
                        highlights.getHighlightedCols().add(col);
                        return new SolveStep("Spalten-Elimination",
                                "In Spalte " + (col + 1) + " kann die Zahl " + (digit + 1) +
                                        " nur an Stelle " + (final_row + 1) + " stehen.",
                                new NumberStepType(col, final_row, digit), highlights);
                    }
                }
            }
        }
        return null;
    }
}
