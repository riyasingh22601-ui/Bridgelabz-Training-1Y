import java.util.Scanner;
class Sum1{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter a positive integer");
int n=sc.nextInt();
while(n>0){
n=n*(n+1)/2;
System.out.println("sum is:"+n);
}
}
}