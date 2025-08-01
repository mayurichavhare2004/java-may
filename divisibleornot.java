package one;
import java.util.Scanner;
public class divisibleornot {

	

 class Divisibleby5 {

		public static void main(String[] args) {
	Scanner Sc =new Scanner (System.in);
	System.out.println("Enter number");
	int num;
	num = Sc.nextInt();
	if(num%5==0)
	{
		System.out.println("Divisible by 5" + num);
	}
	else
	{
		System.out.println("not Divisible by 5" + num);
	}
		}

 }}
