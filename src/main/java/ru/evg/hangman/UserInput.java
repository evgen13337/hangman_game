package ru.evg.hangman;

import java.util.Scanner;

public class UserInput {
    Scanner scanner = new Scanner(System.in);

    public boolean validateInputNumber(int x) {
        if (x > 30 || x <= 0) {
            System.out.println("Не вернный ввод ");
            return false;
        }
        return true;
    }

    public boolean validateInputLetter(char a) {
        return true;
    }

}
