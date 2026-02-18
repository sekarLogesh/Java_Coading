package F17_2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class First {

	public static void main(String[] args) {

		Map<String,Integer> map = new HashMap<>();
		int sum =0;
		int avarage=0;
		int count=0;
		Scanner sc = new Scanner(System.in);
		for(int i=1;i<=3;i++) {
			System.out.println("Enter String key ");
			String key = sc.nextLine();
			System.out.println("Enter Integer value ");
			int value = sc.nextInt();
			sc.nextLine();
			map.put(key, value);

		}
		Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry<String,Integer> entry = it.next();
			if(entry.getValue()<10) {
				it.remove();
			}
			
			else {
				sum= sum+entry.getValue();
				count++;
			}
			
			avarage= sum/count;
		}
		System.out.println("sum og tha value = "+sum);
		System.out.println("avarage value    ="+avarage);
		System.out.println(map);

		
	}

}
