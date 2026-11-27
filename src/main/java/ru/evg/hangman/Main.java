package ru.evg.hangman;

public class Main {
    public static void main(String[] args) {
        MyRandom myRandom = new MyRandom(0);
        GameField gallows = new GameField();
        gallows.drowGallows();
        gallows.setGallows(2, 3, gallows.getHead());
        gallows.setGallows(3, 3, gallows.getBody());
        gallows.setGallows(4, 3, gallows.getBody());
        gallows.setGallows(5, 2, gallows.getLimbsL());
        gallows.setGallows(5, 4, gallows.getLimbsR());
        gallows.setGallows(3, 2, gallows.getLimbsL());
        gallows.setGallows(3, 4, gallows.getLimbsR());
        gallows.drowGallows();
    }
}
