package F24;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Second {

	public static void main(String[] args) {

		Map<Integer,String> map = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		for(int i=1;i<=10;i++) {
			System.out.println("Enter Integer key"+i);
			int key = sc.nextInt();
			String value = sc.nextLine();
			sc.nextLine();
			map.put(key, value);
		}
		
		for(Map.Entry<Integer, String> entry :map.entrySet()) {
			if(entry.getKey()>10) {
				System.out.println(entry.getKey()+" "+entry.getValue());
			}
		}
	}

}
