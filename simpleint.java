package one;
import java.util.Scanner;
public class simpleint {

	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		Float p,r,t;
		System.out.println("Enetr the principle amount");
		p = Sc .nextFloat();
		System.out.println("Enetr the Time Interval");
		r = Sc .nextFloat();
		System.out.println("Enetr the Rate of int");
		t = Sc .nextFloat();
		Float Simple_Intrest= p*t*r/100;
		System.out.println("Simple Intrest:"+ Simple_Intrest );





	}

}
