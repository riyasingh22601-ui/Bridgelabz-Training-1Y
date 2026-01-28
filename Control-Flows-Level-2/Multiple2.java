import java.util.Scanner;
class Multiple2{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter an number");
int number=sc.nextInt();
if(number>0 && number<100){
int i=number-1;
while(i>=1){
	if(number%i==0){
		System.out.println(i);
	}
	i--;
}
}
else{
System.out.println("Enter a positive number and less than 100");
}
}
}
