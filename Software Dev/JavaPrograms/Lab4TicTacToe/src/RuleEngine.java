import java.util.ArrayList;

public class RuleEngine {

    private final ArrayList<Player> players;
    private int currentPlayerIndex;
    private final Board board;
    private final int inARowToWin;

    RuleEngine(ArrayList<Player> players,int rows, int cols,int inARowToWin) {
        this.players = players;
        board = new Board(rows, cols);
        currentPlayerIndex = 0;
        this.inARowToWin = inARowToWin;
    }

    public void executeMove(int row, int col) throws RuntimeException{
        Player currentPlayer = getCurrentPlayer();

        if(board.isEmpty(row,col)){
            board.move(currentPlayer.getSymbol(), row, col);
        } else {
            throw new RuntimeException("Can't place marker here!");
        }
    }

    public boolean checkForWinner(Player player){return board.isWinningMove(player.getSymbol(), inARowToWin);}
    public boolean checkIsDraw(){return board.isDraw();}
    public void updateScore(Player player){player.increaseScore();}
    public void nextTurn(){currentPlayerIndex = (currentPlayerIndex + 1) % players.size();}

    public Board getBoard(){return board;}
    public ArrayList<Player> getPlayers() {return players;}
    public Player getCurrentPlayer(){return players.get(currentPlayerIndex);}
}
