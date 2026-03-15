package Level3;
import java.util.Scanner;

class FirstNonRepeating {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        int freq[] = new int[256];

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            freq[ch]++;
        }

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (freq[ch] == 1) {

                System.out.println("First non-repeating character: " + ch);
                break;
            }
        }
    }
}
