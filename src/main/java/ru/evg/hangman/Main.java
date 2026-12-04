package ru.evg.hangman;

public class Main {
    static GameLogic gameLogic = new GameLogic();

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        char[] slovo = gameLogic.getRandomWord(2);
        System.out.println(slovo);
        System.out.println(gameLogic.getSecretWord());
        gameLogic.checkLetter(slovo, 'з');
        gameLogic.checkLetter(slovo, 'в');
        gameLogic.addBodyOnGallows();
        gameLogic.checkLetter(slovo, 'г');
        gameLogic.addBodyOnGallows();
        gameLogic.checkLetter(slovo, 'г');
        gameLogic.addBodyOnGallows();
        System.out.println(gameLogic.getSecretWord());
        System.out.println(gameLogic.getCount());
        gameLogic.gameField.drowGallows();
        System.out.println(gameLogic.getWord());
        System.out.println(gameLogic.getSecretWord());
    }
}
