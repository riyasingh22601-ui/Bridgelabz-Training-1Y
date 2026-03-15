package Level3;
import java.util.Scanner;

class CharacterFrequency {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        int freq[] = new int[256];

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            freq[ch]++;
        }

        System.out.println("Character  Frequency");

        for (int i = 0; i < 256; i++) {

            if (freq[i] > 0)
                System.out.println((char) i + "        " + freq[i]);
        }
    }
}
