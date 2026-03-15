package Level3;
import java.util.Scanner;

class
Anagram {

    static boolean isAnagram(String a, String b) {

        if (a.length() != b.length())
            return false;

        int freq[] = new int[256];

        for (int i = 0; i < a.length(); i++)
            freq[a.charAt(i)]++;

        for (int i = 0; i < b.length(); i++)
            freq[b.charAt(i)]--;

        for (int i = 0; i < 256; i++)
            if (freq[i] != 0)
                return false;

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String a = sc.nextLine();

        System.out.print("Enter second string: ");
        String b = sc.nextLine();

        if (isAnagram(a, b))
            System.out.println("Strings are Anagrams");
        else
            System.out.println("Strings are NOT Anagrams");
    }
}
