import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Segregation {
    // city
    private House[][] city;
    private int size = 25;

    // construct a city of size x size houses
    // each house is empty w.p emptyRate
    // each occupied house is HEADS w.p 0.5 xand TAILS w.p 0.5
    public Segregation(int size, double emptyRate) {
        this.city = new House[size][size];

        // making an arraylist to allocate prob afterwards
        ArrayList<Double> probGiver = new ArrayList<>();

        for(int i=0; i<size*size*emptyRate; i++) {
            probGiver.add(1.0);
        }
        for(int i=(int) (size*size*emptyRate+1); i<size*size; i++) {
            double rand = new Random().nextDouble(1.0);
            probGiver.add(rand);
        }

        // initializing each house in city
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                // shuffles the probGiver
                Collections.shuffle(probGiver);

                if(probGiver.get(c) == 1.0)
                    this.city[r][c] = new House(Type.EMPTY);
                else if(probGiver.get(c) >= 0 && probGiver.get(c) < 0.5) 
                    this.city[r][c] = new House(Type.HEADS);
                else if(probGiver.get(c) >= 0.5 && probGiver.get(c) < 1.0)
                    this.city[r][c] = new House(Type.TAILS);
            }
        }
        
        // setting neighbors
        House[] nb = new House[8];

        // initializing neighbors
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                nb[0] = city[(r+size-1)/size][(c+size)/size]; // neighbor at N
                nb[1] = city[(r+size)/size][(c+size+1)/size]; // neighbor at E
                nb[2] = city[(r+size)/size][(c+size-1)/size]; // neighbor at W
                nb[3] = city[(r+size+1)/size][(c+size)/size]; // neighbor at S
                nb[4] = city[(r+size-1)/size][(c+size+1)/size]; // neighbor at NE
                nb[5] = city[(r+size-1)/size][(c+size-1)/size]; // neighbor at NW
                nb[6] = city[(r+size+1)/size][(c+size+1)/size]; // neighbor at SE
                nb[7] = city[(r+size+1)/size][(c+size-1)/size]; // neighbor at SW
                city[r][c].setNeighbors(nb);
            }
        }
    }

    // update the state of each house
    public void updateState(double tolerance, boolean diversity) {
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                this.city[r][c].updateState(tolerance, diversity);
            }
        }
    }

    private House findEmpty() {
        House randomEmpty = city[0][0]; // initializing
        while(randomEmpty.getType() != Type.EMPTY) {
            int r = new Random().nextInt(this.size);
            int c = new Random().nextInt(this.size);
            randomEmpty = city[r][c]; // find random empty house
        }
        return randomEmpty;
    }

    // move to a randomly chosen empty house if a house is unhappy
    public void move() {
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                if(getStateAt(r, c) == State.UNHAPPY)
                    city[r][c].moveTo(this.findEmpty());
                else
                    continue;
            }
        }
    }

    // return an array of type counts
    // [HEADS, TAILS, EMPTY]
    public int[] countTypes() {
        int[] types = new int[3];

        // initializing
        for (int i = 0; i < 3; i++)
            types[i] = 0;

        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                switch(getTypeAt(r, c)) {
                    case HEADS :
                        types[0]++;
                        break;
                    case TAILS :
                        types[1]++;
                        break;
                    case EMPTY :
                        types[2]++;
                        break;
                }
            }
        }
        return types;
    }

    // return an array of state counts
    // [NONE, UNHAPPY, HAPPY]
    public int[] countStates() {
        int[] states = new int[3];

        // initializing
        for(int i=0; i<3; i++)
            states[i] = 0;

        // counting
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                // System.out.println(getStateAt(r, c));
                switch(getStateAt(r, c)) {
                    case NONE :
                        states[0]++;
                        break;
                    case UNHAPPY :
                        states[1]++;
                        break;
                    case HAPPY :
                        states[2]++;
                        break;
                }
            }
        }
        return states;
    }

    // return the number of segregated houses
    public int countSegregated() {
        int countSeg = 0;
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                if(city[r][c].isSegregated())
                    countSeg++;
            }
        }
        return countSeg;
    }

    // return the house type at [r, c]
    public Type getTypeAt(int r, int c) {
        return this.city[r][c].getType();
    }

    // return the house state at [r, c]
    public State getStateAt(int r, int c) {
        return this.city[r][c].getState();
    }

    // print the types of houses: size x size
    public void printCity() {
        for (int r = 0; r < this.size; r++) {
            for (int c = 0; c < this.size; c++) {
                System.out.print(this.city[r][c].toString());
            }
            System.out.println();
        }
    }

    // print the statistics and the types of houses
    // step (empty / unhappy / happy / segregated)
    public void printStep(int n) {
        System.out.print("===== " + n + " ===== ");
        System.out.print("( ");
        for(int i=0; i<3; i++) {
            System.out.print(this.countStates()[i]);
            System.out.print(" / ");
        }
        System.out.print(this.countSegregated());
        System.out.println(" )");
        
        printCity();
        System.out.println();
    }
}