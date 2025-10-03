import java.util.ArrayList;

public class Controller{

    private final TicTacToeView ticTacToeView;
    private final RuleEngine ruleEngine;

    Controller(){
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player("X"));
        players.add(new Player("0"));

        ticTacToeView = new TicTacToeView(this);
        ruleEngine = new RuleEngine(players,3,3);
    }


}
