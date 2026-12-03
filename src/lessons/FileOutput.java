package lessons;
import java.io.*;

public class FileOutput {

	public static void main(String[] args) {

		// create database using 3 parallel arrays
		String[] product = {"milk", "bread", "butter", "cheese", "yogurt"};
		int[] quantity = {4, 7, 3, 5, 6};
		double[] price = {4.99, 3.99, 5.99, 10.99, 13.99};
		
		try  {
			// create file
			FileOutputStream fout = 
				new FileOutputStream("C:\\Users\\e28166\\Desktop\\groceryInventory.txt");
			
			// create buffer to load contents from program/arrays and link to file
			BufferedOutputStream bout = new BufferedOutputStream(fout);
			
			// create file writer
			OutputStreamWriter out = new OutputStreamWriter(bout);
			
			// write to file
			for(int i=0; i<product.length; i++)  {
				
				out.write(product[i] + "\n" + quantity[i] + "\n" + price[i] + "\n");
			}
			
			// force data to be written if program crashes
			out.flush();
			
			// clear memory
			out.close();
		}
		
		catch (Exception e)  {
			
			System.out.println("Error writing data to file.");
		}

	}

}
