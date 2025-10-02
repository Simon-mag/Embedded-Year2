import javax.swing.*;

public class Player {

    private Controller controller;
    private int score;
    private String symbol;

    Player(String symbol){
        score = 0;
        this.symbol = symbol;
    }

    void executeMove(JButton buttonPressed){
        //RuleEngine
    }

    void increaseScore(){++score;}
    void resetScore(){score = 0;}

    String getSymbol(){return symbol;}

    void setSymbol(String newSymbol){symbol = newSymbol;}
}
