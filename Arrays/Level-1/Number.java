import java.util.Scanner;
class Number{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter a number");
int no[]=new int[5];
for(int i=0;i<no.length;i++){
no[i]=sc.nextInt();
}
for(int i=0;i<no.length;i++){
if(no[i]>0){
if (no[i]%2==0){
System.out.println(no[i]+"is positive or even");
}
else{
System.out.println(no[i]+"is positive or add");
}
}
else if(no[i]<0){
System.out.println("Negative");
}
else{
System.out.println("Zero");
}
}
if (no[0]==no[4]){
System.out.println("First and last element are equal");
}
else if(no[0]>no[4]){
System.out.println("First element is greater than last element");
}
else{
System.out.println("Fist element is less than last element");
}
}
}
