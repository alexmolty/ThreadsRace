package Race;

import cli.ConsoleInputOutput;
import cli.InputOutput;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ThreadRace {
    private static int currentPlace;
    private static final Object lock = new Object();


    public static void main(String[] args) {
        InputOutput inOut = new ConsoleInputOutput();
        inOut.outputLine("Welcome to the Race!");
        try {
            int threadsCount = inOut.inputInteger("Enter number of threads to run");
            int iterations = inOut.inputInteger("Enter number of iterations to run");
            List<ThreadParticipant> listOfThreads = runRace(threadsCount, iterations);
            List<ThreadParticipant> sortedThreads = sortWinners(listOfThreads);
            printWinners(sortedThreads);
        } catch (RuntimeException _) {

        }
    }
    public static int getNextPlace() {
        synchronized (lock) {
            int nextPlace = currentPlace;
            currentPlace++;
            return nextPlace;
        }
    }

    public static List<ThreadParticipant> runRace(int threadsCount, int iterations) {

        System.out.println("Race started!");
        ThreadParticipant[] threads = new ThreadParticipant[threadsCount];
        List<ThreadParticipant> listOfThreads = new ArrayList<ThreadParticipant>();
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new ThreadParticipant("Thread #" + (i + 1), iterations);
            threads[i].start();
        }
        for (ThreadParticipant thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            listOfThreads.add(thread);
        }
        return listOfThreads;
    }

    public static List<ThreadParticipant> sortWinners(List<ThreadParticipant> participants) {
        return participants.stream().sorted(
                Comparator.comparing(ThreadParticipant::getPlace)
        ).toList();
    }

    public static void printWinners(List<ThreadParticipant> winners) {
        int place = 0;
        System.out.print("""
                Race results:
                --------------------------------
                Place | Thread number | Time
                --------------------------------
                """);
        for (ThreadParticipant thread : winners) {
            ++place;
            System.out.println(place + "\t  |" + thread);
        }
        System.out.println("Congratulations to " + winners.getFirst().getName() + " winner!");
    }
}
