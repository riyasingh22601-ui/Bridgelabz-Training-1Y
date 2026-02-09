import java.util.Scanner;
class FizzBuzzArray{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the positive number");
int num=sc.nextInt();
if(num<0){
System.out.println("Invalid");
return 0;
}
String result[]=new int[number];
for(int i=0;i<number;i++){
if(i%3==0 & i%5==0)}{
result[i+1]="FizzBuzz";
else if(i%3==0){
result[i+1]="Fizz";
else if(i%5==0){
result[i+1]="Buzz";
else{
result[i];}}}
