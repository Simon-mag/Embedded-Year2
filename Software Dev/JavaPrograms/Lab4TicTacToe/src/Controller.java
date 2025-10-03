import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;


public class Controller{

    private final TicTacToeView ticTacToeView;
    private final RuleEngine ruleEngine;

    Controller(int rows,int cols){
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player(1, "X"));
        players.add(new Player(2, "0"));

        ruleEngine = new RuleEngine(players,rows,cols);
        ticTacToeView = new TicTacToeView(this);
    }

    public void buttonClicked(ActionEvent event){
        GameButton clickedButton = (GameButton)event.getSource();
        Player currentPlayer = ruleEngine.getCurrentPlayer();
        int currentPlayerNumber = currentPlayer.getNumber();

        try {
            // try to make a move //
            currentPlayer.makeMove(
                    clickedButton.row,
                    clickedButton.col,
                    ruleEngine
            );
            //check if someone won//
            if(ruleEngine.getBoard().isWinningMove(
                    currentPlayer,
                    clickedButton.row,
                    clickedButton.col)
            ){
                ticTacToeView.displayMessage("Player " + currentPlayerNumber + " wins!");
                ruleEngine.updateScore(currentPlayer);
                ticTacToeView.updateScore(
                        currentPlayerNumber,
                        currentPlayer.getScore()
                );
                // Reset Board
                ruleEngine.getBoard().resetBoard();
            }
            ruleEngine.nextTurn();

            // Update player Turn label //
            ticTacToeView.setPlayerTurnText(
                    ruleEngine.getCurrentPlayer().getNumber(),
                    ruleEngine.getCurrentPlayer().getSymbol()
            );

        } catch (RuntimeException e){
            ticTacToeView.displayError(e.getMessage());
        }
    }

    public void addButtonToBoard(JButton button, int row, int col){
        ruleEngine.getBoard().getGameGrid()[row][col] = button;
    }


}
