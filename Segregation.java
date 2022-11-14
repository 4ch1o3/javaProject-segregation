public class Segregation {
    // city
    private House[][] city;
    private int size = 25;

    // construct a city of size x size houses
    // each house is empty w.p emptyRate
    // each occupied house is HEADS w.p 0.5 and TAILS w.p 0.5
    public Segregation(int size, double emptyRate) {

    }

    // update the state of each house
    public void updateState(double tolerance, boolean diversity) {

    }

    // move to a randomly chosen empty house if a house is unhappy
    public void move() {

    }

    // return an array of type counts
    // [HEADS, TAILS, EMPTY]
    public int[] countTypes() {

    }
    // return an array of state counts
    // [NONE, UNHAPPY, HAPPY]
    public int[] countStates() {

    }

    // return the number of segregated houses
    public int countSegregated() {

    }

    // return the house type at [r, c]
    public Type getTypeAt(int r, int c) {
    
    }

    // return the house state at [r, c]
    public State getStateAt(int r, int c) {

    }

    // print the types of houses: size x size
    public void printCity() {

    }

    // print the statistics and the types of houses
    // step (empty / unhappy / happy / segregated)
    public void printStep(int n) {

    }
}