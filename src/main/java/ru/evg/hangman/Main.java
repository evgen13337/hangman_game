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
    }
}
