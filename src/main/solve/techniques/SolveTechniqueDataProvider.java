package main.solve.techniques;

public interface SolveTechniqueDataProvider {

    int[][] getGrid();
    boolean[][][] getCandidates();
    boolean[][] getMissingInRow();
    boolean[][] getMissingInCol();
    boolean[][] getMissingInBox();


}
