package F52;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Three {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		List<String>llist=new LinkedList<>();
		List<String>list=new LinkedList<>();


		String value = sc.nextLine();
		String[] split = value.split(" ");
		for(String sp:split) {
			int vowelscount=0;
			for(char ch :sp.toLowerCase().toCharArray()) {
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
					vowelscount++;
				}
			}
			String res="";
			String  pallindrome= sp;
			char[] ch = pallindrome.toCharArray();
			for(int i=ch.length-1;i>=0;i--) {
				res=res+ch[i];
			}
			if(pallindrome.equalsIgnoreCase(res)) {
				llist.add(res);
				
			}
			boolean hasaore=true;
			for(char chh:sp.toLowerCase().toCharArray()) {
				if(chh=='a'||chh=='e') {
					
					hasaore=false;
					break;
				}
			}
			
			if(hasaore) {
				list.add(sp);
			}
		}
	}

}
