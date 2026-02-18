package F30;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class First {

	public static void main(String[] args) {

		
		Map<String,Integer> map= new HashMap<>();
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<=3;i++) {
			System.out.println("enter the String key");
			String key = sc.nextLine();
			System.out.println("enter the Integer value");
			int value=sc.nextInt();
			sc.nextLine();
			map.put(key,value);


		}
		int max=0;
		for(Map.Entry<String, Integer> entry:map.entrySet()) {
			if(entry.getValue()>max) {
				max=entry.getValue();
			}
		}
		System.out.println(max);
		
	}

}
