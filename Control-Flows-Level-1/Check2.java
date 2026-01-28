import java.util.Scanner;
class Check2{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter number 1:");
int num1=sc.nextInt();
System.out.println("enter number 2:");
int num2=sc.nextInt();
System.out.println("enter number 3:");
int num3=sc.nextInt();
if(num1<num2 && num1<num3){
System.out.println("Number1 is smallest:"+num1);
}
else if(num2<num1 && num2<num3){
System.out.println("Number2 is smallest:"+num2);
}
else{
System.out.println("Number3 is smallest:"+num3);
}
}
}
