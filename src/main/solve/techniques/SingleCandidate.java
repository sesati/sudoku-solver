package main.solve.techniques;

import main.solve.step.Highlights;
import main.solve.step.SolveStep;
import main.solve.step.type.NumberStepType;

public class SingleCandidate implements SolveTechnique {
    @Override
    public SolveStep tryOut(SolveTechniqueDataProvider provider) {
        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 9; row++) {
                if (provider.getGrid()[col][row] == -1) {
                    int count = 0;
                    int candidate = -1;
                    for (int digit = 0; digit < 9; digit++) {
                        if (provider.getCandidates()[col][row][digit]) {
                            count++;
                            candidate = digit;
                        }
                    }
                    if (count == 1) {
                        var highlights = new Highlights();
                        highlights.getHighlightedCells().add(new int[]{col, row});
                        return new SolveStep(
                                "Einziger Kandidat",
                                "In Zeile " + (row + 1) + ", Spalte " + (col + 1) + " kann nur eine " +
                                        (candidate + 1) + " stehen.",
                                new NumberStepType(col, row, candidate), highlights
                        );
                    }
                }
            }
        }
        return null;
    }
}
