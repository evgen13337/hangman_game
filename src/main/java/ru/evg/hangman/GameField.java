package ru.evg.hangman;

public class GameField {
    private final char head = '0';
    private final char body = '|';
    private final char limbsL = '/';
    private final char limbsR = '\\';

    private char[][] gallows = {
            {' ', ' ', ' ', '#', '#', '#', '#', '#'},
            {' ', ' ', ' ', '#', ' ', ' ', ' ', '#'},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', '#'},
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

    public char getHead() {
        return head;
    }

    public char getBody() {
        return body;
    }

    public char getLimbsL() {
        return limbsL;
    }

    public char getLimbsR() {
        return limbsR;
    }

    public void setGallows(char[][] gallows) {
        this.gallows = gallows;
    }

    public char[][] getGallows() {
        return gallows;
    }
}
