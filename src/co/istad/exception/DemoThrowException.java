package co.istad.exception;

import java.lang.Exception;

public class DemoThrowException {
    public static void main(String[] args) {

        try {
            double result = divide(10, 2);
            System.out.println("ResultI: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            double result = divide2(24, 4);
            System.out.println("ResultII: " + result);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        }

    private static double divide ( double x, double y ) {
        if (y == 0)
            throw new IllegalArgumentException(" Divide by zero is not allow ");
            return x / y;

    }

    private static double divide2 ( double x, double y ) throws Exception{
        if ( y == 0 )
            throw new Exception(" Divide by zero is not allow ");
        return x/y;
    }
}
