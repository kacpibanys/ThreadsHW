package com.example.ThreadsHW;

import java.util.Arrays;

public class ParallelSum {

    private static final int SIZE = 1_000_000;
    private static final int PARTS = 4;

    /** Zadanie liczące sumę fragmentu [from, to) i zapisujące ją pod swój indeks. */
    static class PartialSumTask implements Runnable {
        private final int[] data;
        private final int from;             // włącznie
        private final int to;               // wyłącznie
        private final long[] results;       // WSPÓLNA tablica wyników
        private final int index;            // MÓJ i tylko mój indeks w results

        // TODO: konstruktor
        PartialSumTask(int[] data, int from, int i, long[] results, int index) {
            this.data = data;
            this.from = from;
            to = i;
            this.results = results;
            this.index = index;
        }

        @Override
        public void run() {
            // TODO: policz sumę data[from..to) i zapisz do results[index]
            long sum = 0;
            for (int i = from; i < to; i++) {
                sum += data[i];
            }
            results[index] = sum;
        }
    }

    static long sequentialSum(int[] data) {
        // TODO: zwykła pętla, wynik odniesienia
        return Arrays.stream(data).mapToLong(intToLong -> intToLong).sum();
    }

    public static void main(String[] args) throws InterruptedException {
        // TODO: wypełnij tablicę, podziel na PARTS, uruchom wątki, poczekaj, zsumuj, porównaj
        int[] data = new int[SIZE];
        long[] results = new long[PARTS];
        java.util.Random random = new java.util.Random();

        for (int i = 0; i < SIZE; i++) {
            data[i] = random.nextInt(100);
        }

        int chunkSize = SIZE / PARTS;
        Thread[] threads = new Thread[PARTS];


        for (int i = 0; i < PARTS; i++) {
            int from = i * chunkSize;
            int to = (i + 1) * chunkSize;
            threads[i] = new Thread(new PartialSumTask(data, from, to, results, i));
            threads[i].start();
        }

        for (Thread t : threads) t.join();


        long sumComp = Arrays.stream(results).sum();
        System.out.println(sumComp);
        System.out.println(sequentialSum(data));
        if (sumComp == sequentialSum(data)) {
            System.out.println("Jest git");
        }
    }
}