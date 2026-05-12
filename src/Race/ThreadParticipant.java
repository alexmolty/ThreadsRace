package Race;

import java.util.Random;

public class ThreadParticipant extends Thread {
    private final int iterations;
    private int place;
    private final Random r = new Random();
    private long duration;


    public ThreadParticipant(String name, int iterations) {
        super(name);
        this.iterations = iterations;
    }

    public long getDuration() {
        return duration;
    }

    public int getPlace() {
        return place;
    }

    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            System.out.println(this.getName());
            randomSleep();
        }
        duration = System.currentTimeMillis() - startTime;
        this.place = ThreadRace.getNextPlace();
    }

    public void randomSleep() {
        try {
            int MILLIS_FROM = 2;
            int MILLIS_TO = 5;
            Thread.sleep(r.nextInt(MILLIS_FROM, MILLIS_TO + 1));
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public String toString() {
        return this.getName() + "\t  | " + duration + "ms";
    }
}
