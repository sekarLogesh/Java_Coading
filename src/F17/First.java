package F17;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class First {

	public static void main(String[] args) {
		int max=0;
		
		Scanner sc = new Scanner(System.in);
		Map<String ,Integer> map =new HashMap<>();
		Set<String> set = new HashSet<>();
		List<Integer> llist= new LinkedList<>();
		for(int i=1;i<=10;i++)
		{
			System.out.println("Enter key String value");
			String key = sc.nextLine();
			System.out.println("Enter Value Integer value");
			int Value = sc.nextInt();
			sc.nextLine();
             map.put(key,Value);
		}
		
		Iterator<Map.Entry<String, Integer>> it=map.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry<String, Integer> entry= it.next();
			if(entry.getValue()%2!=0) {
				it.remove();
			}
			else {
				set.add(entry.getKey());
				
			}
			
			if(entry.getValue()>20) {
				llist.add(entry.getValue());
				
			}
			else if(entry.getValue()>max) {
				max= entry.getValue();
			}
			
		}
		
                
                System.out.println("even  value"+set);
                System.out.println(">20 value"+llist);
                System.out.println("max value"+max);


	}

}
