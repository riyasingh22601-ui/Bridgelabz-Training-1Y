package Level3;
import java.util.Scanner;

class UniqueCharacters {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        char unique[] = new char[s.length()];
        int index = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            boolean found = false;

            for (int j = 0; j < index; j++) {

                if (unique[j] == ch) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                unique[index] = ch;
                index++;
            }
        }

        System.out.println("Unique characters:");

        for (int i = 0; i < index; i++)
            System.out.print(unique[i] + " ");
    }
}
