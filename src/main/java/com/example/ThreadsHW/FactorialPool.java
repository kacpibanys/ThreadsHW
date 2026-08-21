package com.example.ThreadsHW;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FactorialPool {

    private static final int POOL_SIZE = 4;
    private static final int MAX_N = 20;

    /** Liczy n! i zwraca wynik; w środku losowy sleep 100–500 ms. */
    static BigInteger factorial(int n) {
        // TODO
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++)
            result = result.multiply(BigInteger.valueOf(i));

        int sleepTime = java.util.concurrent.ThreadLocalRandom.current().nextInt(100, 501);

        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            System.out.println("Sleep interrupted");
            throw new RuntimeException(e);
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(POOL_SIZE);
        List<Future<BigInteger>> futures = new ArrayList<>();

        // TODO 1: dla każdego n złóż zadanie do puli i zapamiętaj Future
        for (int i = 1; i <= MAX_N; i++) {
            final int currentN = i;
            Future<BigInteger> future = pool.submit(() -> factorial(currentN));
            futures.add(future);
        }
        // TODO 2: w DRUGIEJ pętli odbierz wyniki i wypisz "n -> wynik"
        for (int i = 0; i < futures.size(); i++) {
            int n = i + 1; // Nasza lista ma indeksy od 0, a 'n' zaczyna się od 1
            BigInteger result = futures.get(i).get();
            System.out.println(n + " -> " + result);
        }

        // TODO 3: zamknij pulę
        pool.shutdown();
    }
}