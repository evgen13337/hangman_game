package ru.evg.hangman;

import java.util.Locale;

public class Main {
    static GameLogic gameLogic = new GameLogic();

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        String slovo = gameLogic.getRandomWord(2);
        System.out.println(slovo);
        char[] slovo2 = slovo.toCharArray();
        gameLogic.checkLetters(slovo2, 'з');
        System.out.println(gameLogic.getWord());
        gameLogic.checkLetters(slovo2, 'в');
        System.out.println(gameLogic.getWord());
        System.out.println(gameLogic.getCount());
        gameLogic.checkLetters(slovo2, 'г');
        System.out.println(gameLogic.getCount());
    }
}
