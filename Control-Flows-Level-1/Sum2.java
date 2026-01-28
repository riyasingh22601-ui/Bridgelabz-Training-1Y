import java.util.Scanner;
class Sum2{
public static void main(String args[]){
	
Scanner sc=new Scanner(System.in);
double total=0;
double num;
System.out.println("Enter numbers");
while(num>0){
double num=sc.nextDouble();
if(num<=0){
break;
}
total=total+num;
}
System.out.println("Total sum="+total);
}
}
