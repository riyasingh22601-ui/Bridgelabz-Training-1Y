import java.util.Scanner;
class Sam{
public static void main(String args[]){
Scanner A=new Scanner(System.in);
System.out.println("enter maths no:");
int mathsno=A.nextInt();
System.out.println("enter physics no:");
int phyno=A.nextInt();
System.out.println("enter chemistry no:");
int chemno=A.nextInt();
int avg=(mathsno+phyno+chemno)/3;
System.out.println("Enter avg="+avg);
}
}
