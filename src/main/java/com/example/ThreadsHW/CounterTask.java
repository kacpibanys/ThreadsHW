package com.example.ThreadsHW;

public class CounterTask implements Runnable {

    private final int number;              // numer TEGO wątku – przekazany w konstruktorze

    public CounterTask(int number) {
        // TODO
        this.number = number;
    }

    @Override
    public void run() {
        // TODO: wypisz numer, potem pętla 1..10 z Thread.sleep(100)
        System.out.println("Counter task " + number + " started");
        for (int i = 1; i <= 10; i++) {
            try {
                System.out.println(i + "->" + Thread.currentThread().getName());
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Runtime exception");
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // TODO: utwórz N wątków, uruchom je, poczekaj na wszystkie, wypisz komunikat końcowy

        int n = 5;
        Thread[] threads = new Thread[n];
        for (int i = 0; i < n; i++) {
            threads[i] = new Thread(new CounterTask(i));
        }

        for (Thread t : threads) t.start();    // najpierw uruchom WSZYSTKIE
        for (Thread t : threads) t.join();     // dopiero potem czekaj na WSZYSTKIE
        System.out.println("--------------Finito");

    }
}