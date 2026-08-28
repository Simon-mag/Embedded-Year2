import javax.swing.*;
import java.util.Arrays;
import java.util.stream.IntStream;

public class Board {

    private final String[][] gameGrid;

    Board (int rows, int cols){
        gameGrid = new String[rows][cols];
        resetBoard();
    }

    public void move(String playerSymbol, int r, int c){
        gameGrid[r][c] = playerSymbol;
    }

    public boolean isEmpty(int r, int c){
        return gameGrid[r][c].equals(" ");
    }

    public boolean isWinningMove(String playerSymbol, int inARow){
        int rows = gameGrid.length;
        int cols = gameGrid[0].length;

        // Check bounds safely //
        java.util.function.BiPredicate<Integer, Integer> inBounds =
                (r, c) -> r >= 0 && r < rows && c >= 0 && c < cols;

        // Check for symbol then start from there //
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!gameGrid[r][c].equals(playerSymbol)) continue;

                int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

                for (int[] dir : directions) {
                    int count = 1;
                    int dr = dir[0], dc = dir[1];

                    for (int step = 1; step < inARow; step++) {
                        int nr = r + dr * step;
                        int nc = c + dc * step;

                        if (!inBounds.test(nr, nc)) break;
                        if (!gameGrid[nr][nc].equals(playerSymbol)) break;
                        count++;
                    }

                    if (count == inARow)
                        return true;
                }
            }
        }
        return false;
    }

    public boolean isDraw(){
        int size = gameGrid.length;
        return IntStream.range(0, size)
                .allMatch(r -> IntStream.range(0, size)
                        .noneMatch(c -> gameGrid[r][c].equals(" ")));
    }

    public void resetBoard(){
        for(int r = 0 ; r < gameGrid.length; ++r)
            Arrays.fill(gameGrid[r], " ");
    }

    public String[][] getGameGrid(){ return gameGrid; }
}
