package F51;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class Third {

	public static void main(String[] args) {
        Map<Integer,Item> map = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		for(int i=1;i<=5;i++) {
			System.out.println("enter item id"+i);
			int Item_Id=sc.nextInt();
			sc.nextLine();
			System.out.println("enter item_name");
			String  Item_Name=sc.nextLine();
			System.out.println("Enter unit cost");
			int Item_cost=sc.nextInt();
			sc.nextLine();
			Item it = new Item(Item_Id,Item_Name,Item_cost);
			map.put(Item_Id, it);

			
		}
		try(BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\mvitextfile\\itemsvalue.txt"))){
			Iterator<Map.Entry<Integer, Item>> it = map.entrySet().iterator();
			while(it.hasNext()) {
				Map.Entry<Integer, Item> entry= it.next();
				Item value = entry.getValue();
				if(value.getUnitcost()>35000) {
				bw.write(
						value.getItem_Id()+","+
				value.getItem_name()+","+
								value.getUnitcost()+","
				
						);};
				System.out.println("Sucess");
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
	}

}
