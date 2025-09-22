package solver;

public class State {

    /**
     * 
     * @param move - next move to be made
     * @param parent - 
     * @param h - heuristic
     * @param g - current cost 
     */
    public State(State parent, int h, int g){
        

    }

    public int getAStarScore(){
        return aScore;
    }

    public void setMove(char move){
        this.move = move;
    }

    private char move;
    private State parent;
    private int aScore; // a star score
    
}
