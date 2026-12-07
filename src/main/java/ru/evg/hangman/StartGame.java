package ru.evg.hangman;

import java.util.Arrays;

public class StartGame {
    static UserInput userInput = new UserInput();
    static GameLogic gameLogic = new GameLogic();
    static int number = 0;

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        number = userInput.scanner.nextInt();
        char[] slovo = gameLogic.getRandomWord(number);
        System.out.println(slovo);
        System.out.println(gameLogic.getSecretWord());
        gameLogic.gameField.drowGallows();
        while (gameLogic.getCountErrors() < gameLogic.getWord().length && !Arrays.equals(gameLogic.getSecretWord(), gameLogic.getWord())) {
            char letter = userInput.scanner.next().charAt(0);
            System.out.println(gameLogic.getCountErrors() + " : Ошибок ");
            if (!gameLogic.checkLetter(letter)) {
                System.out.println("Нет такой буквы");
                gameLogic.addBodyOnGallows();
            } else {
                System.out.println("Есть такая буква");
            }
            gameLogic.gameField.drowGallows();
            System.out.println(gameLogic.getSecretWord());
        }
    }
}