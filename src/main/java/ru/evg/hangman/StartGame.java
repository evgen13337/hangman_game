package ru.evg.hangman;

import java.util.Arrays;
import java.util.Locale;

public class StartGame {

    public static void main(String[] args) {
        UserInput userInput = new UserInput();
        GameLogic gameLogic = new GameLogic();
        int number = 0;
        boolean valid = true;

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
        while (gameLogic.getCountErrors() < 6 && !Arrays.equals(gameLogic.getSecretWord(), gameLogic.getWord())) {
            char letter = userInput.scanner.next().toLowerCase(Locale.ROOT).charAt(0);
            if (gameLogic.checkUsedLetter(letter)) {
                if (!gameLogic.checkLetter(letter)) {
                    gameLogic.addBodyOnGallows();
                }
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