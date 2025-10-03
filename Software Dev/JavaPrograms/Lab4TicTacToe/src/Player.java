import javax.swing.*;

public class Player {

    private Controller controller;
    private int score;
    private String symbol;


    Player(String symbol){
        score = 0;
        this.symbol = symbol;
    }

    public void makeMove(int row, int col, RuleEngine ruleEngine) throws RuntimeException{
        try {
            ruleEngine.executeMove(row, col);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    void increaseScore(){++score;}
    void resetScore(){score = 0;}

    String getSymbol(){return symbol;}

    void setSymbol(String newSymbol){symbol = newSymbol;}

}
