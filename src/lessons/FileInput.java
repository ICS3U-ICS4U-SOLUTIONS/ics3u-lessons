package lessons;
import java.io.*;

public class FileInput {

	public static void main(String[] args) {

		// variables
		final int NUM_ITEMS = 5;
		String[] product = new String[NUM_ITEMS];
		int[] quantity = new int[NUM_ITEMS];
		double[] price = new double[NUM_ITEMS];
		
		try {
			// read file - make sure it reads properly!
			FileReader file = new FileReader("inventory.txt");
			
			// put contents of file into memory (buffer)
			BufferedReader buffer = new BufferedReader(file);
			
			// put contents of buffer into arrays
			for(int i=0; i<product.length; i++)  {
				
				product[i] = buffer.readLine();
				quantity[i] = Integer.parseInt(buffer.readLine());
				price[i] = Double.parseDouble(buffer.readLine());	
			}
			
			buffer.close();
		}
		
		catch(Exception e)  {
			
			System.out.println("Error reading file or buffer.");
		}
		
		// print data base
		for(int i=0; i<product.length; i++)  {
			
			System.out.println("There are " + quantity[i] + " " + product[i] + " at $" + price[i]);
		}
		
	}

}
