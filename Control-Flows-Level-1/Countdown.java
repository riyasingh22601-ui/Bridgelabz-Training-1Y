import java.util.Scanner;
class Countdown{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter a no");
int Counter=sc.nextInt();
while(Counter>=1){
System.out.println(Counter);
Counter--;
}
System.out.println("Rocket launcher");
}
}
