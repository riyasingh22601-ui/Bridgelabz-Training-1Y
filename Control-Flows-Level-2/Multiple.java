import java.util.Scanner;
class Multiple{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter an number");
int number=sc.nextInt();
if(number>0 && number<100){
for(int i=100;i>=1;i--){
	if(i%number==0){
		System.out.println(i);
	}
}
}
else{
System.out.println("Enter positive number and less than 100");
}
}
}
