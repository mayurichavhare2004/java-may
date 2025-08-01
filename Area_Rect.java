package one;
import java.util.Scanner;

	public class Area_Rect {

		public static void main(String[] args) {
	    Scanner Sc= new Scanner (System.in);
			Float l;
			Float b;
			
			System.out.println("enter lenghth :");
			l= Sc.nextFloat();
			
			System.out.println("Enter breadth:");
			b= Sc.nextFloat();
			Float Area = l*b;
			System.out.println("Area of Rect=" + Area );
			Float para =2*(l+b);
			System.out.println("para of Rect=" + para);
			
			
				}

	}
