package lessons;

public class Factorial {

	public static void main(String[] args) {

		System.out.println(factorial(3));
	}
	
	// DESCRIPTION - Returns factorial of int x >= 0, else -1.
	// PARAMETERS - int x
	// RETURN - int
	public static long factorial(int x)  {
		
		long answer = 1;
		
		// error case
		if (x < 0)
			return -1;
					
		// base cases
		if (x == 0 || x == 1)
			return answer;
		
		// processing
		for(int i=x; i>0; i--)  	// MAKE FOR LOOP HAPPEN ONCE USING X and i

			answer = i * answer;
		
		return answer;
	}
	
		
	

}
