// import java.util.Random;

public class House {
    private Type type; // type
    private State state; // state
    private House[] neighbors; // neighbors [N, E, W, S, NE, NW, SE, SW]
    // each is house

    // constructor
    public House(Type type) {
        this.type = type;
        this.state = State.NONE;
    }

    // neighbors (N, E, W, S, NE, NW, SE, SW)
    // Segregation class에서 set한 neighbors 를 매개
    public void setNeighbors(House[] neighbors) {
        this.neighbors = neighbors;
    }

    // update state
    // unhappy if # of neighbors is 0 or
    // # of alike < # of neighbors * tolerance
    // unhappy if diversity is true and
    // all the neighbors(>1) are like this
    public void updateState(double tolerance, boolean diversity) {
        int cnt = 0; // opposite type

        for (int i = 0; i < this.neighbors.length; i++) {
            if (this.neighbors[i].getType() == this.type) {
            } else if (this.neighbors[i].getType() == Type.EMPTY) {
            } else
                cnt++;
        }
        if (this.type == Type.EMPTY)
            this.state = State.NONE;
        else {
            if (diversity == false) {
                if ((cnt / 8.0) > tolerance)
                    this.state = State.UNHAPPY;
                else
                    this.state = State.HAPPY;
            } else if (diversity == true) {
                if ((cnt / 8.0) > tolerance && cnt != 8)
                    this.state = State.UNHAPPY;
                else
                    this.state = State.HAPPY;
            }
        }
    }

    // move to a new place (swap type and state)
    public void moveTo(House other) {
        // this.State = i, other.State = j

        if (this.type == Type.EMPTY)
            other.type = Type.EMPTY;
        else if (this.type == Type.HEADS)
            other.type = Type.HEADS;
        else
            other.type = Type.TAILS;

        if (this.state == State.NONE)
            other.state = State.NONE;
        else if (this.state == State.HAPPY)
            other.state = State.HAPPY;
        else
            other.state = State.UNHAPPY;

        this.state = State.NONE;
        this.type = Type.EMPTY;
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
        boolean tf = false;
        if (this.type == Type.EMPTY)
            return tf;
        else {
            for (House i : neighbors) {
                if (i.getType() == this.type || i.getType() == Type.EMPTY) {
                    tf = true;
                    continue;
                } else {
                    tf = false;
                    break;
                }
            }
        }
        return tf;
    }

    // return string representation
    // HEAD 0, TAIL #
    public String toString() {
        switch (this.type) {
            case HEADS:
                return "0";
            case TAILS:
                return "#";

            default:
                return " ";
        }
    }
}