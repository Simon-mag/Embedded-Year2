import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.InputMismatchException;

public class TicTacToeMenu extends JFrame {

    private final JButton playButton;
    private final JButton exitButton;
    private final JPanel textFieldPanel;
    private final JPanel buttonPanel;
    private final JPanel imagePanel;
    private final JTextField chooseGridSize;
    private final JTextField choosePlayers;
    private final JTextField chooseRule;
    private final JLabel title;
    private final JLabel chooseGridSizeLabel;
    private final JLabel choosePlayersLabel;
    private final JLabel chooseRuleLabel;


    public TicTacToeMenu() {
        super("Tic-Tac-Toe Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Adding buttons on the bottom panel //
        buttonPanel = new JPanel();
        playButton = new JButton("Play");
        playButton.setPreferredSize(new Dimension(100, 50));
        getRootPane().setDefaultButton(playButton);
        exitButton = new JButton("Exit");
        exitButton.setPreferredSize(new Dimension(100, 50));
        buttonPanel.add(playButton);
        buttonPanel.add(exitButton);
        MenuListener menuListener = new MenuListener();
        playButton.addActionListener(menuListener);
        exitButton.addActionListener(menuListener);
        add(buttonPanel, BorderLayout.SOUTH);
        // ********************************************************** //


        // Adding text fields where user can type in grid size //
        textFieldPanel = new JPanel(new GridBagLayout());
        textFieldPanel.setBorder(BorderFactory.createEmptyBorder(10,100,50,100));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.EAST;

        chooseGridSizeLabel = new JLabel("Choose Grid Size:");
        chooseGridSizeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        choosePlayersLabel = new JLabel("Choose Players:");
        choosePlayersLabel.setFont(new Font("Arial", Font.BOLD, 20));
        chooseRuleLabel = new JLabel("Choose in a row rule:");
        chooseRuleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        chooseGridSize = new JTextField();
        chooseGridSize.setPreferredSize(new Dimension(200, 30));
        chooseGridSize.setMinimumSize(new Dimension(200, 30));
        chooseGridSize.setFont(new Font("Arial", Font.BOLD, 20));
        choosePlayers = new JTextField();
        choosePlayers.setMinimumSize(new Dimension(200, 30));
        choosePlayers.setPreferredSize(new Dimension(200, 30));
        choosePlayers.setFont(new Font("Arial", Font.BOLD, 20));
        chooseRule = new JTextField();
        chooseRule.setMinimumSize(new Dimension(200, 30));
        chooseRule.setPreferredSize(new Dimension(200, 30));
        chooseRule.setFont(new Font("Arial", Font.BOLD, 20));

        // Put labels and text fields next to each other in 3 different rows (3x2) //
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        textFieldPanel.add(chooseGridSizeLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        textFieldPanel.add(chooseGridSize, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        textFieldPanel.add(choosePlayersLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        textFieldPanel.add(choosePlayers, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        textFieldPanel.add(chooseRuleLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.WEST;
        textFieldPanel.add(chooseRule, gbc);

        add(textFieldPanel, BorderLayout.CENTER);
        // ********************************************************** //


        // Image panel at the top //
        imagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ImageIcon gameImage = new ImageIcon("Tictactoe.png");
        JLabel imageLabel = new JLabel(new ImageIcon(
                        gameImage.getImage().getScaledInstance(
                                300,150,Image.SCALE_SMOOTH)));
        title = new JLabel("Tic-Tac-Toe");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        setIconImage(gameImage.getImage());
        imagePanel.add(title);
        imagePanel.add(imageLabel);
        add(imagePanel, BorderLayout.NORTH);
        // ********************************************************** //

        pack();
        setLocationRelativeTo(null);

        setVisible(true);
    }

    public class MenuListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            if(e.getSource() == playButton){
                // Validate all the different inputs so the game makes sense //
                try{
                    int gridSize,amountOfPlayers,inARowToWin;
                    try{
                        gridSize = Integer.parseInt(chooseGridSize.getText());
                        if(gridSize < 3 || gridSize > 9){
                            throw new InputMismatchException("Grid Size must be between 3 and 9");
                        }
                    } catch (NumberFormatException ex){
                        throw new InputMismatchException("Grid Size must be a number");
                    }

                    try{
                        amountOfPlayers = Integer.parseInt(choosePlayers.getText());
                        if(amountOfPlayers < 1 || amountOfPlayers > 9){
                            throw new InputMismatchException("Amount of players: Must be between 1 and 9");
                        }
                    } catch (NumberFormatException ex){
                        throw new InputMismatchException("Amount of players must be a number");
                    }

                    try{
                        inARowToWin = Integer.parseInt(chooseRule.getText());
                        if(inARowToWin < 1 || inARowToWin > gridSize){
                            throw new InputMismatchException("Row Rule: You have to choose between 1 and " + gridSize);
                        }
                    } catch (NumberFormatException ex){
                        throw new InputMismatchException("Row rule has to be a number");
                    }

                    // Start the game //
                    TicTacToeMenu.this.dispose();
                    Controller controller = new Controller(gridSize,gridSize,amountOfPlayers,inARowToWin);

                } catch (InputMismatchException ex) {
                    JOptionPane.showMessageDialog(
                            TicTacToeMenu.this,
                            ex.getMessage(),
                            "INVALID INPUT",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else if (e.getSource() == exitButton) {
                TicTacToeMenu.this.dispose();
            }
            // ***************************************************************************************** //
        }
    }
}
