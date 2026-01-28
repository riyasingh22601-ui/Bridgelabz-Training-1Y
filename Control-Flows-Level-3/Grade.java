import java.util.Scanner;
class Grade{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter physics marks");
double phy=sc.nextDouble();
System.out.println("Enter chemistry marks");
double chem=sc.nextDouble();
System.out.println("Enter Maths marks");
double math=sc.nextDouble();
double average=(phy+chem+math)/3;
String grade,remarks;
if(average>=80){
grade="A";
remarks="Excellent";
}
else if(average>=70){
grade="B";
remarks="Very Good";
}
else if(average>=60){
grade="C";
remarks="Good";
}
else if(average>=50){
grade="D";
remarks="Below average";
}
else{
grade="R";
remarks="Remedial";
}
System.out.println("Averge marks="+average);
System.out.println("Grade="+grade);
System.out.println("Remarks="+remarks);
}
}