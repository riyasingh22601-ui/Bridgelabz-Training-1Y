import java.util.Scanner;
class Profit
{
public static void main(String args[]){
	Scanner A=new Scanner(System.in);
System.out.println("enter cp");
int cp=A.nextInt();
System.out.println("enter sp");
int sp=A.nextInt();
double Profit=sp-cp;
System.out.println("Profit:"+Profit);
double Profit_percentage=(Profit*100)/cp;
System.out.println("Profit percentage:"+Profit_percentage);
}
}
