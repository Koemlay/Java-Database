package co.istad.exception;

import java.util.Scanner;

public class ScoreFormat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            try {
                System.out.print("Enter Your Score: ");
                double score = Double.parseDouble(scanner.nextLine());
                validate(score);
                System.out.println("Score: " + score);
            } catch (ScoreFormatException e) {
                System.out.println("Score-Format: " + e.getMessage() );
            } catch (NumberFormatException e) {
                System.out.println("Number-Format: " + e.getMessage());
            }
        } while (true);

    }
    private static void validate ( double score ) throws ScoreFormatException{
        if ( score < 0 || score > 100)
            throw new ScoreFormatException(" Score is invalid---! ");

    }
}
