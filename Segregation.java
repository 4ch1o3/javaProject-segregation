import java.util.Random;

public class Segregation {
    // city
    private boolean diversity;

    private House[][] city;
    private int size = 25;

    private double emptyRate;
    private double headProb;
    private double tailProb;

    // construct a city of size x size houses
    // each house is empty w.p emptyRate
    // each occupied house is HEADS w.p 0.5 and TAILS w.p 0.5
    public Segregation(int size, double emptyRate) {
        city = new House[size][size];
        this.size = size;
        this.emptyRate = emptyRate;
        this.headProb = (1-emptyRate*0.01)*0.5;
        this.tailProb = (1-emptyRate*0.01)*0.5;

        System.out.println(city);
        System.out.println(size);
        System.out.println(headProb+", "+tailProb);
    }

    // update the state of each house
    public void updateState(double tolerance, boolean diversity) {
        double t = tolerance;
        this.diversity = diversity;
        
        int r = new Random().nextInt(this.size); // row
        int c = new Random().nextInt(this.size); // column
        // random num in between 0 to this.size

        // House[r][c]
    }

    // move to a randomly chosen empty house if a house is unhappy
    public void move() {
        int r = new Random().nextInt(this.size); // row
        int c = new Random().nextInt(this.size);
        House.moveTo(city[r][c]);
    }

    // return an array of type counts
    // [HEADS, TAILS, EMPTY]
    public int[] countTypes() {
        int[] types = new int[3];
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                switch(getTypeAt(r, c)) {
                    case HEADS :
                        types[1]++;
                    case TAILS :
                        types[2]++;
                    case EMPTY :
                        types[3]++;
                }
            }
        }
        return types;
        // System.out.println(types.toString);
    }

    // return an array of state counts
    // [NONE, UNHAPPY, HAPPY]
    public int[] countStates() {
        int[] states = new int[3];
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                switch(getStateAt(r, c)) {
                    case NONE :
                        states[0]++;
                    case UNHAPPY :
                        states[1]++;
                    case HAPPY :
                        states[2]++;
                }
            }
        }
        System.out.println(states);
        return states;
    }

    // return the number of segregated houses
    public int countSegregated() {
        int countSeg = 0;
        
        return countSeg;
    }

    // return the house type at [r, c]
    public Type getTypeAt(int r, int c) {
        return city[r][c].getType();
    }

    // return the house state at [r, c]
    public State getStateAt(int r, int c) {
        return city[r][c].getState();
    }

    // // print the types of houses: size x size
    // public void printCity() {

    // }

    // // print the statistics and the types of houses
    // // step (empty / unhappy / happy / segregated)
    // public void printStep(int n) {

    // }
}