package F17_2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class Three {

	public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		for(int i=1;i<=5;i++) {
			System.out.println("Enter integer key");
			int key = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter String value");
			String value = sc.nextLine();
			
			map.put(key, value);
					}
		
		Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry<Integer, String> entry = it.next();
			int keyentry= entry.getKey();
			String valueentry= entry.getValue();
			char[] ch = valueentry.toCharArray();
			String res="";
			
		for(int i=ch.length-1;i>=0;i--) {
			res= res+ch[i];
		}
			
			if(!valueentry.equals(res)) {
				it.remove();
				
			}
			
			
		}
		System.out.println(map);
	}

}
