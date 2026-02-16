package prg2_b1;

public class EvenOdd {
	public static String display(int n)
	{
		if(n%2==0)
		{
			return "Even";
		}
		else if(n%2!=0)
		{
			return "odd";
		}
		else
		{
			return "zero";
		}
	}
	
	public static void main(String[] args)
	{
		System.out.println(display(5));
	}

}
