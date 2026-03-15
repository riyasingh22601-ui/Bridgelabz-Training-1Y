package Level2;
import java.util.Scanner;
class Q1_Length {
    static int findLength(String s) {
        int count = 0;

        for(int i = 0; ; i++) {
            if(i >= s.length())
                break;
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.next();

        int len = findLength(s);

        System.out.println("Length (method) = " + len);
        System.out.println("Length (builtin) = " + s.length());
    }
}
