package ru.evg.hangman;

public class GameLogic {
    GameField  gameField;
    MyRandom myRandom;
    Words words;
    char[] word;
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

    public void checkLetters(char[] word, char x) {
        char[] slovo = new char[word.length];
        for (int i = 0; i < word.length; i++) {
            slovo[i] = '*';
            if (word[i] == x) {
                slovo[i] = x;
            }
        }
        System.out.println(slovo);
    }
}
