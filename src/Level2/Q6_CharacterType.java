package Level2;
import java.util.Scanner;

class Q6_CharacterType {

    static String checkChar(char ch) {

        // convert uppercase to lowercase using ASCII
        if(ch >= 'A' && ch <= 'Z')
            ch = (char)(ch + 32);

        if(ch >= 'a' && ch <= 'z') {

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                return "Vowel";
            else
                return "Consonant";
        }

        return "Not a Letter";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        for(int i=0;i<s.length();i++) {

            char ch = s.charAt(i);
            System.out.println(ch + " -> " + checkChar(ch));
        }
    }
}
