import java.util.Scanner;
class Tableprogram{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter a number");
int num=sc.nextInt();
int table[]=new int[10];
for(int i=1;i<=10;i++){
table[i-1]=num*i;
}
for(int i=1;i<=10;i++){
table[i-1]=num*i;
}
for(int i=1;i<=10;i++){
System.out.println(num+"x"+i+"="+table[i-1]);
}
}
}
