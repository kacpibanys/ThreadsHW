package com.example.ThreadsHW.Task4;

public class BankAccount {

    private final Long id;
    private long balanceGr;                 // saldo w GROSZACH

    public BankAccount(Long id, long initialPln) {
        // TODO: zapamiętaj id, przelicz złote na grosze
        this.id = id;
        this.balanceGr = initialPln / 100;
    }

    public synchronized void deposit(long amountGr) {
        // TODO: odrzuć amountGr <= 0 (IllegalArgumentException), dodaj do salda

    }

    public synchronized void withdraw(long amountGr) {
        // TODO: odrzuć amountGr <= 0; jeśli brakuje środków -> InsufficientFundsException;
        //       w przeciwnym razie odejmij
    }

    public synchronized long getBalanceGr() {
        // TODO
        return 0;
    }

    public Long getId() {
        return id;                          // pole final – synchronizacja niepotrzebna
    }
}