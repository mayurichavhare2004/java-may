package one;
import java.util.Scanner;
public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num:");
		int num=0;
		num=sc.nextInt();//123          //35284
		int t=num;
		int rem=0;
		int rev=0;
		while(num>0) {//123>0;12>0;1>0;0>0f   35284>0; 3528>0 352>0 35>0 3>0 0>0 f
			
			rem=num%10;//3//2//1               //4 8 2 5 3
			rev=rev*10+rem;//0+3=3;3*10+2=32;32*10+1;321     //0+4=4 4*10+8=48 48*10+2=482 482*10+5=4825 4825*10+3=48250+3=48253
			num=num/10;//12//1//0             3528 352 35 3 0
			
		}
	
		System.out.println(rev);
		if(rev==t) {//321!=123     //48253!=35284
			System.out.println("Palindrome number");
		}
		else {
			System.out.println("not palindrome");//N   //N-
			
		}
		}}