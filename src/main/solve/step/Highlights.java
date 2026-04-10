package main.solve.step;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Highlights {

    private final List<Integer> highlightedRows;
    private final List<Integer> highlightedCols;
    private final List<Integer> highlightedBoxes;
    private final List<int[]> highlightedCells;
    private final List<int[]> highlightedCandidates;

    public Highlights() {
        this.highlightedRows = new LinkedList<>();
        this.highlightedCols = new LinkedList<>();
        this.highlightedBoxes = new LinkedList<>();
        this.highlightedCells = new LinkedList<>();
        this.highlightedCandidates = new LinkedList<>();
    }

    public Highlights(List<Integer> highlightedRows, List<Integer> highlightedCols, List<Integer> highlightedBoxes,
                      List<int[]> highlightedCells, List<int[]> highlightedCandidates) {
        this.highlightedRows = highlightedRows;
        this.highlightedCols = highlightedCols;
        this.highlightedBoxes = highlightedBoxes;
        this.highlightedCells = highlightedCells;
        this.highlightedCandidates = highlightedCandidates;
    }

    public List<Integer> getHighlightedRows() {
        return highlightedRows;
    }

    public List<Integer> getHighlightedCols() {
        return highlightedCols;
    }

    public List<Integer> getHighlightedBoxes() {
        return highlightedBoxes;
    }

    public List<int[]> getHighlightedCells() {
        return highlightedCells;
    }

    public List<int[]> getHighlightedCandidates() {
        return highlightedCandidates;
    }
}
