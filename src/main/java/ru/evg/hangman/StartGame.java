package ru.evg.hangman;

import java.util.Arrays;

public class StartGame {
    static UserInput userInput = new UserInput();
    static GameLogic gameLogic = new GameLogic();

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        char[] slovo = gameLogic.getRandomWord(userInput.scanner.nextInt());
        System.out.println(slovo);
        System.out.println(gameLogic.getSecretWord());
        gameLogic.gameField.drowGallows();
        while (gameLogic.getCount() < gameLogic.getWord().length && !Arrays.equals(gameLogic.getSecretWord(), gameLogic.getWord())) {
            char letter = userInput.scanner.next().charAt(0);
            System.out.println(gameLogic.getCount() + " : Ошибок ");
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
