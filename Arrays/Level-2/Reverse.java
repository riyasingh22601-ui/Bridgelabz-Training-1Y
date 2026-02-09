import java.util.Scanner;
public class Reverse{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number:");
int number=sc.nextInt();
int []digits=new int[20];
int index=0;
while(number!=0){
digits[index]=number%10;
number=number/10;
index++;
}
System.out.println("Reversed number:");
for(int i=0;i<index;i++){
System.out.printyln(digits[i]);
}
}
}