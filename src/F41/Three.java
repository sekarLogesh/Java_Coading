package F41;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Three {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Entr the word");
		String word = sc.nextLine();
		
		String[] split = word.split(" ");
		if(split.length<10) {
			System.out.println("invalid");
			return;
		}
		for(String sp:split) {

			String name="";
			int count=0;
			for(char ch :sp.toCharArray()) {
				 if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
	                    count++;
	                }
				 if(ch!='a'&&ch!='e') {
						name= name+ch;
					}
			}
			System.out.println(sp+"count "+ count);
			System.out.println(name);
		}
		
		
		
		
	}

}
