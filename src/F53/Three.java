package F53;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Three {

	public static void main(String[] args) {
        List<String> list = new ArrayList<>();
		String water = "water";
		char[] ch = water.toCharArray();
		Arrays.sort(ch);
		String target = new String(ch);
		
		Scanner sc = new Scanner(System.in);
		String value = sc.nextLine();
		String[] split = value.trim().split(" ");
		for(String li:split) {
			
			list.add(li);
		}
		Iterator<String> it = list.iterator();
		while(it.hasNext()) {
			String entry = it.next();
			
			char[] c = entry.toCharArray();
			Arrays.sort(c);
			String val = new String (c);
			if(!target.equals(val)) {
				it.remove();
			}
		}
		for(String l:list) {
			System.out.println(l);
		}
	}

}
