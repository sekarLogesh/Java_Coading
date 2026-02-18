package F53;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Second {

	public static void main(String[] args) {

		
		List<Invertory> list=new ArrayList<>();
		try(
				BufferedReader bf = new BufferedReader(new FileReader(""));
				){
			String line;
			while((line=bf.readLine())!=null) {
				String[] split= line.split(" ");
				int number= Integer.parseInt(split[0]);
				String itemname= split[1];
				int cost= Integer.parseInt(split[2]);
				String catagary= split[3];
				
				Invertory in = new Invertory(number,itemname,cost,catagary);
				list.add(in);
			}
			
			Iterator<Invertory> it = list.iterator();
			while(it.hasNext()) {
				Invertory entry= it.next();
				if(entry.getItem_category()!="Electronics"||entry.getItem_category()=="Watch") {
					it.remove();
				}
				
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try(
				BufferedWriter bw= new BufferedWriter(new FileWriter(""))
				){
			
			for(Invertory li:list) {
				bw.write(
						li.getItem_number()+" "+
						li.getItem_name()+" "+
								li.getItem_cost()+" "+
						li.getItem_category()
						);
				bw.newLine();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
