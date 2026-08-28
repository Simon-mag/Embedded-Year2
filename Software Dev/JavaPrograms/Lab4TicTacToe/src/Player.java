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

    void increaseScore(){++score;}
    int getScore(){return score;}
    int getNumber(){return number;}
    String getSymbol(){return symbol;}

}
