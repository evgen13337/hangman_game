package ru.evg.hangman;

public class MyRandom {
    static final int A = 31;
    static final int C = 7;
    static final int M = 30;

    public int nextInt(int currentValue) {
        int x = (A * currentValue + C) % M;
        currentValue = x;
        return currentValue + 1;
    }
}
