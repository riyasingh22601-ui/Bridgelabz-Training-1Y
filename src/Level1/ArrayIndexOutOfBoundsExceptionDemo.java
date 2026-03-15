package Level1;
import java.util.Scanner;

class ArrayIndexOutOfBoundsExceptionDemo {

    static void generateException(String arr[]) {
        System.out.println(arr[5]);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String names[] = new String[3];

        System.out.println("Enter 3 names:");

        for(int i = 0; i < 3; i++) {
            names[i] = sc.nextLine();
        }

        generateException(names);
    }
}
