package Level2;
import java.util.Scanner;

class Q4_LongShort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String s = sc.nextLine();

        String words[] = s.split(" ");

        String shortest = words[0];
        String longest = words[0];

        for(int i=0;i<words.length;i++){

            if(words[i].length() < shortest.length())
                shortest = words[i];

            if(words[i].length() > longest.length())
                longest = words[i];
        }

        System.out.println("Shortest word = " + shortest);
        System.out.println("Longest word = " + longest);
    }
}
