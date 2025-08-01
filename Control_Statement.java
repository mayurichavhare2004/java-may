package one;
import java.util.Scanner;

public class Control_Statement {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the age");
		int age;
		age = Sc.nextInt();
		if ( age> 18) //19>18
		{
			System.out.println("Eligible for vote");
		}
		else {
		System.out.println("Not eligible for vote");

		}

}
}