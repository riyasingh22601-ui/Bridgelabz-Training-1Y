package Level2;
import java.util.Scanner;

class Q9_RockPaperScissors {

    static int computerChoice(){

        return (int)(Math.random()*3)+1;
    }

    static String winner(int user,int comp){

        if(user==comp)
            return "Draw";

        if(user==1 && comp==3 || user==2 && comp==1 || user==3 && comp==2)
            return "User";

        return "Computer";
    }

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int n=sc.nextInt();

        int userWin=0, compWin=0;

        for(int i=1;i<=n;i++){

            System.out.print("\nEnter choice (1 Rock, 2 Paper, 3 Scissors): ");
            int user=sc.nextInt();

            int comp=computerChoice();

            System.out.println("Computer choice: "+comp);

            String result=winner(user,comp);

            System.out.println("Winner: "+result);

            if(result.equals("User"))
                userWin++;

            if(result.equals("Computer"))
                compWin++;
        }

        System.out.println("\nUser wins = "+userWin);
        System.out.println("Computer wins = "+compWin);

        double userPercent=(userWin*100.0)/n;
        double compPercent=(compWin*100.0)/n;

        System.out.println("User win % = "+userPercent);
        System.out.println("Computer win % = "+compPercent);
    }
}


