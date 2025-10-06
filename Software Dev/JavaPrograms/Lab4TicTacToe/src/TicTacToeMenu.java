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
    private final JLabel title;
    private final JLabel chooseGridSizeLabel;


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

        chooseGridSizeLabel = new JLabel("Choose Grid Size: (3-9)");
        chooseGridSizeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        chooseGridSize = new JTextField();
        chooseGridSize.setPreferredSize(new Dimension(200, 30));
        chooseGridSize.setMinimumSize(new Dimension(100, 30));
        chooseGridSize.setFont(new Font("Arial", Font.BOLD, 20));

        // Row 1: Grid Size //
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.EAST;
        textFieldPanel.add(chooseGridSizeLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        textFieldPanel.add(chooseGridSize, gbc);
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

        // Make the buttons react correctly to Enter key //
//        playButton.getInputMap(JComponent.WHEN_FOCUSED)
//                .put(KeyStroke.getKeyStroke("ENTER"), "pressed");
//        playButton.getActionMap()
//                .put("pressed", new AbstractAction() {
//                    @Override
//                    public void actionPerformed(ActionEvent e) {
//                        playButton.doClick();
//                    }});
//        exitButton.getInputMap(JComponent.WHEN_FOCUSED)
//                .put(KeyStroke.getKeyStroke("ENTER"), "pressed");
//        exitButton.getActionMap()
//                .put("pressed", new AbstractAction() {
//                    @Override
//                    public void actionPerformed(ActionEvent e) {
//                        exitButton.doClick();
//                    }});
//        // ********************************************************** //

        pack();
        setLocationRelativeTo(null);

        setVisible(true);
    }

    public class MenuListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            if(e.getSource() == playButton){
                try{
                    int gridSize = Integer.parseInt(chooseGridSize.getText());
                    if(validateGridInput(gridSize)){
                        int amountOfPlayers = Integer.parseInt(JOptionPane.showInputDialog("Enter number of players:"));
                        TicTacToeMenu.this.dispose();
                        Controller controller = new Controller(
                                gridSize,
                                gridSize,
                                amountOfPlayers
                        );
                    }
                    else
                        throw new InputMismatchException("Invalid Grid Size");

                } catch (NumberFormatException | InputMismatchException ex) {
                    JOptionPane.showMessageDialog(TicTacToeMenu.this,
                            "Invalid input: " + chooseGridSize.getText() ,
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            } else if (e.getSource() == exitButton) {
                TicTacToeMenu.this.dispose();
            }
        }

        private boolean validateGridInput(int input){
            return (input > 2 && input < 10);
        }
    }
}
