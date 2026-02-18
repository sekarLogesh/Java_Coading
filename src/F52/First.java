package F52;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class First {

	public static void main(String[] args) {
		Map<Integer,Inventory> map = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		for(int i=1;i<=5;i++) {
			int Item_Id= sc.nextInt();
			sc.nextLine();
			String Item_name= sc.nextLine();
			String Course= sc.nextLine();
			int Quantity_in_Stock= sc.nextInt();
			sc.nextLine();
			Inventory in = new Inventory(Item_Id,Item_name,Course,Quantity_in_Stock);
			map.put(Item_Id,in);
		}
		try(
		BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\mvitextfile\\Inventory.txt"))){
			
			for(Map.Entry<Integer,Inventory > entry :map.entrySet()) {
				Inventory value = entry.getValue();
				bw.write(
						value.getItem_Id()+","+
				        value.getItem_name()+","+
								value.getCourse()+","+
				        value.getQuantity_in_Stock()+","
						);
				bw.newLine();
				System.out.println("Sucessfuly write the data");
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
try(
		BufferedReader bf = new BufferedReader(new FileReader("D:\\mvitextfile\\Inventory.txt"))){
	
	String line;
	while((line=bf.readLine())!=null) {
		String[] split = line.trim().split(",");
		int Item_Id= Integer.parseInt(split[0]);
		String Item_name=split[1];
		String course= split[2];
		int  Quantity_in_Stock= Integer.parseInt(split[3]);
		if(Quantity_in_Stock>10) {
			
			System.out.println(Quantity_in_Stock);
			
		}
	}
	
} catch (FileNotFoundException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
	}

}
