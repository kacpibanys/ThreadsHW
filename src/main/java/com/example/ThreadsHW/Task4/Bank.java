package com.example.ThreadsHW.Task4;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Bank {

    // TODO: struktura danych przechowująca konta, dostępna po id
    //       (wybór struktury jest częścią zadania – patrz "Co jest czym")
    private final Map<Long, BankAccount> accounts = new ConcurrentHashMap<>();
    //odczyty sie nie blokują

    public void openAccount(long id, long initialPln) {
        // TODO
        accounts.put(id, new BankAccount(id, initialPln));
    }

    /** Atomowy przelew: albo obie strony, albo żadna. NIE może się zakleszczyć. */
    public void transfer(long fromId, long toId, long amountGr) {
        // TODO
        BankAccount from = accounts.get(fromId);
        BankAccount to = accounts.get(toId);

        if (from == null || to == null || fromId == toId || amountGr <= 0) {
            throw new IllegalArgumentException("zle dane");
        }

        BankAccount firstLock;
        BankAccount secondLock;

        if (fromId < toId) {
            firstLock = from;
            secondLock = to;
        } else {
            firstLock = to;
            secondLock = from;
        }

        synchronized (firstLock) {
            synchronized (secondLock) {
                from.withdraw(amountGr);
                to.deposit(amountGr);
            }
        }

    }

    /** Suma sald wszystkich kont w groszach. */
    public long totalBalanceGr() {
        return accounts.values().stream()
                .mapToLong(BankAccount::getBalanceGr)
                .sum();
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        ExecutorService pool = Executors.newFixedThreadPool(8);
        Random random = new Random(42);
        java.util.concurrent.atomic.AtomicInteger failedTransfers = new java.util.concurrent.atomic.AtomicInteger(0);

        for (long id = 1; id <= 10; id++) {
            bank.openAccount(id, 1000L);
        }

        CompletableFuture<?>[] futures = new CompletableFuture<?>[1000];

        for (int i = 0; i < 1000; i++) {
            final long fromId = random.nextInt(10) + 1;

            long candidateTo;
            do {
                candidateTo = random.nextInt(10) + 1;
            } while (candidateTo == fromId);
            final long toId = candidateTo;

            final long amountGr = (100 + random.nextInt(401)) * 100L;

            futures[i] = CompletableFuture.runAsync(() -> {
                try {
                    bank.transfer(fromId, toId, amountGr);
                } catch (InsufficientFundsException e) {
                    failedTransfers.incrementAndGet();
                }
            }, pool);
        }

        CompletableFuture.allOf(futures).join();
        pool.shutdown();

        System.out.println("odrzucone przelewy: " + failedTransfers.get());
        for (long id = 1; id <= 10; id++) {
            System.out.println("Konto ID " + id + ": " + (bank.accounts.get(id).getBalanceGr() / 100.0) + " PLN");
        }

        long total = bank.totalBalanceGr();
        System.out.println("Łączne saldo banku: " + (total / 100.0) + " PLN");

        long expected = 10 * 1000 * 100L;
        if (total != expected) {
            throw new AssertionError("NIEZMIENNIK ZŁAMANY – gdzieś jest race condition!");
        }

        System.out.println("WERDYKT: Niezmiennik zachowany!");
    }
}