import java.util.Scanner;
class Leap2{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter year");
int year=sc.nextInt();
if(year>=1582 &&(year%400==0||(year%4==0 &&year%100!=0))){
System.out.println("Leap Year");
}else{
System.out.println("Not a leap year");
}
}
}