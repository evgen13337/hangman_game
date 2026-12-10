package ru.evg.hangman;

import java.util.Arrays;
import java.util.Locale;

public class StartGame {
    static UserInput userInput = new UserInput();
    static GameLogic gameLogic = new GameLogic();
    static int number = 0;
    static boolean valid = true;

    public static void main(String[] args) {
        gameLogic.gameField.drawGallows();
        while (valid) {
            System.out.println("Введите цифру чтобы выбралось слово");
            number = userInput.scanner.nextInt();
            boolean statusValidation = userInput.validateInputNumber(number);
            if (statusValidation) {
                gameLogic.selectRandomWord(number);
                valid = false;
            }
        }
        System.out.println(gameLogic.getSecretWord());
        gameLogic.gameField.drawGallows();
        while (gameLogic.getCountErrors() < gameLogic.getWord().length && !Arrays.equals(gameLogic.getSecretWord(), gameLogic.getWord())) {
            char letter = userInput.scanner.next().toLowerCase(Locale.ROOT).charAt(0);
            if (!gameLogic.checkLetter(letter)) {
                gameLogic.addBodyOnGallows();
            }
            System.out.println("Ошибок :  " + gameLogic.getCountErrors());
            gameLogic.gameField.drawGallows();
            System.out.println(gameLogic.getSecretWord());
        }
        if (gameLogic.getCountErrors() < 6) {
            System.out.println("Вы победили.");
        } else {
            System.out.println("Вы проиграли. Загаданное слово : " + Arrays.toString(gameLogic.getWord()));
        }
    }
}