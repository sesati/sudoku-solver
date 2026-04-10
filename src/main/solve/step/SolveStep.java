package main.solve.step;

import main.solve.step.type.NullSolveStepType;
import main.solve.step.type.SolveStepType;

public class SolveStep {

    public static final SolveStep NULL_STEP = new SolveStep(new NullSolveStepType());
    private final String title;
    private final String description;

    private final SolveStepType type;
    private final Highlights highlights;

    public SolveStep(SolveStepType type) {
        this.title = "";
        this.description = "";
        this.type = type;
        this.highlights = new Highlights();
    }

    public SolveStep(String title, String description, SolveStepType type, Highlights highlights) {
        this.title = title;
        this.description = description;
        this.type = type;
        this.highlights = highlights;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public SolveStepType getType() {
        return type;
    }

    public Highlights getHighlights() {
        return highlights;
    }
}
