package lessons;

public class Prime {

	public static void main(String[] args) {

		System.out.println(isPrime(2));		// should see true

	}

	// DESCRIPTION - Returns true if int x is prime.
	// PARAMETERS - int x
	// RETURN - boolean
	public static boolean isPrime(int x)  {
		
		boolean prime = true;
		
		// integers less than 2 are not prime
		if(x<=1)
			return false;
		
		for(int i=2; i<x; i++)  {
			
			if(x%i == 0)  // number divided perfectly into x
				// number is not prime
				prime = false;
		}
			
		return prime;
	}
	
	
	
}
