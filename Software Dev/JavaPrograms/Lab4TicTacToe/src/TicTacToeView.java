import javax.swing.*;
import java.awt.*;
import java.io.Serial;

public class TicTacToeView extends JFrame {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Controller controller;
    private final JPanel gridPanel;
    private final JPanel playerPanel;
    private final JLabel playerTurnLabel;
    private final JLabel player1ScoreLabel;
    private final JLabel player2ScoreLabel;


    TicTacToeView(Controller controller,int rows,int cols) {
        super("Tic-Tac-Toe");
        this.controller = controller;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Adding Panel with all the Buttons //
        gridPanel = new JPanel(new GridLayout(rows,cols));
        for(int r = 0; r <rows; r++){
            for(int c = 0; c <cols; c++){
                GameButton button = new GameButton(r, c);
                button.setBackground(Color.BLACK);
                button.setForeground(Color.YELLOW);
                button.setFont(new Font("Arial", Font.BOLD, 40));
                button.setPreferredSize(new Dimension(100,100));
                button.setOpaque(true);
                button.addActionListener(controller::buttonClicked);
                controller.addButtonToBoard(button,r,c);
                gridPanel.add(button);
            }
        }
        // ********************************************************** //

        // Creating 3 labels for displaying score and turn of players //
        player1ScoreLabel = new JLabel("P1 Score: 0", SwingConstants.CENTER);
        player1ScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));        player1ScoreLabel.setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        player2ScoreLabel = new JLabel("P2 Score: 0", SwingConstants.CENTER);
        player2ScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        playerTurnLabel = new JLabel("",SwingConstants.CENTER);
        setPlayerTurnText(1, "X");
        playerTurnLabel.setFont(new Font("Arial", Font.BOLD, 25));
        // ********************************************************** //

        // Creating a label displaying player turn //
        playerPanel = new JPanel(new GridLayout(1,3));
        playerPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 10));
        playerPanel.setBackground(Color.ORANGE);

        playerPanel.add(player1ScoreLabel);
        playerPanel.add(playerTurnLabel);
        playerPanel.add(player2ScoreLabel);
        // ********************************************************** //

        // Adding button and players turn panel on the frame (this) //
        this.add(playerPanel,BorderLayout.NORTH);
        this.add(gridPanel,BorderLayout.CENTER);
        // ********************************************************** //

        // Reopen the menu on close //
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                SwingUtilities.invokeLater(TicTacToeMenu::new);
            }
        });
        // ********************************************************** //

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }


    public void displayError(String message){
        JOptionPane.showMessageDialog(this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public void displayMessage(String message){
        JOptionPane.showMessageDialog(this,
                message,
                "Notice",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void setPlayerTurnText(int playerNumber, String playerSymbol){
        playerTurnLabel.setText("P" +
                playerNumber + "'s Turn (" +
                playerSymbol + ")"
        );
    }

    public void updateScore(int playerNumber, int score){
        if(playerNumber == 1)
            player1ScoreLabel.setText("P1 Score: " + score);
        else
            player2ScoreLabel.setText("P2 Score: " + score);
    }

}
