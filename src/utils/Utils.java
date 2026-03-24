package utils;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Utils {


    public static String getStringInput() {
        Scanner scanner = new Scanner(System.in);
        String stringName = scanner.next();
        return stringName.toLowerCase();
    }

    public static Integer getNumberInput() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                int input= scanner.nextInt();
                return Integer.valueOf(input);
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number: ");
                scanner.next();
            }
        }
    }
}
