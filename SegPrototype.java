import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class SegPrototype {
    private House[][] city;
    private int size = 4;

    public SegPrototype(int size, double emptyRate) {
        this.city = new House[size][size];
        
        // making an array to allocate prob afterwards
        ArrayList<Double> probGiver = new ArrayList<>();

        for (int i = 0; i < size * size * emptyRate; i++) {
            probGiver.add(1.0);
        }
        for (int i = (int) (size * size * emptyRate + 1); i < size * size; i++) {
            double rand = new Random().nextDouble(1.0);
            probGiver.add(rand);
        }

        // initializing each house in city
        for (int r = 0; r < this.size; r++) {
            for (int c = 0; c < this.size; c++) {
                // shuffles the probGiver
                Collections.shuffle(probGiver);

                if (probGiver.get(c) == 1.0)
                    this.city[r][c] = new House(Type.EMPTY);
                else {
                    if (probGiver.get(c) >= 0 && probGiver.get(c) < 0.5)
                        this.city[r][c] = new House(Type.HEADS);
                    else if (probGiver.get(c) >= 0.5 && probGiver.get(c) < 1.0)
                        this.city[r][c] = new House(Type.TAILS);
                }
            }
        }
    }
}
