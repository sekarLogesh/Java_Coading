package Tech;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Pratices {

	public static void main(String[] args) {
        String[] words = {"cat","tac","log","ogl","logesh"};
      Map<String,List<String>> map =  Arrays.stream(words).collect(Collectors.groupingBy(word->{
        	char[] ch = word.toCharArray();
        	Arrays.sort(ch);
        	return new String(ch);
        }));
      map.values().stream().filter(list->list.size()>1)
      .forEach(list->System.out.println(list.get(0)+"="+list.size()));

	}

}
