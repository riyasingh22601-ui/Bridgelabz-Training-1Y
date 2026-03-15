package Level1;
import java.util.Scanner;

class IllegalArgumentExceptionDemo {

    static void generateException(String str) {
        System.out.println(str.substring(2,4));
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        generateException(s);
    }
}
