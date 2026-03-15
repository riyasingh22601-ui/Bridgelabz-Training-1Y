package Level3;
import java.util.Scanner;

class FrequencyUnique {

    static char[] uniqueChars(String s) {

        char temp[] = new char[s.length()];
        int index = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            boolean found = false;

            for (int j = 0; j < index; j++) {
                if (temp[j] == ch) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                temp[index] = ch;
                index++;
            }
        }

        char result[] = new char[index];

        for (int i = 0; i < index; i++)
            result[i] = temp[i];

        return result;
    }

    static int count(String s, char ch) {

        int c = 0;

        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) == ch)
                c++;

        return c;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        char unique[] = uniqueChars(s);

        System.out.println("Character  Frequency");

        for (int i = 0; i < unique.length; i++)
            System.out.println(unique[i] + "        " + count(s, unique[i]));
    }
}
