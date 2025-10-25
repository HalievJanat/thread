package ru.halievjanat.livelock;

import ru.halievjanat.PrintSynchronizer;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PrintSynchronizerLiveLock implements PrintSynchronizer {
    private final Lock lock1 = new ReentrantLock();
    private final Lock lock2 = new ReentrantLock();
    private boolean shouldPrintOne = true;
    private int current = 0;
    private final int endExecution = 10;

    @Override
    public void printOne() throws InterruptedException {
        while (current < endExecution) {
            System.out.println("Thread-1: пытается захватить lock1");
            if (lock1.tryLock()) {
                System.out.println("Thread-1: захватил lock1");
                try {
                    Thread.sleep(500);
                    System.out.println("Thread-1: пытается захватить lock2");
                    if (lock2.tryLock()) {
                        System.out.println("Thread-1: захватил lock2");
                        try {
                            if (shouldPrintOne) {
                                System.out.printf("%d: 1\n", current);
                                Thread.sleep(200);
                                shouldPrintOne = false;
                            }
                        } finally {
                            lock2.unlock();
                            System.out.println("Thread-1: освободил lock2");
                        }
                    } else {
                        System.out.println("Не удалось Thread-1 захватить lock2");
                    }
                } finally {
                    lock1.unlock();
                    System.out.println("Thread-1: освободил lock1");
                }
            } else {
                System.out.println("Не удалось Thread-1 захватить lock1");
            }
        }
    }

    @Override
    public void printTwo() throws InterruptedException {
        while (current < endExecution) {
            System.out.println("Thread-2: пытается захватить lock2");
            if (lock2.tryLock()) {
                System.out.println("Thread-2: захватил lock2");
                try {
                    Thread.sleep(500);
                    System.out.println("Thread-2: пытается захватить lock1");
                    if (lock1.tryLock()) {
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
                            System.out.println("Thread-2: освободил lock1");
                        }
                    } else {
                        System.out.println("Не удалось Thread-2 захватить lock1");
                    }
                } finally {
                    lock2.unlock();
                    System.out.println("Thread-2: освободил lock2");
                }
            } else {
                System.out.println("Не удалось Thread-2 захватить lock2");
            }
        }
    }
}
