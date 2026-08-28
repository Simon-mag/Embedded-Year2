import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;


public class Controller{

    private final TicTacToeView ticTacToeView;
    private final RuleEngine ruleEngine;

    Controller(int rows, int cols, int amountOfPlayers, int inARowToWin){
//      int rows = 3; int cols = 3; int amountOfPlayers = 2; int inARowToWin = 3;
        this.ruleEngine = new RuleEngine(
                createPlayers(amountOfPlayers),
                rows,
                cols,
                inARowToWin
        );
        this.ticTacToeView = new TicTacToeView(
                this,
                rows,
                cols
        );
    }

    public void buttonClicked(ActionEvent event){
        GameButton clickedButton = (GameButton)event.getSource();
        Player currentPlayer = ruleEngine.getCurrentPlayer();
        int currentPlayerNumber = currentPlayer.getNumber();

        try {
            ruleEngine.executeMove(clickedButton.getRow(), clickedButton.getCol());
            ticTacToeView.renderBoard(ruleEngine.getBoard());

            //check if someone won//
            if (ruleEngine.checkForWinner(currentPlayer)) {
                ticTacToeView.displayMessage("Player " + currentPlayerNumber + " wins!");
                ruleEngine.updateScore(currentPlayer);
                ticTacToeView.updateScore(
                        currentPlayerNumber,
                        currentPlayer.getScore());
                ruleEngine.getBoard().resetBoard();
                ticTacToeView.renderBoard(ruleEngine.getBoard());
            }

            // Check if it was a draw, otherwise progress turn and update UI //
            if (ruleEngine.checkIsDraw()) {
            ruleEngine.getBoard().resetBoard();
            ticTacToeView.displayMessage("It's a tie!");
            } else {
                ruleEngine.nextTurn();
                ticTacToeView.setPlayerTurnText(
                        ruleEngine.getCurrentPlayer().getNumber(),
                        ruleEngine.getCurrentPlayer().getSymbol());
            }

        } catch (RuntimeException e){
            ticTacToeView.displayError(e.getMessage());
        }
    }

    private ArrayList<Player> createPlayers(int amountOfPlayers){
        ArrayList<Player> players = new ArrayList<>();
        for(int i = 1; i <= amountOfPlayers; ++i){
            String symbol = String.valueOf((char) ('A' + i - 1));
            players.add(new Player(i, symbol));
        }
        return players;
    }

    public RuleEngine getRuleEngine(){return ruleEngine;}
}
