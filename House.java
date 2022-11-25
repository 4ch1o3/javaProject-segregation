public class House {
    private Type type; // type
    private State state; // state
    private House[] neighbors; // neighbors

    // constructor
    public House(Type type) {
        this.type = type;
    }

    // neighbors (N, E, W, S, NE, NW, SE, SW)
    public void setNeighbors(House[] neighbors) {
        this.neighbors = neighbors;

    }

    // update state
    // unhappy if # of neighbors is 0 or
    //            # of alike < # of neighbors * tolerance
    // unhappy if diversity is true and
    //            all the neighbors(>1) are like this
    public void updateState(double tolerance, boolean diversity) {
        if(diversity == false) {
                    }
        else {

        }
    }

    // move to a new place (swap type and state)
    public void moveTo(House other) {
        
        
    }

    // return type
    public Type getType() {
        return type;
    }

    public boolean isEmpty() {
        return type == Type.EMPTY;
    }

    // return state
    public State getState() {
        return state;
    }

    public boolean isHappy() {
        return state == State.HAPPY;

    }

    public boolean isUnhappy() {
        return state == State.UNHAPPY;
    }

    // return true if all neighbors are like this
    public boolean isSegregated() {

    }

    // return string representation
    // HEAD 0, TAIL #
    public String toString() {

    }
}