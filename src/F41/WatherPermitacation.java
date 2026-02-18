package F41;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class WatherPermitacation {

	public static void main(String[] args) {

	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter the words atlest 20 ");
	 String name = sc.nextLine();
	 String[]split = name.split(" ");

	 if(split.length<20) {
		 System.out.println("Enter the words atlest 20 ");

		 return;
	 }
	 String word = "water";
	 char[] ch = word.toCharArray();
	 Arrays.sort(ch);
	 String target= new String(ch);
	 List<String> linkelist= new LinkedList<>();
	 
	 for(String val:split) {
		 linkelist.add(val);
	 }
	 Iterator<String> it = linkelist.iterator();
	 while(it.hasNext()) {
		 String entry = it.next();
		 
		 String tar= entry;
		 char[] c = tar.toCharArray();
		 Arrays.sort(c);
		 String premitacation= new String(c);
		 if(!premitacation.equalsIgnoreCase(target)) {
			 it.remove();
		 }
	 }
	 
	 for(String li:linkelist) {
		 System.out.println(li);
	 }
	}

}
