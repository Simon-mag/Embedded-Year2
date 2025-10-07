import javax.swing.*;
import java.awt.*;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;

public class TicTacToeView extends JFrame {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Controller controller;
    private final JPanel gridPanel;
    private final JPanel playerPanel;
    private final JLabel playerTurnLabel;
    private final List<JLabel> playerScoreLabels;
    private final GameButton[][] buttonGrid;


    TicTacToeView(Controller controller, int rows, int cols) {
        super("Tic-Tac-Toe");
        this.controller = controller;
        buttonGrid = new GameButton[rows][cols];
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
                buttonGrid[r][c] = button;
                gridPanel.add(button);
            }
        }
        this.add(gridPanel,BorderLayout.CENTER);
        // ********************************************************** //

        // Creating a top panel for player scores and current turn //
        playerScoreLabels = new ArrayList<>();
        int amountOfPlayers = controller.getRuleEngine().getPlayers().size();

        playerPanel = new JPanel(new GridLayout(1, amountOfPlayers + 1));
        playerPanel.setBorder(BorderFactory.createEmptyBorder(10,30,10,10));
        playerPanel.setBackground(Color.ORANGE);

        for(int i = 1; i <= amountOfPlayers; i++){
            JLabel scoreLabel = new JLabel("P" + i + " Score: 0", SwingConstants.CENTER);
            setFont(new Font("Arial", Font.BOLD, 20));
            playerScoreLabels.add(scoreLabel);
            playerPanel.add(scoreLabel);
        }

        playerTurnLabel = new JLabel("", SwingConstants.CENTER);
        playerTurnLabel.setFont(new Font("Arial", Font.BOLD, 25));
        setPlayerTurnText(1, "A");
        playerPanel.add(playerTurnLabel);
        add(playerPanel, BorderLayout.NORTH);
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
        if (playerNumber >= 1 && playerNumber <= playerScoreLabels.size()) {
            playerScoreLabels.get(playerNumber - 1).setText("P" + playerNumber + " Score: " + score);
        }
    }

    public void renderBoard(Board board){
        String[][] grid = board.getGameGrid();
        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                buttonGrid[r][c].setText(grid[r][c]);
            }
        }
    }

    public GameButton[][] getButtonGrid(){return buttonGrid;}
}
