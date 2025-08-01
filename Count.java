package one;

public class Count {

	public static void main(String[] args) {
		int evencount =0;
		int oddcount=0;
		
		for (int i=1;i<=500;i++)
		{
			if (i%2 == 0)
			{
				evencount++;

			}
			else 
			{
				oddcount++;
			}
		}
		System.out.println("Even number : " + evencount);
		System.out.println("Odd numbers :  " +oddcount);
		
	}

}


	
	