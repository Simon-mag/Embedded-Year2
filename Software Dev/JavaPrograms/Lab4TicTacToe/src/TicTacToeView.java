import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.io.Serial;

public class TicTacToeView extends JFrame {
    @Serial
    private static final long serialVersionUID = 1L;
    private Controller controller;

    TicTacToeView(Controller controller){
        super("Tic-Tac-Toe");
        this.controller = controller;
        setSize(1200,800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());








        setVisible(true);
    }






}
