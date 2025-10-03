import javax.swing.*;

public class Board {
    private final JButton[][] gameGrid;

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

    public boolean isEmpty(int r, int c){
        return gameGrid[r][c].getText().equals(" ");
    }

    public boolean isWinningMove(Player player, int row, int col){

        return false;
    }
    public void resetBoard(){
        for (JButton[] jButtons : gameGrid)
            for(JButton jButton : jButtons)
                jButton.setText(" ");
    }
    public JButton[][] getGameGrid(){ return gameGrid;}
}
