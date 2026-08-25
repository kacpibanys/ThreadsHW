package com.example.ThreadsHW.Task4;

/** Nieoznaczony (unchecked) – nie zmusza do try/catch w każdej lambdzie. */
public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(Long accountId, long balanceGr, long requestedGr) {
        // TODO: super(...) z czytelnym komunikatem zawierającym wszystkie trzy wartości
        super("Account ID " + accountId + ": insufficient funds. Balance: " + balanceGr + " gr, requested: " + requestedGr + " gr");
    }
}