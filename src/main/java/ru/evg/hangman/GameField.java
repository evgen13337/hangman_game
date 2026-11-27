package ru.evg.hangman;

public class GameField {
    char head = '0';
    char body = '|';
    char limbsL = '/';
    char limbsR = '\\';

    char[][] gallows = {
            {' ', ' ', ' ', '#', '#', '#', '#', '#'},
            {' ', ' ', ' ', '#', ' ', ' ', ' ', '#'},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', '#'},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', '#'},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', '#'},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', '#'}
    };

    public void drowGallows() {
        for (int i = 0; i < gallows.length; i++) {
            for (int j = 0; j < gallows[i].length; j++) {
                System.out.print(gallows[i][j]);
            }
            System.out.println();
        }
    }

    public void setGallows(int x, int y, char z) {
        gallows[x][y] = z;
    }
}
