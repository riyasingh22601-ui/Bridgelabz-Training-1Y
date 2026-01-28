import java.util.Scanner;
class Factorial{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter a positive integer:");
int n=sc.nextInt();
int r=1;
while(n>0){
r=r*n;
n=n-1;
}
System.out.println("factorial is:"+r);
}
}
























