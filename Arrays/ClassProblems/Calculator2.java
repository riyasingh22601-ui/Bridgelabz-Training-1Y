import java.util.Scanner;
public class Calculator2{
public int add(int num1,int num2){
return num1+num2;
}
public int sub(int num1,int num2){
return num1-num2;
}
public int mul(int num1,int num2){
return num1*num2;
}
public int div(int num1,int num2){
return num1/num2;
}
public static void main(String[] args){
System.out.println("\n.....................WELCOME TO MY PROJECT.....................");
System.out.println("1.Addition");
System.out.println("2.Subtraction");
System.out.println("3.Multiplcation");
System.out.println("4.Division");
Scanner sc=new Scanner(System.in);
System.out.println("Enter your num1:");
int a=sc.nextInt();
System.out.println("Enter your num2:");
int b=sc.nextInt();
Calculator2 c1=new Calculator2();
while(true){
int choice=sc.nextInt();
switch(choice){
	
case 1:
int addition=c1.add(a,b);
System.out.println("Addition of two number:"+addition);
break;

case 2:
int subtraction=c1.sub(a,b);
System.out.println("Subtraction of two number:"+subtraction);
 break;
 
 case 3:
 int multiplication=c1.mul(a,b);
 System.out.println("Multiplication of two number:"+multiplication);
 break;
 
 case 4:
 int division=c1.div(a,b);
 System.out.println("Division of two number:"+division);
 break;
 
 default:
 System.out.println("Invalid");
 break;
 }
 }
 }
 }
 
 
 
