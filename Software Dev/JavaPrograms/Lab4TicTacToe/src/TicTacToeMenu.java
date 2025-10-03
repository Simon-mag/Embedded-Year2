import javax.swing.*;
import java.awt.*;

public class TicTacToeMenu extends JFrame {

    //private final JButton gridButton;
    private final JButton playButton;
    private final JButton exitButton;
    private final JTextField choosePlayers;
    private final JTextField chooseGridSize;


    public TicTacToeMenu() {
        super("Tic-Tac-Toe Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450,250);
        setLayout(new BorderLayout());

        // Adding buttons on the bottom panel //
        playButton = new JButton("Play");
        playButton.setPreferredSize(new Dimension(100, 50));
        exitButton = new JButton("Exit");
        exitButton.setPreferredSize(new Dimension(100, 50));
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(playButton);
        buttonPanel.add(exitButton);
        add(buttonPanel, BorderLayout.SOUTH);



        choosePlayers = new JTextField();
        choosePlayers.setSize(200, 50);

        chooseGridSize = new JTextField();
        chooseGridSize.setSize(200, 50);

        add(choosePlayers, BorderLayout.NORTH);
        add(chooseGridSize, BorderLayout.NORTH);

        ImageIcon gameImage = new ImageIcon("Tictactoe.png");
        setIconImage(gameImage.getImage());








        setVisible(true);

    }
}
