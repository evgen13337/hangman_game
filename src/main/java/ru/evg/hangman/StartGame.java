package ru.evg.hangman;

import java.util.Arrays;

public class StartGame {
    static UserInput userInput = new UserInput();
    static GameLogic gameLogic = new GameLogic();
    static int number = 0;
    static boolean valid = true;
    static char[] word;

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        while (valid) {
            number = userInput.scanner.nextInt();
            word = gameLogic.getRandomWord(number);
            boolean statusValidation = userInput.validateInputNumber(number);
            valid = !statusValidation;
        }
        System.out.println(gameLogic.getSecretWord());
        gameLogic.gameField.drowGallows();
        while (gameLogic.getCountErrors() < gameLogic.getWord().length && !Arrays.equals(gameLogic.getSecretWord(), gameLogic.getWord())) {
            char letter = userInput.scanner.next().charAt(0);
            if (!gameLogic.checkLetter(letter)) {
                gameLogic.addBodyOnGallows();
            }
            System.out.println("Ошибок :  " + gameLogic.getCountErrors());
            gameLogic.gameField.drowGallows();
            System.out.println(gameLogic.getSecretWord());
        }
        if (gameLogic.getCountErrors() < 6) {
            System.out.println("Вы победили.");
        } else {
            System.out.println("Вы проиграли. Загаданное слово : " + Arrays.toString(gameLogic.getWord()));
        }
    }
}