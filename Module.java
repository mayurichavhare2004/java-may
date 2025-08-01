package one;
import java.util.Scanner;

public class Module {

	public static void main(String[] args) {
		System.out.println("Enter Days");
		int days;
		Scanner Sc = new Scanner(System.in);
		days= Sc.nextInt();
		int year= days/365;
		System.out.println("year: " + year);
		int rem = days % 365;
		System.out.println("rem: " + rem);
		int month = rem / 30;
		System.out.println("month: " + month);
		int rem1 = month % 30;
		System.out.println("rem1: "+ rem1);
		int week = rem1 /7;
		System.out.println("Week: " + week);
		int day= rem1 % 7;
		System.out.println("day: " + day);
		
		
		}

}