import java.util.Scanner;
class Power{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter an number");
int number=sc.nextInt();
System.out.println("Enter power");
int power=sc.nextInt();
int result=1;
for(int i=1;i<=power;i++){
result=result*number;
}
System.out.println("Result="+result);
}
}
