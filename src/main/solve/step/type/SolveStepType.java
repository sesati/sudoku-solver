package main.solve.step.type;

import main.solve.techniques.SolveTechniqueDataProvider;
import main.ui.StepVisualizer;

public interface SolveStepType {

    void applySolveStep(SolveTechniqueDataProvider provider);
    default void draw(StepVisualizer visualizer) {};

}
