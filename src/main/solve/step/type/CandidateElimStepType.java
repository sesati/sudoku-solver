package main.solve.step.type;

import main.solve.techniques.SolveTechniqueDataProvider;

import java.util.List;

public class CandidateElimStepType implements SolveStepType {

    private final List<int[]> candidates;

    public CandidateElimStepType(List<int[]> candidates) {
        this.candidates = candidates;
    }

    public List<int[]> getCandidates() {
        return candidates;
    }

    @Override
    public void applySolveStep(SolveTechniqueDataProvider provider) {
        for (int[] coords: candidates) {
            int col = coords[0];
            int row = coords[1];
            int digit = coords[2];
            provider.getCandidates()[col][row][digit] = false;
        }
    }
}
