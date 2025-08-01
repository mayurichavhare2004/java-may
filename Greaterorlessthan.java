package one;
import java.util.Scanner;
public class Greaterorlessthan {

	public static void main(String[] args) {
		Scanner Sc = new Scanner (System.in);
		System.out.println("Enter the first number: ");
        int number1 = Sc.nextInt();

        System.out.println("Enter the second number: ");
        int number2 = Sc.nextInt();

        if (number1 > number2) {
            System.out.println(" first number is greater than the second number.");
        }

        else
        {
        	System.out.println("Second number is grater than first number");
        }
    }
}