import java.util.Scanner;
class Calculator{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter first no");
int a=sc.nextInt();
System.out.println("enter second no");
int b=sc.nextInt();
int sum=a+b;
int sub=a-b;
int mul=a*b;
float div=a/b;
System.out.println("sum="+sum);
System.out.println("sub="+sub);
System.out.println("Mul="+mul);
System.out.println("div="+div);
}
}