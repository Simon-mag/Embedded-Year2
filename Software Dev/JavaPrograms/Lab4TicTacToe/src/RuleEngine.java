import java.util.ArrayList;

public class RuleEngine {

    private ArrayList<Player> players;
    private int currentPlayerIndex;
    private Board board;

    RuleEngine(ArrayList<Player> players,int rows, int columns){
        this.players = players;
        board = new Board(rows, columns);
        currentPlayerIndex = 0;
    }

    public void executeMove(int row, int col) throws RuntimeException{
        Player currentPlayer = getCurrentPlayer();

        if(board.isEmpty(row,col)){
            board.move(currentPlayer.getSymbol(), row, col);
            //check if the player won
            if(board.isWinningMove(currentPlayer, row, col))
                updateScore(currentPlayer);

            nextTurn();

        } else {
            throw new RuntimeException("Can't place marker here!");
        }
    }


    private void updateScore(Player player){player.increaseScore();}
    private void nextTurn(){currentPlayerIndex =  (currentPlayerIndex + 1) % players.size();}

    public Player getCurrentPlayer(){return players.get(currentPlayerIndex);}
    public Board getBoard(){return board;}
}
