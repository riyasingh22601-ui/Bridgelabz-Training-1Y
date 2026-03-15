package Level1;
import java.util.Scanner;

class UppercaseComparison {

    static String convertUpper(String str) {

        String result = "";

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if(ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32);
            }

            result = result + ch;
        }

        return result;
    }

    static boolean compareStrings(String a, String b) {

        if(a.length() != b.length())
            return false;

        for(int i = 0; i < a.length(); i++) {
            if(a.charAt(i) != b.charAt(i))
                return false;
        }

        return true;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String str = sc.nextLine();

        String upper = convertUpper(str);

        System.out.println("Uppercase text: " + upper);

        String builtin = str.toUpperCase();

        boolean result = compareStrings(upper, builtin);

        System.out.println("Both results same: " + result);
    }
}
