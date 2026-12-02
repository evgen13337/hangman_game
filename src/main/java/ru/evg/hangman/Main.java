package ru.evg.hangman;

public class Main {
    static GameLogic gameLogic = new GameLogic();

    public static void main(String[] args) {
        gameLogic.gameField.drowGallows();
        String slovo = gameLogic.getRandomWord(2);
        System.out.println(slovo);
        char[] slovo2 = slovo.toCharArray();
        gameLogic.checkLetters(slovo2, 'з');
        System.out.println(gameLogic.getWord());
        gameLogic.checkLetters(slovo2, 'в');
        System.out.println(gameLogic.getWord());
        System.out.println(gameLogic.getCount());
        gameLogic.checkLetters(slovo2, 'г');
        System.out.println(gameLogic.getCount());
        gameLogic.setGallowsBody(2, 3, gameLogic.gameField.getHead());   // первая ошибка
        gameLogic.setGallowsBody(3, 3, gameLogic.gameField.getBody());   // вторая ошибка
        gameLogic.setGallowsBody(4, 3, gameLogic.gameField.getBody());   // вторая ошибка
        gameLogic.setGallowsBody(3, 2, gameLogic.gameField.getLimbsL()); // третья ошибка
        gameLogic.setGallowsBody(3, 4, gameLogic.gameField.getLimbsR()); // четвертая ошибка
        gameLogic.setGallowsBody(5, 2, gameLogic.gameField.getLimbsL()); // пятая ошибка
        gameLogic.setGallowsBody(5, 4, gameLogic.gameField.getLimbsR()); // шестая ошибка
        gameLogic.gameField.drowGallows();

    }
}
