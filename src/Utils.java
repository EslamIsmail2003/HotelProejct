import java.util.InputMismatchException;
import java.util.Scanner;

public class Utils {


    public static String getStringInput() {
        Scanner scanner = new Scanner(System.in);
        String stringName = scanner.next();
        return stringName.toLowerCase();
    }

    public static int getNumberInput() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number: ");
                scanner.next();
            }
        }
    }
}
