package one;
import java.util.Scanner;

public class Divisibleby5 {

	public static void main(String[] args) {
Scanner Sc =new Scanner (System.in);
System.out.println("Enter number");
int num;
num = Sc.nextInt();
if(num%5==0)
{
	System.out.println(num + "Divisible by 5");
}
else
{
	System.out.println(num + "not Divisible by 5");
}
	}

}
