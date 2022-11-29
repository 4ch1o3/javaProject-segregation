import java.util.Random;

public class House {
    private Type type; // type
    private State state; // state
    private House[] neighbors; // neighbors [N, E, W, S, NE, NW, SE, SW]
    // each is house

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
        int cnt = 0;
        
        for(House i : neighbors) {
            if(i.getType() == this.type)
                cnt++;
        }
        if(diversity == false) {
            if((cnt/8)*0.01 >= tolerance)
                this.state = State.HAPPY;
            else if((cnt/8)*0.01 < tolerance)
                this.state = State.UNHAPPY;
        }
        else if(diversity == true) {
            if((cnt/8)*0.01 >= tolerance && cnt != 8)
                this.state = State.HAPPY;
            else if((cnt/8)*0.01 >= tolerance && cnt != 8)
                this.state = State.UNHAPPY
        }
        else {
            this.state = State.NONE;
        }
    }

    // move to a new place (swap type and state)
    public void moveTo(House other) {
        // this.State = i, other.State = j
        
        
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
        for(House i : neighbors) {
            if(i.getType() == this.type)
                tf = true;
            else
                tf = false;
        }
        return tf;
    }

    // return string representation
    // HEAD 0, TAIL #
    public String toString() {
        switch(this.state)
        {
            case HAPPY :    
                return "0";
            case UNHAPPY :
                return "#";
            // case NONE :
            //     return " ";
            default :
                return " ";
        }
    }
}