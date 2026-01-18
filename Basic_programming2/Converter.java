import java.util.Scanner;
class Converter{
public static void main(String args[]){
	Scanner A=new Scanner(System.in);
System.out.println("Enter kilometer");
double kilometer=A.nextDouble();
double miles=kilometer*1.6;
System.out.println("convert:-"+miles);
}
}
           