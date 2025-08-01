package one;
import java.util.Scanner;

public class area_circle {

  public static void main(String[] args) {
        Scanner Sc= new Scanner (System.in);
		Float r;
		double pi=3.14;
		System.out.println("Enter the radius");
		r = Sc.nextFloat();
		double Area = pi*r*r;
		System.out.println("Area of Circle :" + Area);
		double Peri = 2*pi*r;
		System.out.println("parameter of circle is:" + Peri);
		
		
	}

}
