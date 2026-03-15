package Level2;
import java.util.Scanner;

class Q8_Voting {

    static String[][] checkVote(int age[]){

        String arr[][] = new String[age.length][2];

        for(int i=0;i<age.length;i++){

            arr[i][0] = String.valueOf(age[i]);

            if(age[i] >= 18)
                arr[i][1] = "Can Vote";
            else
                arr[i][1] = "Cannot Vote";
        }

        return arr;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int age[] = new int[10];

        System.out.println("Enter ages of 10 students:");

        for(int i=0;i<10;i++)
            age[i] = sc.nextInt();

        String result[][] = checkVote(age);

        System.out.println("\nAge   Status");

        for(int i=0;i<result.length;i++)
            System.out.println(result[i][0]+"   "+result[i][1]);
    }
}
