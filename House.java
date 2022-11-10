public enum State {
    NONE,
    UNHAPPY,
    HAPPY;
}

public enum Type {
    HEADS,
    TAILS,
    EMPTY;
}

public class House {
    private Type type; // type
    private State state; // state
    private House[] neighbors; // neighbors

    // constructor
    public House(Type type) { }

    // neighbors (N, E, W, S, NE, NW, SE, SW)
    public void setNeighbors(House[] neighbors) { }

    // update state
    // unhappy if # of neighbors is 0 or
    //            # of alike < # of neighbors * tolerance
    // unhappy if diversity is true and
    //            all the neighbors(>1) are like this
    public void updateState(double tolerance, boolean diversity) { }

    // move to a new place (swap type and state)
    public void moveTo(House other) { }

    // return type
    public Type getType() { }
    public boolean isEmpty() { }

    // return state
    public State getState() { }
    public boolean isHappy() { }
    public boolean isUnhappy() { }

    // return true if all neighbors are like this
    public boolean isSegregated() { }

    // return string representation
    // HEAD 0, TAIL #
    public String toString() { }
}
