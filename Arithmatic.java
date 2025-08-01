package one;

public class Arithmatic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10,b=15;
		//arithmatic Operator
		System.out.println("Addition =" + (a+b));
		System.out.println("subtraction =" + (a-b));
		System.out.println("Multiplication =" + (a*b));
		System.out.println("Division =" + (a/b));
		System.out.println("modulas =" + (a%b));
		System.out.println("-------------------");
		//relational operator
		System.out.println("equals : " + (a==b));
		System.out.println("notequal : "  + (a!=b));
		System.out.println("less than : " + (a<b));
		System.out.println("Greater : " + (a>b));
		System.out.println("Lessthanequalto  : " + (a<=b));
		System.out.println("Greaterthanequalsto : " + (a>=b));
		System.out.println("-------------------");
		//logical operator
		System.out.println((a>b) && (b>a));
		System.out.println((a<b) || (b<a));
		System.out.println(!(a>b));
		System.out.println("-------------------");

		 //Assignment operators
		System.out.println("Add and Assign : "+ (a+=5));
		System.out.println("Sub and Assign : "+ (a-=5));
		System.out.println("Mult and Assign: " + (a*=5));
		System.out.println("Divide and assign: " + (a/=5));
		System.out.println("Modulue and Assign : " + (a%=2));
		System.out.println("----------------------");

		//unary operator
		System.out.println(a++);
		System.out.println(a++);
		System.out.println(a++);
		System.out.println(a++);
		System.out.println(a++);
		System.out.println(++a);
		System.out.println(a--);
		System.out.println(--a);
		System.out.println(++a);
		//guess output
		System.out.println("----------------------");
        System.out.println(--a + " "+ a++ + " "+ a-- +" " + ++a);
		System.out.println(++a + " " + a-- + " " + --a);
		// Bitwise Operator
		
		
			}

}
