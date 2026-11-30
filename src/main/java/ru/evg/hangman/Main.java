package ru.evg.hangman;

public class Main {
    static GameLogic gameLogic = new GameLogic();

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        System.out.println(gameLogic.getRandomWord(2));
    }
}
