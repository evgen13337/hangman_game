package ru.evg.hangman;

public class Main {
    static MyRandom myRandom = new MyRandom();
    static GameField gallows = new GameField();
    static Words words = new Words();

    public static void main(String[] args) {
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

    public static void getRandomWord() {
        int x = myRandom.nextInt(4);
        words.getWords();
        System.out.println(words.getWords()[x]);
    }
}
