import javax.swing.*;

public class Player {

    private int score;
    private final String symbol;
    private final int number;


    Player(int number,String symbol){
        score = 0;
        this.symbol = symbol;
        this.number = number;
    }

    public void makeMove(int row, int col, RuleEngine ruleEngine) throws RuntimeException {
        ruleEngine.executeMove(row, col);
    }

    void increaseScore(){++score;}
    //void resetScore(){score = 0;}

    int getScore(){return score;}
    int getNumber(){return number;}
    String getSymbol(){return symbol;}
    //void setSymbol(String newSymbol){symbol = newSymbol;}

}
