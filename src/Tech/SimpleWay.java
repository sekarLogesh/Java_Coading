package Tech;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SimpleWay {

	public static void main(String[] args) {
        String[] words = {"cat","tac","log","ogl","logesh"};
        Map<String,List<String>> map = new HashMap<>();
        
//        Map<String, List<String>> map = Arrays.stream(words).collect(Collectors.groupingBy(word->{
//        	char[] c = word.toCharArray();
//        	Arrays.sort(c);
//        	return new  String(c);
//        }));
//        
//        map.values().stream().filter(list->list.size()>1)
//        .forEach(list->System.out.println(list.get(0)+"="+list.size()));

        
//        
        
        
//        for(String word:words) {
//        	char[] cha = word.toCharArray();
//        	Arrays.sort(cha);
//        	String val = new String(cha);
//        	
//        	boolean result = map.containsKey(val);
//        	if(result == false) {
//        		map.put(val, new ArrayList<String>());
//        	}
//        	
//        	map.get(val).add(word);
//        }
//        for(List<String> list:map.values()) {
//        	if(list.size()>1) {
//        		System.out.println(list.get(0)+"="+list.size());
//        	}
//        }
        
        for(String word :words) {
        	char[] ch = word.toCharArray();
        	Arrays.sort(ch);
        	String val= new String(ch);
        	boolean result = map.containsKey(val);
        	if(result== false) {
        		map.put(val, new ArrayList<String>());
        	}
        	map.get(val).add(word);
        }
        
        for(List<String> list:map.values()) {
        	if(list.size()>1) {
        		System.out.println(list.get(0)+"="+list.size());
        	}
        }
	}

}
