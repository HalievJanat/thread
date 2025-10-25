package ru.halievjanat.sequentialoutput;

import ru.halievjanat.PrintSynchronizer;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PrintSynchronizerSequential implements PrintSynchronizer {
    private final Lock lock = new ReentrantLock();
    private final Condition printOneCondition = lock.newCondition();
    private final Condition printTwoCondition = lock.newCondition();
    private boolean shouldPrintOne = true;
    private int current = 0;
    private final int endExecution = 10;

    @Override
    public void printOne() throws InterruptedException{
        lock.lock();
        try {
            while (current < endExecution) {
                if (!shouldPrintOne) {
                    printOneCondition.await();
                    continue;
                }
                System.out.printf("%d: 1\n", current);
                Thread.sleep(200);
                shouldPrintOne = false;
                printTwoCondition.signal();
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void printTwo() throws InterruptedException{
        lock.lock();
        try {
            while (current < endExecution) {
                if (shouldPrintOne) {
                    printTwoCondition.await();
                    continue;
                }
                System.out.printf("%d: 2\n", current++);
                Thread.sleep(200);
                shouldPrintOne = true;
                printOneCondition.signal();
            }
        } finally {
            lock.unlock();
        }
    }
}
