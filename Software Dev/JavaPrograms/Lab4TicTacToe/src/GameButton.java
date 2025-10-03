import javax.swing.*;

class GameButton extends JButton {
    int row,col;
    GameButton(int row,int col){
        super(" ");
        this.row = row;
        this.col = col;
    }
}