import java.util.Scanner;
class Factorial2{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter a positive integer");
int n=sc.nextInt();
int r=1;
for(int i=1;i<=n;i++){
r=r*i;
}
System.out.println("factorial "+r);
}
}
