package Level2;
import java.util.Scanner;

class Q3_WordLength {

    static int findLength(String s){
        int c=0;
        for(int i=0;i<s.length();i++)
            c++;
        return c;
    }

    static String[][] wordLength(String s){

        String words[] = s.split(" ");

        String arr[][] = new String[words.length][2];

        for(int i=0;i<words.length;i++){

            arr[i][0] = words[i];
            arr[i][1] = String.valueOf(findLength(words[i]));
        }

        return arr;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String s = sc.nextLine();

        String result[][] = wordLength(s);

        System.out.println("Word   Length");

        for(int i=0;i<result.length;i++)
            System.out.println(result[i][0]+"   "+result[i][1]);
    }
}
