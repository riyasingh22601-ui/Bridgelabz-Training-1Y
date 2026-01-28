import java.util.Scanner;
class Natural{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter a no");
int n=sc.nextInt();
int a=n*(n+1)/2;
if (n>0){
System.out.println("The sum of n natural  number is:"+a);
}
else{
System.out.println("The sum of n is not natural:"+a);
}
}
}
