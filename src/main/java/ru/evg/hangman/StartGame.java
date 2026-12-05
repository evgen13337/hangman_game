package ru.evg.hangman;

import java.util.Scanner;

public class StartGame {
    static GameLogic gameLogic = new GameLogic();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        char[] slovo = gameLogic.getRandomWord(sc.nextInt());
        System.out.println(slovo);
        System.out.println(gameLogic.getSecretWord());
        gameLogic.gameField.drowGallows();
        while (gameLogic.getCount() < gameLogic.getWord().length) {
            char letter = sc.next().charAt(0);
            System.out.println(gameLogic.getCount());
            if (!gameLogic.checkLetter(letter)) {
                System.out.println("Нет такой буквы");
                gameLogic.addBodyOnGallows();
            } else {
                System.out.println("Есть такая буква");
            }
            gameLogic.gameField.drowGallows();
        }
    }
}
