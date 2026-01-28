import java.util.Scanner;
class Multi{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter number");
int num=sc.nextInt();
int multi=1;
for(int i=6;i<=9;i++){
	multi=num*i;
System.out.println(+num +" x " +i +" = " +multi);
}
}
}
