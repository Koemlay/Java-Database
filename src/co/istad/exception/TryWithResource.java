package co.istad.exception;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResource {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("src/co/istad/exception/data2.txt"));
            br.lines().forEach(Line -> System.out.println(Line));
        } catch (IOException e) {
            System.out.println(
                    "File not found" + e.getMessage()
            );
        }
    }
}
