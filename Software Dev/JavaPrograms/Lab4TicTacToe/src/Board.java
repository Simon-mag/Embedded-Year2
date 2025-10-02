import javax.swing.*;

public class Board {
    JButton[][] gameGrid;

    Board (int rows, int col){
        gameGrid = new JButton[rows][col];
        for(int r = 0 ; r < rows; ++r)
            for(int c = 0; c < col; ++c){
                gameGrid[r][c]= new JButton(" ");
            }
    }

    public void move(String playerSymbol,int r, int c){
        gameGrid[r][c].setText(playerSymbol);
    }

    JButton[][] getGameGrid(){ return gameGrid;}
}
