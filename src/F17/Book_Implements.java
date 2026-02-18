package F17;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class Book_Implements {

	public static void main(String[] args) {
		List<Book> llist = new LinkedList<>();
		
		
		try {
			BufferedReader bf = new BufferedReader(new FileReader("C:\\Users\\ADMIN\\Music\\Book.txt"));
			String line;
			try {
				while((line=bf.readLine())!= null) {
					String[] split = line.trim().split(",");
					
						int id = Integer.parseInt(split[0]);
						String name = split[1];
						long price = Long.parseLong(split[2]);
						
						Book book = new Book(id,name,price);
						
						
						
						if(price>=1000 && price<=3000) {
							llist.add(book);
							
					
					}
					
				}
			} catch (IOException e) {
				
				e.printStackTrace();
			}
			
			
			
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		 for (Book b : llist) {
	            System.out.println(b);
	        }
	}

}
