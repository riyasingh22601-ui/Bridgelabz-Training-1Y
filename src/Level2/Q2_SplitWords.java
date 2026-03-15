package Level2;
import java.util.Scanner;

class Q2_SplitWords {

    static String[] splitWords(String s) {

        int spaces = 0;

        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)==' ')
                spaces++;
        }

        String words[] = new String[spaces+1];

        int start=0;
        int index=0;

        for(int i=0;i<=s.length();i++) {

            if(i==s.length() || s.charAt(i)==' ') {
                words[index++] = s.substring(start,i);
                start = i+1;
            }
        }

        return words;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String s = sc.nextLine();

        String arr[] = splitWords(s);

        for(String w : arr)
            System.out.println(w);
    }
}
