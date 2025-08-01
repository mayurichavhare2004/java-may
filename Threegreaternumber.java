package one;
import java.util.Scanner;
public class Threegreaternumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int num1;
		num1= Sc.nextInt();
		int num2;
		num2=Sc.nextInt();
		int num3;
		num3 = Sc.nextInt();
		if(num1>=num2 && num2>=num3)
		{
			
			System.out.println("number" + num1 + "is greater");
		}
		else if (num2>=num1 && num2>=num3) {
			System.out.println("number" + num2 + "is Greater");
		}
		else 
		{
			System.out.println("number" + num3 + "is greater");
		}
		
	}
	}

