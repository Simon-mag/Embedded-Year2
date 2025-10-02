import java.util.ArrayList;

public class Controller{
    private ArrayList<Player> players = new ArrayList<>();
    private final TicTacToeView ticTacToeView;
    private final RuleEngine ruleEngine;

    Controller(){
        ticTacToeView = new TicTacToeView(this);
        ruleEngine = new RuleEngine(this,3,3);
        addPlayers();
    }



    private void addPlayers(){
        players.add(new Player("X"));
        players.add(new Player("0"));
    }
}
