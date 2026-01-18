import java.util.Scanner;
class Sphere{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Radius of volume=");
int r=sc.nextInt();
double v=(4*3.14*r*r*r)/3;
System.out.println("Volume of sphere="+v);
double vol=v*0.24;
System.out.println("Cubic miles is="+vol);
}
}