package main.solve.techniques;

import main.solve.step.SolveStep;

public interface SolveTechnique {

    public SolveStep tryOut(SolveTechniqueDataProvider provider);

}
