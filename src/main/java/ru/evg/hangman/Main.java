package ru.evg.hangman;

public class Main {
    public static void main(String[] args) {
        MyRandom myRandom = new MyRandom(0);
        GameField gallows = new GameField();
        gallows.drowGallows();
        gallows.setGallows(1, 3, gallows.head);
        gallows.setGallows(2, 3, gallows.body);
        gallows.setGallows(3, 3, gallows.body);
        gallows.setGallows(4, 2, gallows.limbsL);
        gallows.setGallows(4, 4, gallows.limbsR);
        gallows.setGallows(2, 2, gallows.limbsL);
        gallows.setGallows(2, 4, gallows.limbsR);
        gallows.drowGallows();
    }
}
