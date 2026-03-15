package Level1;
import java.util.Scanner;

public class SubstringCompare {

    public static String createSubstring(String str, int start, int end) {
        String result = "";

        for(int i = start; i < end; i++) {
            result = result + str.charAt(i);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String method1 = createSubstring(text, start, end);

        String method2 = text.substring(start, end);

        System.out.println("Substring using charAt(): " + method1);
        System.out.println("Substring using substring(): " + method2);

        if(method1.equals(method2)) {
            System.out.println("Both substrings are same");
        } else {
            System.out.println("Substrings are different");
        }
    }
}
