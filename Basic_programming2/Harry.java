import java.util.Scanner;
class Harry{
	public static void main(String args[]){
		Scanner A=new Scanner(System.in);
		System.out.println("enter date of birth=");
		int birthyear=A.nextInt();
		System.out.println("enter Current year=");
		int Currentyear=A.nextInt();
		int age=Currentyear-birthyear;
		System.out.println("present age="+age);
	}
}
		