package ru.evg.hangman;

import java.util.Locale;

public class StartGame {

    public static void main(String[] args) {
        UserInput userInput = new UserInput();
        GameLogic gameLogic = new GameLogic();
        int number = 0;
        boolean valid = true;
        boolean valid2 = true;
        while (valid2) {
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
            boolean qeq = true;
            while (qeq) {
                char letter = userInput.scanner.next().toLowerCase(Locale.ROOT).charAt(0);
                if (gameLogic.checkUsedLetter(letter)) {
                    if (!gameLogic.checkLetter(letter)) {
                        gameLogic.addBodyOnGallows();
                    }
                }
                System.out.println("Ошибок :  " + gameLogic.getCountErrors());
                gameLogic.gameField.drawGallows();
                System.out.println(gameLogic.getSecretWord());
                qeq = !gameLogic.checkWinner();
            }
            System.out.println("Вы хотите сыграть еще? ");
            System.out.println("Нажмите 1, для игры снова.");
            System.out.println("Нажмите 2, для выхода из игры.");
            valid2 = gameLogic.playAgain(userInput.scanner.nextInt());
        }
    }
}