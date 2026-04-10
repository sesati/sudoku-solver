package main.solve.techniques;

import main.solve.step.Highlights;
import main.solve.step.SolveStep;
import main.solve.step.type.NumberStepType;

public class RowElimination implements SolveTechnique {
    @Override
    public SolveStep tryOut(SolveTechniqueDataProvider provider) {
        var highlights = new Highlights();
        for (int row = 0; row < 9; row++) {
            for (int digit = 0; digit < 9; digit++) {
                if (provider.getMissingInRow()[row][digit]) {
                    int count = 0;
                    int final_col = -1;
                    for (int col = 0; col < 9; col++) {
                        if (provider.getGrid()[col][row] == -1 && provider.getCandidates()[col][row][digit]) {
                            count++;
                            final_col = col;
                        }
                    }
                    if (count == 1) {
                        highlights.getHighlightedRows().add(row);
                        return new SolveStep("Zeilen-Elimination",
                                "In Zeile " + (row + 1) + " kann die Zahl " + (digit + 1) +
                                        " nur an Stelle " + (final_col + 1) + " stehen.",
                                new NumberStepType(final_col, row, digit), highlights);
                    }
                }
            }
        }
        return null;
    }
}
