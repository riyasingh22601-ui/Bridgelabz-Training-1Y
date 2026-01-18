import java.util.Scanner;
class Univdiscount{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the fee");
int fees=sc.nextInt();
System.out.println("Enter Discount(%):");
int Discount=sc.nextInt();
int Amount=(Discount*fees)/100;
System.out.println("Discount Amount="+Amount);
int price=fees-amount;
System.out.println("Discount price"+price);
}
}


