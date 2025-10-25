package ru.halievjanat.thread;

import ru.halievjanat.PrintSynchronizer;

public class PrintTwoRunnable implements Runnable {
    private final PrintSynchronizer printSynchronizer;

    public PrintTwoRunnable(PrintSynchronizer printSynchronizer) {
        this.printSynchronizer = printSynchronizer;
    }

    @Override
    public void run() {
        try {
            printSynchronizer.printTwo();
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }
}
