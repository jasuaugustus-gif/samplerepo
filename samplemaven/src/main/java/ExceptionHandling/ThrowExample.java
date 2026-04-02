package ExceptionHandling;

public class ThrowExample {
	
	public static void main(String[] args) {
	int a=25;

	if(a<=18)
	{
	System.out.println("Eligible to vote");
	}
	else
	{
		throw new ArithmeticException("not eligible to vote");
	}
}

	}
