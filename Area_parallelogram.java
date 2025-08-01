package one;
import java.util.Scanner;

public class Area_parallelogram {

	public static void main(String[] args) {
    Scanner Sc = new Scanner(System.in);
    float b,h;
    System.out.println("base of parallelogram");
     b= Sc.nextFloat();
     System.out.println("height of parallelogram");
     h= Sc.nextFloat();
     float Area_para=b*h;
     System.out.println("Area of parallelogram is:=" + Area_para);
     Float peri_para =  2/(b+h);
     System.out.println("Parameter_parallelogram is: " + peri_para);
    
	}

}
