package Level1;
import java.util.Scanner;

class NumberFormatExceptionDemo {

    static void generateException(String str) {
        int num = Integer.parseInt(str);
        System.out.println(num);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        generateException(s);
    }
}
