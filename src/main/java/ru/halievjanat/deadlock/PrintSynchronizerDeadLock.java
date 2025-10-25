package ru.halievjanat.deadlock;

import ru.halievjanat.PrintSynchronizer;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PrintSynchronizerDeadLock implements PrintSynchronizer {
    private final Lock lock1 = new ReentrantLock();
    private final Lock lock2 = new ReentrantLock();
    private boolean shouldPrintOne = true;
    private int current = 0;
    private final int endExecution = 10;

    @Override
    public void printOne() throws InterruptedException {
        while (current < endExecution) {
            System.out.println("Thread-1: пытается захватить lock1");
            lock1.lock();
            System.out.println("Thread-1: захватил lock1");
            try {
                System.out.println("Thread-1: пытается захватить lock2");
                lock2.lock();
                System.out.println("Thread-1: захватил lock2");
                try {
                    if (shouldPrintOne) {
                        System.out.printf("%d: 1\n", current);
                        Thread.sleep(200);
                        shouldPrintOne = false;
                    }
                } finally {
                    lock2.unlock();
                }
            } finally{
                lock1.unlock();
            }
        }
    }

    @Override
    public void printTwo() throws InterruptedException{
        while (current < endExecution) {
            System.out.println("Thread-2: пытается захватить lock2");
            lock2.lock();
            System.out.println("Thread-2: захватил lock2");
            try {
                System.out.println("Thread-2: пытается захватить lock1");
                lock1.lock();
                System.out.println("Thread-2: захватил lock1");
                try {
                    if (!shouldPrintOne) {
                        System.out.printf("%d: 2\n", current);
                        Thread.sleep(200);
                        current++;
                        shouldPrintOne = true;
                    }
                } finally {
                    lock1.unlock();
                }

            } finally {
                lock2.unlock();
            }
        }
    }
}
