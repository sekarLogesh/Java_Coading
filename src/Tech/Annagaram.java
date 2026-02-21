package Tech;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Annagaram {

	public static void main(String[] args) {

        String[] words = {"cat","tac","log","ogl","logesh"};
        Map<String ,Integer> map = new HashMap<>();
        for(String word:words) {
        	char[] ch = word.toCharArray();
        	Arrays.sort(ch);
        	String value = new String(ch);
        	
        	boolean result = map.containsKey(value);
        	if(result == false ) {
        		map.put(value, 1);
        	}else {
        		int count = map.get(value);
        		map.put(value, count+1);
        	}
        }

        for(Map.Entry<String,Integer> entry:map.entrySet()) {
        	if(entry.getValue()>1) {
        		System.out.println(entry.getKey()+" =  "+entry.getValue());
        	}
        }
	}

}
