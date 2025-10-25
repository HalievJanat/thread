package ru.halievjanat.sequentialoutput;

import ru.halievjanat.PrintSynchronizer;
import ru.halievjanat.thread.PrintOneRunnable;
import ru.halievjanat.thread.PrintTwoRunnable;

public class MainSequential {
    public static void main(String[] args) {
        PrintSynchronizer printSynchronizer = new PrintSynchronizerSequential();
        Runnable oneRunnable = new PrintOneRunnable(printSynchronizer);
        Thread thread1 = new Thread(oneRunnable);
        thread1.start();
        Runnable twoRunnable = new PrintTwoRunnable(printSynchronizer);
        Thread thread2 = new Thread(twoRunnable);
        thread2.start();
    }
}
