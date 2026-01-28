import java.util.Scanner;
class Bonus{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter your salary");
int Sr=sc.nextInt();
System.out.println("enter your year of service");
int yos=sc.nextInt();
if(yos>=5){
double bonus=0.05*Sr;
double Salary=bonus+Sr;
System.out.println("Bonus salary"+Salary);
}
}
}
