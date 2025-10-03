public class RuleEngine {

    private Controller controller;
    private Board board;
    private String rules;

    RuleEngine(Controller controller,int rows, int columns){
        board = new Board(rows, columns);
    }

    public void executeMove(int r, int c){

    }

    public void updateScore(){}

    public void changeTurn(){}
}
