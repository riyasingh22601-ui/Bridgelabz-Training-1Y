import java.util.Scanner;
class Aot{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter base");
int base=sc.nextInt();
System.out.println("enter height in cm");
int height=sc.nextInt();
double aot_cm=base*height/2;
double aot_inch=aot_cm/(2.54*2.54);
System.out.println("area of triangle in cm="+aot_cm);
System.out.println("area of triangle in inch="+aot_inch);
}
}

