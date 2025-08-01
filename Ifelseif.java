package one;
import java.util.Scanner;
public class Ifelseif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num;
		num =Sc.nextInt();
		if(num>0)
		{
			System.out.println( num +"Positive" );
		}
		else if (num<0)
		{
			System.out.println("negative" + num);
		}
	else 
	{
	System.out.println("Zero" + num);
	}
}
}
