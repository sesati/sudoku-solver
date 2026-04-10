package main.solve;

import main.Sudoku;
import main.solve.step.Highlights;
import main.solve.step.SolveStep;
import main.solve.step.type.NoNextStepFoundType;
import main.solve.step.type.NumberStepType;
import main.solve.step.type.SudokuFinishedStepType;
import main.solve.techniques.*;

import java.util.Arrays;
import java.util.List;

public class SudokuSolver implements SolveTechniqueDataProvider {

    private static final SolveStep NO_NEXT_STEP_FOUND = new SolveStep("Fehler",
            "Kein nächster Schritt gefunden.", new NoNextStepFoundType(), new Highlights());
    private static final SolveStep SUDOKU_FINISHED = new SolveStep("Fertig",
            "Sudoku gelöst.", new SudokuFinishedStepType(), new Highlights());

    private final int[][] grid = new int[9][9];

    private final boolean[][][] candidates = new boolean[9][9][9];

    private final boolean[][] missingInRow = new boolean[9][9];
    private final boolean[][] missingInCol = new boolean[9][9];
    private final boolean[][] missingInBox = new boolean[9][9];
    private final List<SolveTechnique> techniques = List.of(
            new RowElimination(),
            new ColumnElimination(),
            new BoxElimination(),
            new SingleCandidate(),
            new InlineCandidates()
    );

    public SudokuSolver(Sudoku sudoku) {
        initializeCandidates();
        initializeMissing();
        initializeGrid();
        placeDigitsInGrid(sudoku);
    }

    private void placeDigitsInGrid(Sudoku sudoku) {
        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 9; row++) {
                int digit = sudoku.getDigit(col, row);
                if (digit != -1) {
                    new NumberStepType(col, row, digit).applySolveStep(this);
                }
            }
        }
    }

    private void initializeGrid() {
        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 9; row++) {
                grid[col][row] = -1;
            }
        }
    }

    public SolveStep getNextStep() {
        for (SolveTechnique t : techniques) {
            SolveStep step = t.tryOut(this);
            if (step != null) {
                return step;
            }
        }
        if (isFinished()) {
            return SUDOKU_FINISHED;
        }
        return NO_NEXT_STEP_FOUND;
    }

    private boolean isFinished() {
        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 9; row++) {
                if (grid[col][row] == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public void applyStep(SolveStep step) {
        step.getType().applySolveStep(this);
    }

    private void initializeCandidates() {
        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 9; row++) {
                for (int x = 0; x < 9; x++) {
                    candidates[col][row][x] = true;
                }
            }
        }
    }

    private void initializeMissing() {
        for (int i = 0; i < 9; i++) {
            Arrays.fill(missingInRow[i], true);
            Arrays.fill(missingInCol[i], true);
            Arrays.fill(missingInBox[i], true);
        }
    }

    public int getDigit(int col, int row) {
        return grid[col][row];
    }

    public boolean[] getCandidates(int col, int row) {
        return candidates[col][row];
    }

    public int[][] getGrid() {
        return grid;
    }

    @Override
    public boolean[][][] getCandidates() {
        return candidates;
    }

    @Override
    public boolean[][] getMissingInRow() {
        return missingInRow;
    }

    @Override
    public boolean[][] getMissingInCol() {
        return missingInCol;
    }

    @Override
    public boolean[][] getMissingInBox() {
        return missingInBox;
    }
}
