package lms;

public class RaceDemo {
    private static volatile int unsafe;
    private static int safe;
    private static final int TIMES = 1_000_000;

    private static synchronized void incrementSafe() {
        safe++;
    }

    private static void runThreads(Runnable task)
            throws InterruptedException {
        Thread a = new Thread(task);
        Thread b = new Thread(task);
        a.start();
        b.start();
        a.join();
        b.join();
    }

    public static void main(String[] args)
            throws InterruptedException {

        for (int run = 1; run <= 5; run++) {
            unsafe = 0;
            safe = 0;

            runThreads(() -> {
                for (int i = 0; i < TIMES; i++) unsafe++;
            });

            runThreads(() -> {
                for (int i = 0; i < TIMES; i++) incrementSafe();
            });

            System.out.println("Run " + run);
            System.out.println("Expected       : 2000000");
            System.out.println("Unsynchronized : " + unsafe);
            System.out.println("Synchronized   : " + safe);
            System.out.println();
        }
    }
}