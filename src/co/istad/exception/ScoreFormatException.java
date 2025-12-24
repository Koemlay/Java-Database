package co.istad.exception;

import java.lang.Exception;

public class ScoreFormatException extends Exception {
    //Activate exception
    public ScoreFormatException () {
        super(); //Important
    }
    public static void main(String[] args) {

    }

    public ScoreFormatException (String message) {
        super(message);
    }
}
