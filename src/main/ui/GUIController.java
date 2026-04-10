package main.ui;

import javafx.beans.binding.Bindings;
import javafx.beans.property.*;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import main.Sudoku;
import main.SudokuExample;
import main.SudokuExamples;
import main.solve.step.SolveStep;
import main.solve.SudokuSolver;
import main.solve.step.type.NoNextStepFoundType;
import main.solve.step.type.SudokuFinishedStepType;
import util.SudokuUtils;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class GUIController implements Initializable, StepVisualizer {

    private static final Font NUMBER_FONT = Font.font("Helvetica", FontWeight.BOLD, 32);
    public Canvas canvas;
    public VBox textVBox;
    public Text stepTitleText;
    public Text stepDescriptionText;
    public Button solveAllButton;
    public BorderPane canvasBorderPane;
    private Sudoku sudoku = new Sudoku();

    private SudokuSolver solver;

    // UI
    public VBox editStageVBox;
    public VBox solveStageVBox;
    public CheckBox showCandidatesCheckBox;
    public Button nextButton;
    public Button solveButton;

    // Other variables
    private final IntegerProperty cellWidthProperty = new SimpleIntegerProperty();
    private final IntegerProperty gridWidthProperty = new SimpleIntegerProperty();
    private GraphicsContext ctx;

    private final int[] highlighted_cell = {-1, -1};
    private final int[] selected_cell = {-1, -1};

    private final BooleanProperty solveMode = new SimpleBooleanProperty(false);

    private final ObjectProperty<SolveStep> stepProperty = new SimpleObjectProperty<>(SolveStep.NULL_STEP);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        solveStageVBox.visibleProperty().bind(solveMode);
        editStageVBox.visibleProperty().bind(solveMode.not());
        textVBox.visibleProperty().bind(solveMode);
        stepTitleText.textProperty().bind(Bindings.createStringBinding(() -> stepProperty.get().getTitle(), stepProperty));
        stepDescriptionText.textProperty().bind(Bindings.createStringBinding(() -> stepProperty.get().getDescription(), stepProperty));
        nextButton.disableProperty().bind(Bindings.createBooleanBinding(
            () -> {
                var type = stepProperty.get().getType();
                return type instanceof NoNextStepFoundType || type instanceof SudokuFinishedStepType;
            }, stepProperty));
        solveAllButton.disableProperty().bind(nextButton.disabledProperty());
        showCandidatesCheckBox.disableProperty().bind(Bindings.createBooleanBinding(
            () -> stepProperty.get().getType() instanceof SudokuFinishedStepType,
            stepProperty
        ));
        solveMode.addListener((observableValue, oldValue, newValue) -> {
            if (newValue) {
                solver = new SudokuSolver(sudoku);
            } else {
                sudoku = new Sudoku(solver.getGrid());
            }
            stepProperty.set(SolveStep.NULL_STEP);
        });
        stepProperty.addListener((observable, oldValue, newValue) -> draw());
        
        cellWidthProperty.bind(Bindings.min(canvas.widthProperty(), canvas.heightProperty()).divide(9));
        gridWidthProperty.bind(cellWidthProperty.multiply(9));
        ctx = canvas.getGraphicsContext2D();
        draw();
    }

    public void onCanvasClick(MouseEvent mouseEvent) {
        selected_cell[0] = (int) (mouseEvent.getX() / cellWidthProperty.get());
        selected_cell[1] = (int) (mouseEvent.getY() / cellWidthProperty.get());
        draw();
    }

    public void onMouseMoved(MouseEvent mouseEvent) {
        highlighted_cell[0] = (int) (mouseEvent.getX() / cellWidthProperty.get());
        highlighted_cell[1] = (int) (mouseEvent.getY() / cellWidthProperty.get());
        draw();
    }


    private void draw() {
        ctx.clearRect(0,0,canvas.getWidth(), canvas.getHeight());
        drawHighlights();
        drawNumbers();
        drawCandidates();
        drawStep();
        drawGrid();
        drawExtraBorders();
    }

    private void drawStep() {
        if (solveMode.get()) {
            stepProperty.get().getType().draw(this);
        }
    }

    public void highlightNumber(int col, int row, int digit) {
        ctx.setFill(Color.LIGHTSALMON);
        highlightCell(col, row);
        ctx.setFill(Color.DARKRED);
        fillNumber(col, row, digit);
    }

    @Override
    public void highlightRow(int row) {
        ctx.setFill(Color.LIGHTSALMON);
        ctx.fillRect(0, row * cellWidthProperty.get(), gridWidthProperty.get(), cellWidthProperty.get());
    }

    @Override
    public void highlightCol(int col) {
        ctx.setFill(Color.LIGHTSALMON);
        ctx.fillRect(col * cellWidthProperty.get(), 0, cellWidthProperty.get(), gridWidthProperty.get());
    }

    @Override
    public void highlightBox(int box) {
        ctx.setFill(Color.LIGHTSALMON);
        int[] coords = SudokuUtils.boxToCoords(box);
        ctx.fillRect(coords[0]*3*cellWidthProperty.get(), coords[1]*3*cellWidthProperty.get(), cellWidthProperty.get()*3, cellWidthProperty.get()*3);
    }

    private void fillNumber(int col, int row, int digit) {
        ctx.setTextAlign(TextAlignment.CENTER);
        ctx.setTextBaseline(VPos.CENTER);
        ctx.setFont(NUMBER_FONT);
        ctx.fillText(String.valueOf(digit + 1), col*cellWidthProperty.get() + cellWidthProperty.get() / 2, row*cellWidthProperty.get() + cellWidthProperty.get() / 2);
    }

    public void highlightCell(int col, int row) {
        ctx.fillRect(col * cellWidthProperty.get(), row * cellWidthProperty.get(), cellWidthProperty.get(), cellWidthProperty.get());
    }

    @Override
    public void highlightCandidate(int col, int row, int digit) {
        ctx.setFill(Color.LIGHTCORAL);
        highlightCell(col, row);
    }

    private void drawExtraBorders() {
        // box borders
        ctx.setLineWidth(4);
        for (int i = 3 * cellWidthProperty.get(); i <= 6 * cellWidthProperty.get(); i+= 3 * cellWidthProperty.get()) {
            ctx.strokeLine(i, 0, i, gridWidthProperty.get());
        }
        for (int j = 3 * cellWidthProperty.get(); j <= 6 * cellWidthProperty.get(); j += 3 * cellWidthProperty.get()) {
            ctx.strokeLine(0, j, gridWidthProperty.get(), j);
        }
        // outside border
        ctx.strokeLine(0,0,gridWidthProperty.get(),0);
        ctx.strokeLine(0,0,0,gridWidthProperty.get());
        ctx.strokeLine(gridWidthProperty.get(),0,gridWidthProperty.get(),gridWidthProperty.get());
        ctx.strokeLine(0,gridWidthProperty.get(),gridWidthProperty.get(),gridWidthProperty.get());
    }

    private void drawHighlights() {
        // mouse over highlights
        ctx.setFill(Color.LIGHTBLUE);
        highlightCell(highlighted_cell[0], highlighted_cell[1]);
        // selection highlights
        ctx.setFill(Color.ORANGE);
        highlightCell(selected_cell[0], selected_cell[1]);
        // step highlights
        if (solveMode.get()) {
            for (int row: stepProperty.get().getHighlights().getHighlightedRows()) {
                highlightRow(row);
            }
            for (int col: stepProperty.get().getHighlights().getHighlightedCols()) {
                highlightCol(col);
            }
            for (int box: stepProperty.get().getHighlights().getHighlightedBoxes()) {
                highlightBox(box);
            }
            for (int[] coords: stepProperty.get().getHighlights().getHighlightedCells()) {
                highlightCell(coords[0], coords[1]);
            }
            for (int[] coords: stepProperty.get().getHighlights().getHighlightedCandidates()) {
                highlightCell(coords[0], coords[1]);
            }
        }
    }

    private void drawGrid() {
        ctx.setStroke(Color.BLACK);
        ctx.setLineWidth(1);
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                ctx.strokeRect(i * cellWidthProperty.get(), j * cellWidthProperty.get(), cellWidthProperty.get(), cellWidthProperty.get());
            }
        }
    }

    private void drawNumbers() {
        ctx.setFill(Color.BLACK);
        ctx.setTextAlign(TextAlignment.CENTER);
        ctx.setTextBaseline(VPos.CENTER);
        ctx.setFont(NUMBER_FONT);
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int digit = getDigit(i, j);
                if (digit != -1) {
                    fillNumber(i, j, digit);
                }
            }
        }
    }

    private void drawCandidates() {
        if(solveMode.get() && showCandidatesCheckBox.isSelected()) {
            ctx.setFill(Color.BLUE);
            ctx.setFont(Font.font("Helvetica", FontWeight.LIGHT, 8));
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    if (getDigit(i, j) == -1) {
                        String candidates = getCandidateString(i, j);
                        ctx.fillText(candidates, i*cellWidthProperty.get() + cellWidthProperty.get()/2, j*cellWidthProperty.get()+cellWidthProperty.get()/2);
                    }
                }
            }
        }
    }
    
    private String getCandidateString(int i, int j) {
        boolean[] candidates = solver.getCandidates(i, j);
        StringBuilder builder = new StringBuilder();
        for(int d = 0; d < 9; d++) {
            if(candidates[d]) {
                builder.append(d+1);
            }
        }
        return builder.toString();
    }

    public void onMouseExited(MouseEvent mouseEvent) {
        highlighted_cell[0] = -1;
        highlighted_cell[1] = -1;
        draw();
    }

    public void onKeyPressed(KeyEvent keyEvent) {
        if (selected_cell[0] >= 0 && selected_cell[1] >= 0) {
            String c = keyEvent.getText();
            try {
                int digit = Integer.parseInt(c) - 1;
                if (selected_cell[0] >= 0 && selected_cell[1] >= 0 && digit >= 0 && digit <= 8) {
                    setDigit(selected_cell[0], selected_cell[1], digit);
                }
            } catch (NumberFormatException e) {
                switch (keyEvent.getCode()) {
                    case BACK_SPACE -> setDigit(selected_cell[0], selected_cell[1], -1);
                    case LEFT -> selected_cell[0] -= 1;
                    case RIGHT -> selected_cell[0] += 1;
                    case UP -> selected_cell[1] -= 1;
                    case DOWN -> selected_cell[1] += 1;
                }
            } finally {
                keyEvent.consume();
                draw();
            }
        }
    }

    public void showCandidatesOnAction(ActionEvent actionEvent) {
        draw();
    }

    public void solveButtonOnAction(ActionEvent actionEvent) {
        solveMode.set(true);
    }

    public void nextButtonOnAction(ActionEvent actionEvent) {
        solver.applyStep(stepProperty.get());
        stepProperty.set(solver.getNextStep());
    }

    public void backButtonOnAction(ActionEvent actionEvent) {
        solveMode.set(false);
    }

    private int getDigit(int i, int j) {
        if(solveMode.get()) {
            return solver.getDigit(i, j);
        }
        return sudoku.getDigit(i, j);
    }

    private void setDigit(int i, int j, int digit) {
        if(!solveMode.get()) {
            sudoku.setDigit(i, j, digit);
        }
    }

    public void clearAllOnAction(ActionEvent actionEvent) {
        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 9; row++) {
                sudoku.setDigit(col, row, -1);
            }
        }
        draw();
    }

    public void loadSampleOnAction(ActionEvent actionEvent) {
        ChoiceDialog<SudokuExample> d = new ChoiceDialog<>(SudokuExamples.EXAMPLES[0], SudokuExamples.EXAMPLES);
        d.setTitle("Sudoku Solver");
        d.setHeaderText("Beispiel auswählen");
        Optional<SudokuExample> example = d.showAndWait();
        if (example.isPresent()) {
            sudoku.setGrid(example.get().getGrid());
            draw();
        }
    }

    public void solveAllOnAction(ActionEvent actionEvent) {
        SolveStep step = null;
        do {
            step = solver.getNextStep();
            solver.applyStep(step);
        } while(!(step.getType() instanceof NoNextStepFoundType ||
            step.getType() instanceof SudokuFinishedStepType));
        stepProperty.set(step);
        draw();
    }
}
