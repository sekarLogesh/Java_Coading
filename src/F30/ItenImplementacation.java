package F30;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class ItenImplementacation {

	public static void main(String[] args)  {
		LinkedList<Item> li = new LinkedList<>();
		try(
				BufferedReader bf = new BufferedReader(new FileReader("D:\\mvitextfile\\items.txt"))
				){
			
			
			String line ;
			while((line=bf.readLine())!=null) {
				String[] split = line.trim().split(",");
				if(split.length==3) {
				int id = Integer.parseInt(split[0]);
				String name = split[1];
				double price= Double.parseDouble(split[2]);
				Item it = new Item(id,name,price);
				li.add(it);
			}
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
for(Item it :li) {
	System.out.println(it);
}
	}

}
