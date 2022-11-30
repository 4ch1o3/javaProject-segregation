public class SegregationDemo {
    public static void main(String[] args) {
        int size = 25;
        double emptyRate = 0.2;
        double tolerance = 0.3;
        boolean diversity = false;

        Segregation sim = new Segregation(size, emptyRate);
        sim.updateState(tolerance, diversity);
        sim.printStep(0);
        for(int n=0; n<1; n++) {
            // sim.move();
            sim.updateState(tolerance, diversity);
            sim.printStep(n+1);

            int[] counts = sim.countStates();
            if(counts[State.UNHAPPY.ordinal()] == 0)
                break;
        }
    }
}