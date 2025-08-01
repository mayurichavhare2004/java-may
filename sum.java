package one;
import java.util.Scanner;
 public class sum {
 public static void main(String[] args) {
System.out.println("Enter 5 marks");
Scanner Sc = new Scanner(System.in);
int  m1,m2,m3,m4,m5;

m1 = Sc.nextInt();
m2= Sc.nextInt();
m3 = Sc.nextInt();
m4 = Sc.nextInt();
m5 = Sc.nextInt();
int sum = m1+m2+m3+m4+m5;
System.out.println("Sum of five marks");
System.out.println("sum= " + sum);
float  avg=sum/5;
System.out.println("Average=" + avg);
   
 }

}
