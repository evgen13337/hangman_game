package ru.evg.hangman;

import java.util.Arrays;

public class GameLogic {
    GameField  gameField;
    MyRandom myRandom;
    Words words;
    UserInput userInput;
    private final char[] secretWord = {'_', '_', '_', '_', '_', '_'};
    private char[] word;
    private int countErrors = 0;

    public GameLogic() {
        gameField = new GameField();
        myRandom = new MyRandom();
        words = new Words();
    }

    public char[] getRandomWord(int x) {
        word = words.getWords()[myRandom.nextInt(x)].toCharArray();
        return word;
    }

    public char[] getSecretWord() {
        return secretWord;
    }

    public char[] getWord() {
        return word;
    }

    public int getCountErrors() {
        return countErrors;
    }

    public void setGallowsBody(int x, int y, char partOfBody) {
        gameField.getGallows()[x][y] = partOfBody;
    }

    public boolean checkLetter(char x) {
        int count = word.length;
        for (int i = 0; i < word.length; i++) {
            if (word[i] == x) {
                secretWord[i] = x;
                count--;
                System.out.println("Есть такая буква");
            }
        }
        if (count == word.length) {
            countErrors++;
            System.out.println("Нет такой буквы");
            return false;
        }
        return true;
    }

    public void addBodyOnGallows() {
        switch (countErrors) {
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

    public boolean checkWinner() {
        if (getCountErrors() < 6) {
            System.out.println("Вы победили.");
        } else {
            System.out.println("Вы проиграли. Загаданное слово : " + Arrays.toString(getWord()));
            return false;
        }
        return true;
    }
}

