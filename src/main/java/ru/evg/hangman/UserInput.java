package ru.evg.hangman;

import java.util.Scanner;

public class UserInput {
    Scanner scanner = new Scanner(System.in);

    public boolean validateInputNumber(int x) {
        if (x > 30 || x <= 0) {
            System.out.println("Не вернный ввод. Введите число от 1 до 30 ");
            return false;
        }
        return true;
    }

    public boolean validateInputLetter(char a) {
        if (a >= 'а' && a <= 'я') {
            return true;
        }
        System.out.println("Не верный ввод. Введите букву русскую букву");
        return false;
    }
}
