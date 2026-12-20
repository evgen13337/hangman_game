package ru.evg.hangman;

import java.util.Arrays;

public class GameLogic {
    GameField  gameField;
    private MyRandom myRandom;
    private Words words;
    private UserInput userInput;
    private final char[] secretWord = {'_', '_', '_', '_', '_', '_'};
    private char[] word;
    private int countErrors = 0;
    private final char[] usedLetters = new char[11];
    private int usedLettersIndex = 0;

    public GameLogic() {
        gameField = new GameField();
        myRandom = new MyRandom();
        words = new Words();
    }

    public void selectRandomWord(int x) {
        word = words.getWords()[myRandom.nextInt(x)].toCharArray();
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

    public boolean checkLetter(char letter) {
        int count = word.length;
        for (int i = 0; i < word.length; i++) {
            if (word[i] == letter) {
                secretWord[i] = letter;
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

    public boolean checkUsedLetter(char letter) {
        for (int i = 0; i < usedLettersIndex; i++) {
            if (usedLetters[i] == letter) {
                System.out.println("Вы вводили уже эту букву");
                return false;
            }
        }
        usedLetters[usedLettersIndex] = letter;
        usedLettersIndex++;
        System.out.println("Буквы которые вы уже вводили - ");
        for (int i = 0; i < usedLettersIndex; i++) {
            System.out.print(usedLetters[i] + " ");
        }
        System.out.println();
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
        if (Arrays.equals(getSecretWord(), getWord())) {
            System.out.println("Вы победили. Загаданное слово : " + Arrays.toString(getWord()));
            return true;
        }
        if (getCountErrors() == 6) {
            System.out.println("Вы проиграли. Загаданное слово : " + Arrays.toString(getWord()));
        }
        return false;
    }

    public void askPlayer() {
        System.out.println("Вы хотите сыграть еще? ");
        System.out.println("Нажмите 1, для игры снова.");
        System.out.println("Нажмите 2, для выхода из игры.");
    }

    public boolean playAgain(int x) {
        if (x == 1) {
            return true;
        }
        if (x == 2) {
            return false;
        }
        return false;
    }
}

