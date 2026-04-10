package main.solve.techniques;

import main.solve.step.Highlights;
import main.solve.step.SolveStep;
import main.solve.step.type.CandidateElimStepType;
import util.SudokuUtils;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class InlineCandidates implements SolveTechnique {

    private static final String STEP_TITLE = "Aufgereihte Kandidaten";

    @Override
    public SolveStep tryOut(SolveTechniqueDataProvider provider) {
        for (int box = 0; box < 9; box++) {
            for (int digit = 0; digit < 9; digit++) {
                if (provider.getMissingInBox()[box][digit]) {
                    int box_col_start = SudokuUtils.getBoxColStart(box);
                    int box_col_end = SudokuUtils.getBoxRowEnd(box);
                    int box_row_start = SudokuUtils.getBoxRowStart(box);
                    int box_row_end = SudokuUtils.getBoxRowEnd(box);
                    int first_row = -1, first_col = -1, final_col = -1, final_row = -1;
                    boolean found_first = false, valid = true;
                    for (int col = box_col_start; col < box_col_end; col++) {
                        for (int row = box_row_start; row < box_row_end; row++) {
                            if (provider.getGrid()[col][row] == -1 && provider.getCandidates()[col][row][digit]) {
                                if (!found_first) {
                                    first_col = col;
                                    first_row = row;
                                    found_first = true;
                                } else if (col == first_col) {
                                    final_col = col;
                                } else if (row == first_row) {
                                    final_row = row;
                                } else {
                                    valid = false;
                                }
                            }
                        }
                    }
                    if (valid && final_col >= 0 && final_row == -1) {
                        List<Integer> rows = new LinkedList<>();
                        for (int row = 0; row < 9; row++) {
                            if (provider.getGrid()[final_col][row] == -1
                                    && (row < box_row_start || row >= box_row_end)
                                    && provider.getCandidates()[final_col][row][digit]) {
                                rows.add(row);
                            }
                        }
                        if(!rows.isEmpty()) {
                            String eliminatedRows = rows.stream()
                                    .map(r -> (r + 1))
                                    .map(Object::toString)
                                    .collect(Collectors.joining(","));
                            int final_col1 = final_col;
                            int finalDigit = digit;
                            List<int[]> candidates = rows.stream()
                                    .map(r -> new int[]{final_col1, r, finalDigit})
                                    .toList();
                            String description = "Da die Zahl " + (digit + 1) + " im Kästchen " + (box + 1) +
                                " nur in Spalte " + (final_col + 1) + " stehen kann, kann sie in Spalte " + (final_col + 1) +
                                " nicht an Stelle " + eliminatedRows + " stehen.";
                            Highlights highlights = new Highlights();
                            highlights.getHighlightedCandidates().addAll(candidates);
                            highlights.getHighlightedBoxes().add(box);
                            return new SolveStep(STEP_TITLE, description, new CandidateElimStepType(candidates), highlights);
                        }
                    }
                    if (valid && final_row >= 0 && final_col == -1) {
                        List<Integer> cols = new LinkedList<>();
                        for (int col = 0; col < 9; col++) {
                            if (provider.getGrid()[col][final_row] == -1
                                    && (col < box_col_start || col >= box_col_end)
                                    && provider.getCandidates()[col][final_row][digit]) {
                                cols.add(col);
                            }
                        }
                        if(!cols.isEmpty()) {
                            String eliminatedCols = cols.stream()
                                    .map(c -> c + 1)
                                    .map(Object::toString)
                                    .collect(Collectors.joining(","));
                            int final_row1 = final_row;
                            int finalDigit = digit;
                            List<int[]> candidates = cols.stream()
                                    .map(c -> new int[]{c, final_row1, finalDigit})
                                    .toList();
                            String description = "Da die Zahl " + (digit + 1) + " im Kästchen " + (box + 1) +
                                    " nur in Zeile " + (final_row1 + 1) + " stehen kann, kann sie in Zeile " + (final_row1 + 1) +
                                    " nicht an Stelle " + eliminatedCols + " stehen.";
                            Highlights highlights = new Highlights();
                            highlights.getHighlightedCandidates().addAll(candidates);
                            highlights.getHighlightedBoxes().add(box);
                            return new SolveStep(STEP_TITLE, description, new CandidateElimStepType(candidates), highlights);
                        }
                    }
                }
            }
        }
        return null;
    }
}
