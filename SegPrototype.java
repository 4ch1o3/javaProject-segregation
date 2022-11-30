import java.util.Random;

public class SegPrototype {
    private House[][] city;
    private int size = 4;

    public SegPrototype(int size, double emptyRate) {
        this.city = new House[size][size];
        
        // making an array to allocate prob afterwards

        // 수정중 : ArrayList shuffle로 겹치지 않는 랜덤 정수 뽑아서 무작위 좌표에 HEAD, TAIL, EMPTY 부여할 예정
        Random rand = new Random();
        double[] probgiver = new double[size*size];

        for(int i=0; i<size*size*emptyRate; i++) {
            // probgiver[i] = 1;
        }
        for(int i=(int) (size*size*emptyRate); i<size*size; i++) {
            // probgiver[i] = rand.nextDouble(1);
        }

        // initialize each house with type empty
        for(int r=0; r<this.size; r++) {
            for(int c=0; c<this.size; c++) {
                rand.nextInt(size*size);


            }
        }
    }
}
