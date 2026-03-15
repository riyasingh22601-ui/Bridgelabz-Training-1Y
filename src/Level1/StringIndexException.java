package Level1;
import java.util.Scanner;

public class StringIndexException {

    public static void generateException(String text) {

        System.out.println(text.charAt(text.length()));
    }

    public static void handleException(String text) {

        try {

            System.out.println(text.charAt(text.length()));

        } catch(StringIndexOutOfBoundsException e) {

            System.out.println("Exception handled: " + e);
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String text = sc.next();

        try {
            generateException(text);
        } catch(Exception e) {
            System.out.println("Runtime Exception Occurred");
        }

        handleException(text);
    }
}
