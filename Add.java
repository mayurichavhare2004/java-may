package one;
import java.util.Scanner;

public class Add 
  {
	public static void main(String[] args) {
		Scanner SC = new Scanner(System.in);
		System.out.println("Enter number:");
		int a;
		int b;
		byte c;
		long d;
		short e;
		float f;
		double g;
		a = SC.nextInt();
		b= SC.nextInt();
		c= SC.nextByte();
		d= SC.nextLong();
		e= SC.nextShort();
		f= SC.nextFloat();
		g= SC.nextDouble();
		   
           System.out.println("Add=" +a+b+c+d+e+f+g);
	}

}
