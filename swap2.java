package one;

public class swap2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a =100;
		int b=200;
		System.out.println("After Swapping : " + a);
		System.out.println("After Swapping : " + b);
		System.out.println("--------------------------");

		a= a*b; //100*200=20000
		b= a/b;  //20000/200=100
		a= a/b;  //20000/100=200
		System.out.println("Before Swapping : " + a);
		System.out.println("Before Swapping : " + b);


	}

}
