package ru.evg.hangman;

public class GameLogic {
    GameField  gameField;
    MyRandom myRandom;
    Words words;
    private int count = 0;

    public GameLogic() {
        gameField = new GameField();
        myRandom = new MyRandom();
        words = new Words();
    }

    public String  getRandomWord(int x) {
        int y = myRandom.nextInt(x);
        return words.getWords()[y];
    }
    //        gallows.setGallows(2, 3, gallows.getHead());
    //        gallows.setGallows(3, 3, gallows.getBody());
    //        gallows.setGallows(4, 3, gallows.getBody());
    //        gallows.setGallows(5, 2, gallows.getLimbsL());
    //        gallows.setGallows(5, 4, gallows.getLimbsR());
    //        gallows.setGallows(3, 2, gallows.getLimbsL());
    //        gallows.setGallows(3, 4, gallows.getLimbsR());
}
