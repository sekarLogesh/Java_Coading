package F17_2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Second {

	public static void main(String[] args) {
       Map<String,Integer> map = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of words");
		int num = sc.nextInt();
		String[] words = new String[num];
		System.out.println(" Enter the Word");

		for(int i=0;i<num;i++) {
			words[i]= sc.nextLine();
			
		}
		
		for(String wo:words) {
			boolean result = map.containsKey(wo);
			if(result == false) {
				map.put(wo, 1);
			}
			else {
				int value = map.get(wo);
				map.put(wo,value+ 1);
			}
		}
		
		System.out.println(map);
		
	}

}
