package F53;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class first {

	public static void main(String[] args) {
Map<Integer,Long> map = new LinkedHashMap<>();
		try {
			BufferedReader bf = new BufferedReader(new FileReader("D:\\mvitextfile\\sales.txt"));
			
			String line;
			while((line=bf.readLine())!=null) {
				
				String[] split = line.trim().split(",");
				if(split.length==3) {
					int salesdate = Integer.parseInt(split[0]);
					int salespersenid=Integer.parseInt(split[1]);
					long sales= Long.parseLong(split[2]);
					
					boolean result = map.containsKey(salespersenid);
					if(result==false) {
						map.put(salespersenid, sales);
					}
					else {
						long value = map.get(salespersenid);
						map.put(salespersenid, sales+value);
					}
					
				}
				
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			BufferedWriter br= new BufferedWriter(new FileWriter("D:\\mvitextfile\\Totalsales.txt"));
			
			for(Map.Entry<Integer, Long> entry :map.entrySet()) {
				br.write(entry.getKey()+" "+entry.getValue());
				br.newLine();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
