import java.util.Scanner;
class Distance{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the distance in km");
int d=sc.nextInt();
double mile=d*1.6;
System.out.println("converting distance into mile="+mile);
}
}
