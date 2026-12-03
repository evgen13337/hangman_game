package ru.evg.hangman;

public class GameLogic {
    GameField  gameField;
    MyRandom myRandom;
    Words words;
    private final char[] word = {'_', '_', '_', '_', '_', '_'};
    private int count = 0;

    public GameLogic() {
        gameField = new GameField();
        myRandom = new MyRandom();
        words = new Words();
    }

    public String  getRandomWord(int x) {
        return words.getWords()[myRandom.nextInt(x)];
    }

    public char[] getWord() {
        return word;
    }

    public int getCount() {
        return count;
    }

    public void setGallowsBody(int x, int y, char partOfBody) {
        gameField.getGallows()[x][y] = partOfBody;
    }

    public void checkLetters(char[] gameWord, char x) {
        int countErrors = gameWord.length;
        for (int i = 0; i < gameWord.length; i++) {
            if (gameWord[i] == x) {
                word[i] = x;
                countErrors--;
            }
        }
        if (countErrors == gameWord.length) {
            count++;
        }
    }

    public void addBodyOnGallows() {
        switch (count) {
            case 1:
                setGallowsBody(2, 3, gameField.getHead());
                break;
            case 2:
                setGallowsBody(3, 3, gameField.getBody());
                setGallowsBody(4, 3, gameField.getBody());
                break;
            case 3:
                setGallowsBody(3, 2, gameField.getLimbsL());
                break;
            case 4:
                setGallowsBody(3, 4, gameField.getLimbsR());
                break;
            case 5:
                setGallowsBody(5, 2, gameField.getLimbsL());
                break;
            case 6:
                setGallowsBody(5, 4, gameField.getLimbsR());
                break;
            default:
                break;
        }
    }
}

