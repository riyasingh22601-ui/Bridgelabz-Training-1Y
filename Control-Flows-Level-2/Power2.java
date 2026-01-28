import java.util.Scanner;
class Power2{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter an number");
int number=sc.nextInt();
System.out.println("Enter power");
int power=sc.nextInt();
int result=1;
int i=1;
while(i<=power){
result=result*number;
i++;
}
System.out.println("Result="+result);
}
}