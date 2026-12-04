package lessons;

public class Fibonacci {

	public static void main(String[] args) {

		System.out.println(fibonacci(5));
	}
	
	// DESCRIPTION - Returns value of Fibonacci sequence number int x.
	// PARAMETERS - int x
	// RETURN - int
	public static int fibonacci(int x)  {
		
		// variables
		int first = 0;
		int second = 1;
		int last = 0;	// 0 to initialize
		
		// error case
		if (x<=0)
			return -1;
		
		// sequence #1
		if(x == 1)
			return first;
		
		// sequence #2
		if(x == 2)
			return second;
		
		// sequence #3 and above
		for(int i=2 ; i<x; i++)  {
		
			last = first + second;
			first = second;
			second = last;
		}
		
		return last;
	}

}
