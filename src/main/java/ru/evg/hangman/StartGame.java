package ru.evg.hangman;

import java.util.Locale;

public class StartGame {

    public static void main(String[] args) {
        UserInput userInput = new UserInput();
        int number = 0;
        boolean valid = true;
        while (valid) {
            boolean valid2 = true;
            GameLogic gameLogic = new GameLogic();
            gameLogic.gameField.drawGallows();
            while (valid2) {
                System.out.println("Введите цифру чтобы выбралось слово");
                number = userInput.scanner.nextInt();
                boolean statusValidation = userInput.validateInputNumber(number);
                if (statusValidation) {
                    gameLogic.selectRandomWord(number);
                    valid2 = false;
                }
            }
            System.out.println(gameLogic.getSecretWord());
            gameLogic.gameField.drawGallows();
            boolean statusLetter = true;
            while (statusLetter) {
                System.out.println("Введите букву: ");
                char letter = userInput.scanner.next().toLowerCase(Locale.ROOT).charAt(0);
                if (userInput.validateInputLetter(letter) && gameLogic.checkUsedLetter(letter)) {
                    if (!gameLogic.checkLetter(letter)) {
                        gameLogic.addBodyOnGallows();
                    }
                }
                System.out.println("Ошибок :  " + gameLogic.getCountErrors());
                gameLogic.gameField.drawGallows();
                System.out.println(gameLogic.getSecretWord());
                statusLetter = !gameLogic.checkWinner();
            }
            System.out.println("Вы хотите сыграть еще? ");
            System.out.println("Нажмите 1, для игры снова.");
            System.out.println("Нажмите 2, для выхода из игры.");
            valid = gameLogic.playAgain(userInput.scanner.nextInt());
        }
    }
}