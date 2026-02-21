package Tech;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Anather_Way_To_Annagaram {

	public static void main(String[] args) {
        String[] words = {"cat","tac","log","ogl","logesh"};
        Map<String,Integer>map = new HashMap<>();
        Map<String,String>result = new HashMap<>();
        for(String word :words) {
        	char[] ch = word.toCharArray();
        	Arrays.sort(ch);
        	String val = new String(ch);
        	
        	boolean res =map.containsKey(val);
        	if(res== false) {
        		map.put(val, 1);
        		result.put(val, word);

        	}
        	else {
        		int count = map.get(val);
        		map.put(val, count+1);

        	}
        }
        
	}
}
