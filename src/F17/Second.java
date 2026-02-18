package F17;

import java.util.HashMap;
import java.util.Map;

public class Second {

	public static void main(String[] args) {
		String name = "Australia India";
		int A=0;
		int a=0;
		int U=0;
		int u=0;
		int nonvowels=0;
		String[] split = name.split(" ");
		for(String sp :split) {
			for(char ch :sp.toCharArray()) {
				
				if(ch=='A') A++;
				else if(ch=='a') a++;
				else if(ch=='u') u++;
				else if(ch=='U') U++;
				else nonvowels++;

				
			}
		}
		
		if(A>0) System.out.println("A"+A);
		if(a>0) System.out.println("a"+a);
		if(U>0) System.out.println("U"+U);
		if(u>0) System.out.println("u"+u);
		if(nonvowels>0) System.out.println("non vowels"+nonvowels);


		
		
		
	}

}
