package Level2;
import java.util.Scanner;

class Q5_VowelConsonant {

    static boolean isVowel(char c){

        c = Character.toLowerCase(c);

        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            return true;
        else
            return false;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        int vowels=0, consonants=0;

        for(int i=0;i<s.length();i++){

            char ch = s.charAt(i);

            if(Character.isLetter(ch)){

                if(isVowel(ch))
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("Vowels = " + vowels);
        System.out.println("Consonants = " + consonants);
    }
}
