package lessons;

public class ParalellArrays {

	public static void main(String[] args) {

		// 2 arrays used to create a data structure or database
		// PROGRAM EXAMPLE - names and money owed
		
		// variables
		String[] names = {"Tanner", "Pyna", "Abid", "Jeremy", "Yuyen"};
		int[] debt = {50, 22, 16, 100, 13};
		String[] loanReason = {"lunch", "soccer tickets", "borrowed", "sold shoes",
								"dinner"};
		
		// Notice that names, money owed and reasons are in order, arrays are related.
		// EXAMPLE: INDEX 2 - Abid owes me $16 because he borrowed it.
	//	System.out.println(names[3] + " owes me $" + debt[3] + " because " + loanReason[3]);
		
		// output all information
		for(int i=0; i<names.length; i++)  {
			
			System.out.println(names[i] + " owes me $" + debt[i] + " because " + loanReason[i]);
		}
		
		
		
		
		

	}

}
