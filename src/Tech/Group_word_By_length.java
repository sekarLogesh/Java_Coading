package Tech;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Group_word_By_length {

	public static void main(String[] args) {

		String[] arr ={"cat","dog","elephant","tiger","ox"};
		Map<Integer,List<String>> map = new LinkedHashMap<>();
		for(String word:arr) {
			int length = word.length();
			boolean result = map.containsKey(length);
			if(result == false) {
				map.put(length, new ArrayList<String>());
			}
			map.get(length).add(word);
		}
		 for(Map.Entry<Integer, List<String>> entry : map.entrySet()) {
	            System.out.println(entry.getKey() + " = " + entry.getValue());
	        }	}

}
   