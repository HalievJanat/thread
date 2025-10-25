package ru.halievjanat.thread;

import ru.halievjanat.PrintSynchronizer;

public class PrintOneRunnable implements Runnable {
    private final PrintSynchronizer printSynchronizer;

    public PrintOneRunnable(PrintSynchronizer printSynchronizer) {
        this.printSynchronizer = printSynchronizer;
    }

    @Override
    public void run() {
        try {
            printSynchronizer.printOne();
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }
}
