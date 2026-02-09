import java.util.Scanner;
class Meanheight{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
double height[]=new double[11];
double sum=0;
for(int i=0;i<11;i++){
System.out.println("Enter height of player"+(i+1)+":");
height[i]=sc.nextDouble();
sum=sum+height[i];
}
double mean=sum/11;
System.out.println("Mean height of the football team is:"+mean);
}
}