package LogicCoadingQuestion30;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		
//		System.out.println("Enter number of people");
//		int num = sc.nextInt();
//		sc.nextLine();
//		for(int i=1;i<=num;i++) {
//			System.out.println("Enter name");
//			String name = sc.nextLine();
//			System.out.println("Enter age");
//			int age = sc.nextInt();
//			sc.nextLine();
//			if(age>=18) {
//				System.out.println("eligible");
//			}
//			else {
//				System.out.println("not eligible");
//			}
//
//			
//			
//			
//		}

		
//		int num = 10;
//		int f=0;
//		int s=1;
//		for(int i=0;i<num;i++) {
//			System.out.println(f);
//			int t = f+s;
//			f=s;
//			s=t;
//			
//		}
		
		
//		String name ="logeshsekar";
//		char[] ch = name.toCharArray();
//		for(char i=0;i<ch.length;i++) {
//			if(! (ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u')) {
//				System.out.println(ch[i]);
//				
//			}
//		}
		
		String name = "logesh Sekar";
		Map<Character,Long> map = name.toLowerCase()
		.chars().mapToObj(c->(char)c)
		.filter(n->n!=' ').collect(Collectors.groupingBy(e->e ,  LinkedHashMap :: new,
				Collectors.counting()));
		System.out.println(map);
		
		Character result = map.entrySet().stream().filter(e->  e.getValue()==1).
				map(Map.Entry::getKey).findFirst().orElse(null);
		}

}
