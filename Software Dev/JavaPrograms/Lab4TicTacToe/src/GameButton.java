import javax.swing.*;

class GameButton extends JButton {
    private final int row;
    private final int col;

    GameButton(int row,int col){
        super(" ");
        this.row = row;
        this.col = col;
    }

    public int getRow(){return row;}
    public int getCol(){return col;}
}