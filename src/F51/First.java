package F51;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class First {

	public static void main(String[] args) {

		
		Map<String,Integer> map = new HashMap<>();
		Set<String> set = new HashSet<>();
		List<Integer> list= new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		for(int i=1;i<=20;i++) {
			System.out.println("Enter String key"+i);
			String key = sc.nextLine();
			System.out.println("Enter Integer value");
			int value = sc.nextInt();
			sc.nextLine();

			map.put(key, value);
		}
		int max=0;
		Iterator<Map.Entry<String, Integer>>it = map.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry<String, Integer> entry=it.next();
			if(entry.getValue()%2==0) {
				it.remove();
				continue;
			}
			
			if(entry.getValue()>10) {
			list.add(entry.getValue());
			}
			else if(entry.getValue()>max){
				max=entry.getValue();
				
			}
			set.add(entry.getKey());
		}
		System.out.println(max);
		System.out.println(set);
		System.out.println(list);

	}

}
