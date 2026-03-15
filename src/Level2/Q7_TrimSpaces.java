package Level2;
import java.util.Scanner;

class Q7_TrimSpaces {

    static int[] findIndexes(String s){

        int start=0;
        int end=s.length()-1;

        while(s.charAt(start)==' ')
            start++;

        while(s.charAt(end)==' ')
            end--;

        return new int[]{start,end};
    }

    static String createSubstring(String s,int start,int end){

        String result="";

        for(int i=start;i<=end;i++)
            result+=s.charAt(i);

        return result;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s=sc.nextLine();

        int pos[]=findIndexes(s);

        String trimmed=createSubstring(s,pos[0],pos[1]);

        System.out.println("After trimming: "+trimmed);
        System.out.println("Using builtin trim(): "+s.trim());
    }
}
