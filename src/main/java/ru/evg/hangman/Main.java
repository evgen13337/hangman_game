package ru.evg.hangman;

public class Main {
    static GameLogic gameLogic = new GameLogic();

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        String slovo = gameLogic.getRandomWord(2);
        System.out.println(slovo);
        char[] slovo2 = slovo.toCharArray();
        System.out.println(gameLogic.getWord());
        gameLogic.checkLetters(slovo2, 'з');
        gameLogic.checkLetters(slovo2, 'в');
        gameLogic.addBodyOnGallows();
        gameLogic.checkLetters(slovo2, 'г');
        gameLogic.addBodyOnGallows();
        gameLogic.checkLetters(slovo2, 'г');
        gameLogic.addBodyOnGallows();
        System.out.println(gameLogic.getWord());
        System.out.println(gameLogic.getCount());
        gameLogic.gameField.drowGallows();

    }
}
