import javax.swing.*;
import java.util.stream.IntStream;

public class Board {

    private final JButton[][] gameGrid;

    Board (int rows, int cols){
        gameGrid = new JButton[rows][cols];
        for(int r = 0 ; r < rows; ++r)
            for(int c = 0; c < cols; ++c){
                gameGrid[r][c]= new JButton(" ");
            }
    }

    public void move(String playerSymbol, int r, int c){
        gameGrid[r][c].setText(playerSymbol);
    }

    public boolean isEmpty(int r, int c){
        return gameGrid[r][c].getText().equals(" ");
    }

    public boolean isWinningMove(String playerSymbol){
        int size = gameGrid.length;

        // Row win //
        if (IntStream.range(0, size).anyMatch(r ->
                IntStream.range(0, size).allMatch(c -> gameGrid[r][c].getText().equals(playerSymbol))))
            return true;

        // Column win //
        if (IntStream.range(0, size).anyMatch(c ->
                IntStream.range(0, size).allMatch(r -> gameGrid[r][c].getText().equals(playerSymbol))))
            return true;

        // Left to right diagonal win //
        if (IntStream.range(0, size).allMatch(i -> gameGrid[i][i].getText().equals(playerSymbol)))
            return true;

        // right to left diagonal win //
        return IntStream.range(0, size).allMatch(i -> gameGrid[i][size - 1 - i].getText().equals(playerSymbol));
    }
    public boolean didPlayerWin(){
        return true;
    }

    public boolean isDraw(){
        int size = gameGrid.length;
        return IntStream.range(0, size)
                .allMatch(r -> IntStream.range(0, size)
                        .noneMatch(c -> gameGrid[r][c].getText().equals(" ")));
    }

    public void resetBoard(){
        for (JButton[] jButtons : gameGrid)
            for(JButton jButton : jButtons)
                jButton.setText(" ");
    }

    public JButton[][] getGameGrid(){ return gameGrid;}
}
