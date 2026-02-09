public class Calculator{
public int add(int num1,int num2)
{
return num1+num2;
}
public int sub(int num1,int num2)
{
return num1-num2;
}
public int multi(int num1,int num2)
{
return num1*num2;
}
public int div(int num1,int num2)
{
return num1/num2;
}
public static void main(String args[]){
int a=10;
int b=5;
Calculator c1=new Calculator();
int addition=c1.add(a,b);
System.out.println("Addition of two numbers:"+addition);
int subtraction=c1.sub(a,b);
System.out.println("Subtraction of two numbers:"+subtraction);
int multiply=c1.mul(a,b);
System.out.println("Multiply of two numbers:"+multiply);
int division=c1.div(a,b);
System.out.println("Division of two numbers:"+division);



