package F24;

import java.util.Scanner;

public class First {

	public static void main(String[] args) {
		int count =0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the word atlest 10 words");
		String value= sc.nextLine();
		String[] split= value.trim().toLowerCase().split(" ");
		if(split.length<10) {
			System.out.println("Enter the word atlest 10 words");
			return;
			
		}
		
		for(String  spi:split) {
			for(char ch :spi.toLowerCase().toCharArray()) {
				if(ch>='a'&&ch<='z'&&ch!='a'&&ch!='e'&&ch!='i'&&ch!='o'&&ch!='u') {
					count++;
				}
			}
			
			
		}
		
		System.out.println("count of constant number"+count);
		for(String sp:split) {
			String result=sp.substring(0,1).toLowerCase()+sp.substring(1,sp.length()-1)+
					sp.substring(sp.length()-1).toUpperCase();
			System.out.println(result);
		}
	}

}
